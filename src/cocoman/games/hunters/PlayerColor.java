package cocoman.games.hunters;

import java.util.List;

/**
 * Enumeration qui contient les couleurs associées aux joueurs
 * @author Mohamed KHARRAT
 * @author Maha EL QABLI
 */
public enum PlayerColor {
    RED, BLUE, GREEN, YELLOW, PURPLE;

    /**
     * Méthode qui affiche une liste contenant toutes les couleurs associées aux joueurs
     * (dans leur ordre de définition)
     */
    public static final List<PlayerColor> ALL = List.of(values());

}

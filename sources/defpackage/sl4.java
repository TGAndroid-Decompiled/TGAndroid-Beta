package defpackage;

import java.io.Serializable;
import java.util.Comparator;
public final class sl4 implements Comparator, Serializable {
    @Override
    public final int compare(Object obj, Object obj2) {
        return Float.compare(((rl4) obj).c, ((rl4) obj2).c);
    }
}

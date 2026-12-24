package defpackage;

import java.io.Serializable;
import java.util.Comparator;
public final class uq4 implements Comparator, Serializable {
    @Override
    public final int compare(Object obj, Object obj2) {
        return Float.compare(((tq4) obj).c, ((tq4) obj2).c);
    }
}

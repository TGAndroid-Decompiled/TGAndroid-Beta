package defpackage;

import java.io.Serializable;
import java.util.Comparator;
public final class ul4 implements Comparator, Serializable {
    @Override
    public final int compare(Object obj, Object obj2) {
        return Float.compare(((tl4) obj).c, ((tl4) obj2).c);
    }
}

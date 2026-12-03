package defpackage;

import java.io.Serializable;
import java.util.Comparator;
public final class ok4 implements Comparator, Serializable {
    @Override
    public final int compare(Object obj, Object obj2) {
        return Float.compare(((nk4) obj).c, ((nk4) obj2).c);
    }
}

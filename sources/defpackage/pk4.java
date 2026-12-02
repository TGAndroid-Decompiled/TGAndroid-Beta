package defpackage;

import java.io.Serializable;
import java.util.Comparator;
public final class pk4 implements Comparator, Serializable {
    @Override
    public final int compare(Object obj, Object obj2) {
        return Float.compare(((ok4) obj).c, ((ok4) obj2).c);
    }
}

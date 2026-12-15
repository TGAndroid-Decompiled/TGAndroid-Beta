package defpackage;

import java.io.Serializable;
import java.util.Comparator;
public final class vl4 implements Comparator, Serializable {
    @Override
    public final int compare(Object obj, Object obj2) {
        return Float.compare(((ul4) obj).c, ((ul4) obj2).c);
    }
}

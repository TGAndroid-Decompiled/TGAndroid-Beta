package defpackage;

import java.io.Serializable;
import java.util.Comparator;
public final class ri4 implements Comparator, Serializable {
    @Override
    public final int compare(Object obj, Object obj2) {
        return Float.compare(((qi4) obj).c, ((qi4) obj2).c);
    }
}

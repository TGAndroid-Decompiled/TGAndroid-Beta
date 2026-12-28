package defpackage;

import java.io.Serializable;
import java.util.Comparator;
public final class rm4 implements Comparator, Serializable {
    @Override
    public final int compare(Object obj, Object obj2) {
        return Float.compare(((qm4) obj).c, ((qm4) obj2).c);
    }
}

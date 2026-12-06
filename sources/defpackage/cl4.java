package defpackage;

import java.io.Serializable;
import java.util.Comparator;
public final class cl4 implements Comparator, Serializable {
    @Override
    public final int compare(Object obj, Object obj2) {
        return Float.compare(((bl4) obj).c, ((bl4) obj2).c);
    }
}

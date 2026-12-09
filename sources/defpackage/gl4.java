package defpackage;

import java.io.Serializable;
import java.util.Comparator;
public final class gl4 implements Comparator, Serializable {
    @Override
    public final int compare(Object obj, Object obj2) {
        return Float.compare(((fl4) obj).c, ((fl4) obj2).c);
    }
}

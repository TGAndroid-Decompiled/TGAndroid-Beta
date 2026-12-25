package defpackage;

import java.io.Serializable;
import java.util.Comparator;
public final class sq4 implements Comparator, Serializable {
    @Override
    public final int compare(Object obj, Object obj2) {
        return Float.compare(((rq4) obj).c, ((rq4) obj2).c);
    }
}

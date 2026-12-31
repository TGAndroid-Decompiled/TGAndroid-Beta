package defpackage;

import java.io.Serializable;
import java.util.Comparator;
public final class fk4 implements Comparator, Serializable {
    @Override
    public final int compare(Object obj, Object obj2) {
        return Float.compare(((ek4) obj).c, ((ek4) obj2).c);
    }
}

package defpackage;

import java.io.Serializable;
import java.util.Comparator;
public final class sm4 implements Comparator, Serializable {
    @Override
    public final int compare(Object obj, Object obj2) {
        return Float.compare(((rm4) obj).c, ((rm4) obj2).c);
    }
}

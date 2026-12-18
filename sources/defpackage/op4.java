package defpackage;

import java.io.Serializable;
import java.util.Comparator;
public final class op4 implements Comparator, Serializable {
    @Override
    public final int compare(Object obj, Object obj2) {
        return Float.compare(((np4) obj).c, ((np4) obj2).c);
    }
}

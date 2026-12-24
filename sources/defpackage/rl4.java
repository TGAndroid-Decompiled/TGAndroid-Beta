package defpackage;

import java.io.Serializable;
import java.util.Comparator;
public final class rl4 implements Comparator, Serializable {
    @Override
    public final int compare(Object obj, Object obj2) {
        return Float.compare(((ql4) obj).c, ((ql4) obj2).c);
    }
}

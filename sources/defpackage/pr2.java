package defpackage;

import java.util.Comparator;
public abstract class pr2 {
    public static final nr2 a = new Object();
    public static final or2 b = new or2(-1);
    public static final or2 c = new or2(1);

    public pr2 a(int i, int i2) {
        return nr2.f(Integer.compare(i, i2));
    }

    public pr2 b(Object obj, Object obj2, Comparator comparator) {
        return nr2.f(comparator.compare(obj, obj2));
    }

    public pr2 c(boolean z, boolean z2) {
        return nr2.f(Boolean.compare(z, z2));
    }

    public pr2 d(boolean z, boolean z2) {
        return nr2.f(Boolean.compare(z2, z));
    }

    public int e() {
        return 0;
    }
}

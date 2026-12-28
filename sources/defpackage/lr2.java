package defpackage;

import java.util.Comparator;
public abstract class lr2 {
    public static final jr2 a = new Object();
    public static final kr2 b = new kr2(-1);
    public static final kr2 c = new kr2(1);

    public lr2 a(int i, int i2) {
        return jr2.g(Integer.compare(i, i2));
    }

    public lr2 b(long j, long j2) {
        return jr2.g(Long.compare(j, j2));
    }

    public lr2 c(Object obj, Object obj2, Comparator comparator) {
        return jr2.g(comparator.compare(obj, obj2));
    }

    public lr2 d(boolean z, boolean z2) {
        return jr2.g(Boolean.compare(z, z2));
    }

    public lr2 e(boolean z, boolean z2) {
        return jr2.g(Boolean.compare(z2, z));
    }

    public int f() {
        return 0;
    }
}

package defpackage;

import java.util.Comparator;
public abstract class mr2 {
    public static final kr2 a = new Object();
    public static final lr2 b = new lr2(-1);
    public static final lr2 c = new lr2(1);

    public mr2 a(int i, int i2) {
        return kr2.g(Integer.compare(i, i2));
    }

    public mr2 b(long j, long j2) {
        return kr2.g(Long.compare(j, j2));
    }

    public mr2 c(Object obj, Object obj2, Comparator comparator) {
        return kr2.g(comparator.compare(obj, obj2));
    }

    public mr2 d(boolean z, boolean z2) {
        return kr2.g(Boolean.compare(z, z2));
    }

    public mr2 e(boolean z, boolean z2) {
        return kr2.g(Boolean.compare(z2, z));
    }

    public int f() {
        return 0;
    }
}

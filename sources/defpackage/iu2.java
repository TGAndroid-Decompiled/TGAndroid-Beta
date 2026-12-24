package defpackage;

import java.util.Comparator;
public abstract class iu2 {
    public static final gu2 a = new Object();
    public static final hu2 b = new hu2(-1);
    public static final hu2 c = new hu2(1);

    public iu2 a(int i, int i2) {
        return gu2.g(Integer.compare(i, i2));
    }

    public iu2 b(long j, long j2) {
        return gu2.g(Long.compare(j, j2));
    }

    public iu2 c(Object obj, Object obj2, Comparator comparator) {
        return gu2.g(comparator.compare(obj, obj2));
    }

    public iu2 d(boolean z, boolean z2) {
        return gu2.g(Boolean.compare(z, z2));
    }

    public iu2 e(boolean z, boolean z2) {
        return gu2.g(Boolean.compare(z2, z));
    }

    public int f() {
        return 0;
    }
}

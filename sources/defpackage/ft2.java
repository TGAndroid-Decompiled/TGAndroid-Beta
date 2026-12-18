package defpackage;

import java.util.Comparator;
public abstract class ft2 {
    public static final dt2 a = new Object();
    public static final et2 b = new et2(-1);
    public static final et2 c = new et2(1);

    public ft2 a(int i, int i2) {
        return dt2.g(Integer.compare(i, i2));
    }

    public ft2 b(long j, long j2) {
        return dt2.g(Long.compare(j, j2));
    }

    public ft2 c(Object obj, Object obj2, Comparator comparator) {
        return dt2.g(comparator.compare(obj, obj2));
    }

    public ft2 d(boolean z, boolean z2) {
        return dt2.g(Boolean.compare(z, z2));
    }

    public ft2 e(boolean z, boolean z2) {
        return dt2.g(Boolean.compare(z2, z));
    }

    public int f() {
        return 0;
    }
}

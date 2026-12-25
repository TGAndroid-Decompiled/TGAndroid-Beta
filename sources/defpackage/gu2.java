package defpackage;

import java.util.Comparator;
public abstract class gu2 {
    public static final eu2 a = new Object();
    public static final fu2 b = new fu2(-1);
    public static final fu2 c = new fu2(1);

    public gu2 a(int i, int i2) {
        return eu2.g(Integer.compare(i, i2));
    }

    public gu2 b(long j, long j2) {
        return eu2.g(Long.compare(j, j2));
    }

    public gu2 c(Object obj, Object obj2, Comparator comparator) {
        return eu2.g(comparator.compare(obj, obj2));
    }

    public gu2 d(boolean z, boolean z2) {
        return eu2.g(Boolean.compare(z, z2));
    }

    public gu2 e(boolean z, boolean z2) {
        return eu2.g(Boolean.compare(z2, z));
    }

    public int f() {
        return 0;
    }
}

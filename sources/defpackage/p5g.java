package defpackage;

import java.util.Comparator;
public final class p5g implements Comparator {
    public final byte a;

    @Override
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                int i = (zhf.h(((Integer) obj).intValue()).c0 > zhf.h(((Integer) obj2).intValue()).c0 ? 1 : (zhf.h(((Integer) obj).intValue()).c0 == zhf.h(((Integer) obj2).intValue()).c0 ? 0 : -1));
                if (i > 0) {
                    return 1;
                }
                if (i < 0) {
                    return -1;
                }
                return 0;
            case 1:
                return Integer.compare(((s8g) obj).a.b, ((s8g) obj2).a.b);
            case 2:
                return Long.compare(((r8g) obj).b, ((r8g) obj2).b);
            default:
                return Long.compare(((n9g) obj2).A, ((n9g) obj).A);
        }
    }
}

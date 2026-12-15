package defpackage;

import java.io.Serializable;
public final class u0e extends c1e implements Serializable {
    public static final u0e b = new u0e((byte) 0);
    public static final u0e c = new u0e((byte) 1);
    public final byte a;

    public u0e(byte b2) {
        this.a = b2;
    }

    @Override
    public final c1e a() {
        switch (this.a) {
            case 0:
                return c;
            default:
                return b;
        }
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                Comparable comparable = (Comparable) obj;
                Comparable comparable2 = (Comparable) obj2;
                comparable.getClass();
                comparable2.getClass();
                return comparable.compareTo(comparable2);
            default:
                Comparable comparable3 = (Comparable) obj;
                Comparable comparable4 = (Comparable) obj2;
                comparable3.getClass();
                if (comparable3 == comparable4) {
                    return 0;
                }
                return comparable4.compareTo(comparable3);
        }
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                return "Ordering.natural()";
            default:
                return "Ordering.natural().reverse()";
        }
    }
}

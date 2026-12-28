package defpackage;

import java.math.RoundingMode;
public abstract class n7i {
    public static z0i a;

    public static int a(int i, int i2) {
        RoundingMode roundingMode = RoundingMode.CEILING;
        roundingMode.getClass();
        if (i2 != 0) {
            int i3 = i / i2;
            int i4 = i - (i2 * i3);
            if (i4 != 0) {
                int i5 = ((i ^ i2) >> 31) | 1;
                switch (v9h.a[roundingMode.ordinal()]) {
                    case 1:
                        throw new ArithmeticException("mode was UNNECESSARY, but rounding was necessary");
                    case 2:
                        return i3;
                    case 3:
                        if (i5 >= 0) {
                            return i3;
                        }
                        break;
                    case 4:
                        break;
                    case 5:
                        if (i5 <= 0) {
                            return i3;
                        }
                        break;
                    case 6:
                    case 7:
                    case 8:
                        int abs = Math.abs(i4);
                        int abs2 = abs - (Math.abs(i2) - abs);
                        if (abs2 == 0) {
                            RoundingMode roundingMode2 = RoundingMode.HALF_UP;
                            RoundingMode roundingMode3 = RoundingMode.HALF_EVEN;
                            return i3;
                        } else if (abs2 <= 0) {
                            return i3;
                        }
                        break;
                    default:
                        ua5.i();
                        return 0;
                }
                return i3 + i5;
            }
            return i3;
        }
        throw new ArithmeticException("/ by zero");
    }

    public static synchronized c6i b(j5i j5iVar) {
        c6i c6iVar;
        synchronized (n7i.class) {
            z0i z0iVar = a;
            if (z0iVar == null) {
                z0iVar = new z0i((byte) 2);
                a = z0iVar;
            }
            c6iVar = (c6i) z0iVar.c(j5iVar);
        }
        return c6iVar;
    }

    public static synchronized c6i c() {
        c6i b;
        synchronized (n7i.class) {
            b = b(new Object());
        }
        return b;
    }
}

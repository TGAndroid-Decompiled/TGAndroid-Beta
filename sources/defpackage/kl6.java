package defpackage;
public final class kl6 {
    public final zm3 a;

    public kl6(t5d t5dVar, v5d v5dVar, lm8 lm8Var) {
        this.a = new zm3(t5dVar, v5dVar, lm8Var, (byte) 15);
    }

    public static int a(zm3 zm3Var, Object obj, Object obj2) {
        int i;
        int size;
        int h;
        int size2;
        int h2;
        t5d t5dVar = (t5d) zm3Var.b;
        int i2 = pb4.c;
        int i3 = 1;
        int g = gl2.g(1);
        u5d u5dVar = x5d.d;
        if (t5dVar == u5dVar) {
            g <<= 1;
        }
        switch (t5dVar.ordinal()) {
            case 0:
                ((Double) obj).getClass();
                i = 8;
                break;
            case 1:
                ((Float) obj).getClass();
                i = 4;
                break;
            case 2:
                i = gl2.i(((Long) obj).longValue());
                break;
            case 3:
                i = gl2.i(((Long) obj).longValue());
                break;
            case 4:
                i = gl2.i(((Integer) obj).intValue());
                break;
            case 5:
                ((Long) obj).getClass();
                i = 8;
                break;
            case 6:
                ((Integer) obj).getClass();
                i = 4;
                break;
            case 7:
                ((Boolean) obj).getClass();
                i = 1;
                break;
            case 8:
                if (obj instanceof o51) {
                    size = ((o51) obj).size();
                    h = gl2.h(size);
                    i = size + h;
                    break;
                } else {
                    i = gl2.f((String) obj);
                    break;
                }
            case 9:
                i = ((gv4) ((p3) obj)).a(null);
                break;
            case 10:
                size = ((gv4) ((p3) obj)).a(null);
                h = gl2.h(size);
                i = size + h;
                break;
            case 11:
                if (obj instanceof o51) {
                    size = ((o51) obj).size();
                    h = gl2.h(size);
                } else {
                    size = ((byte[]) obj).length;
                    h = gl2.h(size);
                }
                i = size + h;
                break;
            case 12:
                i = gl2.h(((Integer) obj).intValue());
                break;
            case 13:
                i = gl2.i(((Integer) obj).intValue());
                break;
            case 14:
                ((Integer) obj).getClass();
                i = 4;
                break;
            case 15:
                ((Long) obj).getClass();
                i = 8;
                break;
            case 16:
                int intValue = ((Integer) obj).intValue();
                i = gl2.h((intValue << 1) ^ (intValue >> 31));
                break;
            case 17:
                long longValue = ((Long) obj).longValue();
                i = gl2.i((longValue << 1) ^ (longValue >> 63));
                break;
            default:
                uj4.l("There is no way to get here, but the compiler thinks otherwise.");
                return 0;
        }
        int i4 = i + g;
        v5d v5dVar = (v5d) zm3Var.c;
        int g2 = gl2.g(2);
        if (v5dVar == u5dVar) {
            g2 <<= 1;
        }
        switch (v5dVar.ordinal()) {
            case 0:
                ((Double) obj2).getClass();
                i3 = 8;
                break;
            case 1:
                ((Float) obj2).getClass();
                i3 = 4;
                break;
            case 2:
                i3 = gl2.i(((Long) obj2).longValue());
                break;
            case 3:
                i3 = gl2.i(((Long) obj2).longValue());
                break;
            case 4:
                i3 = gl2.i(((Integer) obj2).intValue());
                break;
            case 5:
                ((Long) obj2).getClass();
                i3 = 8;
                break;
            case 6:
                ((Integer) obj2).getClass();
                i3 = 4;
                break;
            case 7:
                ((Boolean) obj2).getClass();
                break;
            case 8:
                if (obj2 instanceof o51) {
                    size2 = ((o51) obj2).size();
                    h2 = gl2.h(size2);
                    i3 = h2 + size2;
                    break;
                } else {
                    i3 = gl2.f((String) obj2);
                    break;
                }
            case 9:
                i3 = ((gv4) ((p3) obj2)).a(null);
                break;
            case 10:
                size2 = ((gv4) ((p3) obj2)).a(null);
                h2 = gl2.h(size2);
                i3 = h2 + size2;
                break;
            case 11:
                if (obj2 instanceof o51) {
                    size2 = ((o51) obj2).size();
                    h2 = gl2.h(size2);
                } else {
                    size2 = ((byte[]) obj2).length;
                    h2 = gl2.h(size2);
                }
                i3 = h2 + size2;
                break;
            case 12:
                i3 = gl2.h(((Integer) obj2).intValue());
                break;
            case 13:
                i3 = gl2.i(((Integer) obj2).intValue());
                break;
            case 14:
                ((Integer) obj2).getClass();
                i3 = 4;
                break;
            case 15:
                ((Long) obj2).getClass();
                i3 = 8;
                break;
            case 16:
                int intValue2 = ((Integer) obj2).intValue();
                i3 = gl2.h((intValue2 << 1) ^ (intValue2 >> 31));
                break;
            case 17:
                long longValue2 = ((Long) obj2).longValue();
                i3 = gl2.i((longValue2 << 1) ^ (longValue2 >> 63));
                break;
            default:
                uj4.l("There is no way to get here, but the compiler thinks otherwise.");
                return 0;
        }
        return i3 + g2 + i4;
    }
}

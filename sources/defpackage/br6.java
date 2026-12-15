package defpackage;
public final class br6 {
    public final lp3 a;

    public br6(aed aedVar, ced cedVar, gt8 gt8Var) {
        this.a = new lp3(aedVar, cedVar, gt8Var, (byte) 16);
    }

    public static int a(lp3 lp3Var, Object obj, Object obj2) {
        int i;
        int size;
        int h;
        int size2;
        int h2;
        aed aedVar = (aed) lp3Var.b;
        int i2 = te4.c;
        int i3 = 1;
        int g = jn2.g(1);
        bed bedVar = eed.d;
        if (aedVar == bedVar) {
            g <<= 1;
        }
        switch (aedVar.ordinal()) {
            case 0:
                ((Double) obj).getClass();
                i = 8;
                break;
            case 1:
                ((Float) obj).getClass();
                i = 4;
                break;
            case 2:
                i = jn2.i(((Long) obj).longValue());
                break;
            case 3:
                i = jn2.i(((Long) obj).longValue());
                break;
            case 4:
                i = jn2.i(((Integer) obj).intValue());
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
                if (obj instanceof z61) {
                    size = ((z61) obj).size();
                    h = jn2.h(size);
                    i = size + h;
                    break;
                } else {
                    i = jn2.f((String) obj);
                    break;
                }
            case 9:
                i = ((cz4) ((p3) obj)).a(null);
                break;
            case 10:
                size = ((cz4) ((p3) obj)).a(null);
                h = jn2.h(size);
                i = size + h;
                break;
            case 11:
                if (obj instanceof z61) {
                    size = ((z61) obj).size();
                    h = jn2.h(size);
                } else {
                    size = ((byte[]) obj).length;
                    h = jn2.h(size);
                }
                i = size + h;
                break;
            case 12:
                i = jn2.h(((Integer) obj).intValue());
                break;
            case 13:
                i = jn2.i(((Integer) obj).intValue());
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
                i = jn2.h((intValue << 1) ^ (intValue >> 31));
                break;
            case 17:
                long longValue = ((Long) obj).longValue();
                i = jn2.i((longValue << 1) ^ (longValue >> 63));
                break;
            default:
                lm4.j("There is no way to get here, but the compiler thinks otherwise.");
                return 0;
        }
        int i4 = i + g;
        ced cedVar = (ced) lp3Var.c;
        int g2 = jn2.g(2);
        if (cedVar == bedVar) {
            g2 <<= 1;
        }
        switch (cedVar.ordinal()) {
            case 0:
                ((Double) obj2).getClass();
                i3 = 8;
                break;
            case 1:
                ((Float) obj2).getClass();
                i3 = 4;
                break;
            case 2:
                i3 = jn2.i(((Long) obj2).longValue());
                break;
            case 3:
                i3 = jn2.i(((Long) obj2).longValue());
                break;
            case 4:
                i3 = jn2.i(((Integer) obj2).intValue());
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
                if (obj2 instanceof z61) {
                    size2 = ((z61) obj2).size();
                    h2 = jn2.h(size2);
                    i3 = h2 + size2;
                    break;
                } else {
                    i3 = jn2.f((String) obj2);
                    break;
                }
            case 9:
                i3 = ((cz4) ((p3) obj2)).a(null);
                break;
            case 10:
                size2 = ((cz4) ((p3) obj2)).a(null);
                h2 = jn2.h(size2);
                i3 = h2 + size2;
                break;
            case 11:
                if (obj2 instanceof z61) {
                    size2 = ((z61) obj2).size();
                    h2 = jn2.h(size2);
                } else {
                    size2 = ((byte[]) obj2).length;
                    h2 = jn2.h(size2);
                }
                i3 = h2 + size2;
                break;
            case 12:
                i3 = jn2.h(((Integer) obj2).intValue());
                break;
            case 13:
                i3 = jn2.i(((Integer) obj2).intValue());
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
                i3 = jn2.h((intValue2 << 1) ^ (intValue2 >> 31));
                break;
            case 17:
                long longValue2 = ((Long) obj2).longValue();
                i3 = jn2.i((longValue2 << 1) ^ (longValue2 >> 63));
                break;
            default:
                lm4.j("There is no way to get here, but the compiler thinks otherwise.");
                return 0;
        }
        return i3 + g2 + i4;
    }
}

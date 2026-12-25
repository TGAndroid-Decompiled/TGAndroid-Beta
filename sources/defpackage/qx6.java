package defpackage;
public final class qx6 {
    public final z63 a;

    public qx6(rpd rpdVar, tpd tpdVar, l09 l09Var) {
        this.a = new z63(rpdVar, tpdVar, l09Var, (byte) 21);
    }

    public static int a(z63 z63Var, Object obj, Object obj2) {
        int i;
        int size;
        int h;
        int size2;
        int h2;
        rpd rpdVar = (rpd) z63Var.b;
        int i2 = ij4.c;
        int i3 = 1;
        int g = mp2.g(1);
        spd spdVar = vpd.d;
        if (rpdVar == spdVar) {
            g <<= 1;
        }
        switch (rpdVar.ordinal()) {
            case 0:
                ((Double) obj).getClass();
                i = 8;
                break;
            case 1:
                ((Float) obj).getClass();
                i = 4;
                break;
            case 2:
                i = mp2.i(((Long) obj).longValue());
                break;
            case 3:
                i = mp2.i(((Long) obj).longValue());
                break;
            case 4:
                i = mp2.i(((Integer) obj).intValue());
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
                if (obj instanceof o81) {
                    size = ((o81) obj).size();
                    h = mp2.h(size);
                    i = size + h;
                    break;
                } else {
                    i = mp2.f((String) obj);
                    break;
                }
            case 9:
                i = ((f45) ((p3) obj)).a(null);
                break;
            case 10:
                size = ((f45) ((p3) obj)).a(null);
                h = mp2.h(size);
                i = size + h;
                break;
            case 11:
                if (obj instanceof o81) {
                    size = ((o81) obj).size();
                    h = mp2.h(size);
                } else {
                    size = ((byte[]) obj).length;
                    h = mp2.h(size);
                }
                i = size + h;
                break;
            case 12:
                i = mp2.h(((Integer) obj).intValue());
                break;
            case 13:
                i = mp2.i(((Integer) obj).intValue());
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
                i = mp2.h((intValue << 1) ^ (intValue >> 31));
                break;
            case 17:
                long longValue = ((Long) obj).longValue();
                i = mp2.i((longValue << 1) ^ (longValue >> 63));
                break;
            default:
                hr4.g("There is no way to get here, but the compiler thinks otherwise.");
                return 0;
        }
        int i4 = i + g;
        tpd tpdVar = (tpd) z63Var.c;
        int g2 = mp2.g(2);
        if (tpdVar == spdVar) {
            g2 <<= 1;
        }
        switch (tpdVar.ordinal()) {
            case 0:
                ((Double) obj2).getClass();
                i3 = 8;
                break;
            case 1:
                ((Float) obj2).getClass();
                i3 = 4;
                break;
            case 2:
                i3 = mp2.i(((Long) obj2).longValue());
                break;
            case 3:
                i3 = mp2.i(((Long) obj2).longValue());
                break;
            case 4:
                i3 = mp2.i(((Integer) obj2).intValue());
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
                if (obj2 instanceof o81) {
                    size2 = ((o81) obj2).size();
                    h2 = mp2.h(size2);
                    i3 = h2 + size2;
                    break;
                } else {
                    i3 = mp2.f((String) obj2);
                    break;
                }
            case 9:
                i3 = ((f45) ((p3) obj2)).a(null);
                break;
            case 10:
                size2 = ((f45) ((p3) obj2)).a(null);
                h2 = mp2.h(size2);
                i3 = h2 + size2;
                break;
            case 11:
                if (obj2 instanceof o81) {
                    size2 = ((o81) obj2).size();
                    h2 = mp2.h(size2);
                } else {
                    size2 = ((byte[]) obj2).length;
                    h2 = mp2.h(size2);
                }
                i3 = h2 + size2;
                break;
            case 12:
                i3 = mp2.h(((Integer) obj2).intValue());
                break;
            case 13:
                i3 = mp2.i(((Integer) obj2).intValue());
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
                i3 = mp2.h((intValue2 << 1) ^ (intValue2 >> 31));
                break;
            case 17:
                long longValue2 = ((Long) obj2).longValue();
                i3 = mp2.i((longValue2 << 1) ^ (longValue2 >> 63));
                break;
            default:
                hr4.g("There is no way to get here, but the compiler thinks otherwise.");
                return 0;
        }
        return i3 + g2 + i4;
    }
}

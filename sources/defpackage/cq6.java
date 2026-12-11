package defpackage;
public final class cq6 {
    public final wo3 a;

    public cq6(ubd ubdVar, wbd wbdVar, as8 as8Var) {
        this.a = new wo3(ubdVar, wbdVar, as8Var, (byte) 16);
    }

    public static int a(wo3 wo3Var, Object obj, Object obj2) {
        int i;
        int size;
        int h;
        int size2;
        int h2;
        ubd ubdVar = (ubd) wo3Var.b;
        int i2 = ce4.c;
        int i3 = 1;
        int g = xm2.g(1);
        vbd vbdVar = ybd.d;
        if (ubdVar == vbdVar) {
            g <<= 1;
        }
        switch (ubdVar.ordinal()) {
            case 0:
                ((Double) obj).getClass();
                i = 8;
                break;
            case 1:
                ((Float) obj).getClass();
                i = 4;
                break;
            case 2:
                i = xm2.i(((Long) obj).longValue());
                break;
            case 3:
                i = xm2.i(((Long) obj).longValue());
                break;
            case 4:
                i = xm2.i(((Integer) obj).intValue());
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
                if (obj instanceof w61) {
                    size = ((w61) obj).size();
                    h = xm2.h(size);
                    i = size + h;
                    break;
                } else {
                    i = xm2.f((String) obj);
                    break;
                }
            case 9:
                i = ((jy4) ((p3) obj)).a(null);
                break;
            case 10:
                size = ((jy4) ((p3) obj)).a(null);
                h = xm2.h(size);
                i = size + h;
                break;
            case 11:
                if (obj instanceof w61) {
                    size = ((w61) obj).size();
                    h = xm2.h(size);
                } else {
                    size = ((byte[]) obj).length;
                    h = xm2.h(size);
                }
                i = size + h;
                break;
            case 12:
                i = xm2.h(((Integer) obj).intValue());
                break;
            case 13:
                i = xm2.i(((Integer) obj).intValue());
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
                i = xm2.h((intValue << 1) ^ (intValue >> 31));
                break;
            case 17:
                long longValue = ((Long) obj).longValue();
                i = xm2.i((longValue << 1) ^ (longValue >> 63));
                break;
            default:
                ul4.i("There is no way to get here, but the compiler thinks otherwise.");
                return 0;
        }
        int i4 = i + g;
        wbd wbdVar = (wbd) wo3Var.c;
        int g2 = xm2.g(2);
        if (wbdVar == vbdVar) {
            g2 <<= 1;
        }
        switch (wbdVar.ordinal()) {
            case 0:
                ((Double) obj2).getClass();
                i3 = 8;
                break;
            case 1:
                ((Float) obj2).getClass();
                i3 = 4;
                break;
            case 2:
                i3 = xm2.i(((Long) obj2).longValue());
                break;
            case 3:
                i3 = xm2.i(((Long) obj2).longValue());
                break;
            case 4:
                i3 = xm2.i(((Integer) obj2).intValue());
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
                if (obj2 instanceof w61) {
                    size2 = ((w61) obj2).size();
                    h2 = xm2.h(size2);
                    i3 = h2 + size2;
                    break;
                } else {
                    i3 = xm2.f((String) obj2);
                    break;
                }
            case 9:
                i3 = ((jy4) ((p3) obj2)).a(null);
                break;
            case 10:
                size2 = ((jy4) ((p3) obj2)).a(null);
                h2 = xm2.h(size2);
                i3 = h2 + size2;
                break;
            case 11:
                if (obj2 instanceof w61) {
                    size2 = ((w61) obj2).size();
                    h2 = xm2.h(size2);
                } else {
                    size2 = ((byte[]) obj2).length;
                    h2 = xm2.h(size2);
                }
                i3 = h2 + size2;
                break;
            case 12:
                i3 = xm2.h(((Integer) obj2).intValue());
                break;
            case 13:
                i3 = xm2.i(((Integer) obj2).intValue());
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
                i3 = xm2.h((intValue2 << 1) ^ (intValue2 >> 31));
                break;
            case 17:
                long longValue2 = ((Long) obj2).longValue();
                i3 = xm2.i((longValue2 << 1) ^ (longValue2 >> 63));
                break;
            default:
                ul4.i("There is no way to get here, but the compiler thinks otherwise.");
                return 0;
        }
        return i3 + g2 + i4;
    }
}

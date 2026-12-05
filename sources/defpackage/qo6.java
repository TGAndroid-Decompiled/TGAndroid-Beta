package defpackage;
public final class qo6 {
    public final oo3 a;

    public qo6(dbd dbdVar, fbd fbdVar, yq8 yq8Var) {
        this.a = new oo3(dbdVar, fbdVar, yq8Var, (byte) 16);
    }

    public static int a(oo3 oo3Var, Object obj, Object obj2) {
        int i;
        int size;
        int h;
        int size2;
        int h2;
        dbd dbdVar = (dbd) oo3Var.b;
        int i2 = vd4.c;
        int i3 = 1;
        int g = om2.g(1);
        ebd ebdVar = hbd.d;
        if (dbdVar == ebdVar) {
            g <<= 1;
        }
        switch (dbdVar.ordinal()) {
            case 0:
                ((Double) obj).getClass();
                i = 8;
                break;
            case 1:
                ((Float) obj).getClass();
                i = 4;
                break;
            case 2:
                i = om2.i(((Long) obj).longValue());
                break;
            case 3:
                i = om2.i(((Long) obj).longValue());
                break;
            case 4:
                i = om2.i(((Integer) obj).intValue());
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
                if (obj instanceof m61) {
                    size = ((m61) obj).size();
                    h = om2.h(size);
                    i = size + h;
                    break;
                } else {
                    i = om2.f((String) obj);
                    break;
                }
            case 9:
                i = ((by4) ((p3) obj)).a(null);
                break;
            case 10:
                size = ((by4) ((p3) obj)).a(null);
                h = om2.h(size);
                i = size + h;
                break;
            case 11:
                if (obj instanceof m61) {
                    size = ((m61) obj).size();
                    h = om2.h(size);
                } else {
                    size = ((byte[]) obj).length;
                    h = om2.h(size);
                }
                i = size + h;
                break;
            case 12:
                i = om2.h(((Integer) obj).intValue());
                break;
            case 13:
                i = om2.i(((Integer) obj).intValue());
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
                i = om2.h((intValue << 1) ^ (intValue >> 31));
                break;
            case 17:
                long longValue = ((Long) obj).longValue();
                i = om2.i((longValue << 1) ^ (longValue >> 63));
                break;
            default:
                ol4.i("There is no way to get here, but the compiler thinks otherwise.");
                return 0;
        }
        int i4 = i + g;
        fbd fbdVar = (fbd) oo3Var.c;
        int g2 = om2.g(2);
        if (fbdVar == ebdVar) {
            g2 <<= 1;
        }
        switch (fbdVar.ordinal()) {
            case 0:
                ((Double) obj2).getClass();
                i3 = 8;
                break;
            case 1:
                ((Float) obj2).getClass();
                i3 = 4;
                break;
            case 2:
                i3 = om2.i(((Long) obj2).longValue());
                break;
            case 3:
                i3 = om2.i(((Long) obj2).longValue());
                break;
            case 4:
                i3 = om2.i(((Integer) obj2).intValue());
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
                if (obj2 instanceof m61) {
                    size2 = ((m61) obj2).size();
                    h2 = om2.h(size2);
                    i3 = h2 + size2;
                    break;
                } else {
                    i3 = om2.f((String) obj2);
                    break;
                }
            case 9:
                i3 = ((by4) ((p3) obj2)).a(null);
                break;
            case 10:
                size2 = ((by4) ((p3) obj2)).a(null);
                h2 = om2.h(size2);
                i3 = h2 + size2;
                break;
            case 11:
                if (obj2 instanceof m61) {
                    size2 = ((m61) obj2).size();
                    h2 = om2.h(size2);
                } else {
                    size2 = ((byte[]) obj2).length;
                    h2 = om2.h(size2);
                }
                i3 = h2 + size2;
                break;
            case 12:
                i3 = om2.h(((Integer) obj2).intValue());
                break;
            case 13:
                i3 = om2.i(((Integer) obj2).intValue());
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
                i3 = om2.h((intValue2 << 1) ^ (intValue2 >> 31));
                break;
            case 17:
                long longValue2 = ((Long) obj2).longValue();
                i3 = om2.i((longValue2 << 1) ^ (longValue2 >> 63));
                break;
            default:
                ol4.i("There is no way to get here, but the compiler thinks otherwise.");
                return 0;
        }
        return i3 + g2 + i4;
    }
}

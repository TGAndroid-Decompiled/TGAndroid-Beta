package defpackage;
public final class rr6 {
    public final ue3 a;

    public rr6(khd khdVar, mhd mhdVar, wu8 wu8Var) {
        this.a = new ue3(khdVar, mhdVar, wu8Var, (byte) 17);
    }

    public static int a(ue3 ue3Var, Object obj, Object obj2) {
        int i;
        int size;
        int h;
        int size2;
        int h2;
        khd khdVar = (khd) ue3Var.b;
        int i2 = qe4.c;
        int i3 = 1;
        int g = hn2.g(1);
        lhd lhdVar = ohd.d;
        if (khdVar == lhdVar) {
            g <<= 1;
        }
        switch (khdVar.ordinal()) {
            case 0:
                ((Double) obj).getClass();
                i = 8;
                break;
            case 1:
                ((Float) obj).getClass();
                i = 4;
                break;
            case 2:
                i = hn2.i(((Long) obj).longValue());
                break;
            case 3:
                i = hn2.i(((Long) obj).longValue());
                break;
            case 4:
                i = hn2.i(((Integer) obj).intValue());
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
                    h = hn2.h(size);
                    i = size + h;
                    break;
                } else {
                    i = hn2.f((String) obj);
                    break;
                }
            case 9:
                i = ((gz4) ((p3) obj)).a(null);
                break;
            case 10:
                size = ((gz4) ((p3) obj)).a(null);
                h = hn2.h(size);
                i = size + h;
                break;
            case 11:
                if (obj instanceof w61) {
                    size = ((w61) obj).size();
                    h = hn2.h(size);
                } else {
                    size = ((byte[]) obj).length;
                    h = hn2.h(size);
                }
                i = size + h;
                break;
            case 12:
                i = hn2.h(((Integer) obj).intValue());
                break;
            case 13:
                i = hn2.i(((Integer) obj).intValue());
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
                i = hn2.h((intValue << 1) ^ (intValue >> 31));
                break;
            case 17:
                long longValue = ((Long) obj).longValue();
                i = hn2.i((longValue << 1) ^ (longValue >> 63));
                break;
            default:
                nm4.j("There is no way to get here, but the compiler thinks otherwise.");
                return 0;
        }
        int i4 = i + g;
        mhd mhdVar = (mhd) ue3Var.c;
        int g2 = hn2.g(2);
        if (mhdVar == lhdVar) {
            g2 <<= 1;
        }
        switch (mhdVar.ordinal()) {
            case 0:
                ((Double) obj2).getClass();
                i3 = 8;
                break;
            case 1:
                ((Float) obj2).getClass();
                i3 = 4;
                break;
            case 2:
                i3 = hn2.i(((Long) obj2).longValue());
                break;
            case 3:
                i3 = hn2.i(((Long) obj2).longValue());
                break;
            case 4:
                i3 = hn2.i(((Integer) obj2).intValue());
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
                    h2 = hn2.h(size2);
                    i3 = h2 + size2;
                    break;
                } else {
                    i3 = hn2.f((String) obj2);
                    break;
                }
            case 9:
                i3 = ((gz4) ((p3) obj2)).a(null);
                break;
            case 10:
                size2 = ((gz4) ((p3) obj2)).a(null);
                h2 = hn2.h(size2);
                i3 = h2 + size2;
                break;
            case 11:
                if (obj2 instanceof w61) {
                    size2 = ((w61) obj2).size();
                    h2 = hn2.h(size2);
                } else {
                    size2 = ((byte[]) obj2).length;
                    h2 = hn2.h(size2);
                }
                i3 = h2 + size2;
                break;
            case 12:
                i3 = hn2.h(((Integer) obj2).intValue());
                break;
            case 13:
                i3 = hn2.i(((Integer) obj2).intValue());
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
                i3 = hn2.h((intValue2 << 1) ^ (intValue2 >> 31));
                break;
            case 17:
                long longValue2 = ((Long) obj2).longValue();
                i3 = hn2.i((longValue2 << 1) ^ (longValue2 >> 63));
                break;
            default:
                nm4.j("There is no way to get here, but the compiler thinks otherwise.");
                return 0;
        }
        return i3 + g2 + i4;
    }
}

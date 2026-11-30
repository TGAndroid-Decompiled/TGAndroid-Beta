package defpackage;
public final class om6 {
    public final cn3 a;

    public om6(l7d l7dVar, n7d n7dVar, un8 un8Var) {
        this.a = new cn3(l7dVar, n7dVar, un8Var, (byte) 16);
    }

    public static int a(cn3 cn3Var, Object obj, Object obj2) {
        int i;
        int size;
        int h;
        int size2;
        int h2;
        l7d l7dVar = (l7d) cn3Var.b;
        int i2 = vb4.c;
        int i3 = 1;
        int g = hl2.g(1);
        m7d m7dVar = p7d.d;
        if (l7dVar == m7dVar) {
            g <<= 1;
        }
        switch (l7dVar.ordinal()) {
            case 0:
                ((Double) obj).getClass();
                i = 8;
                break;
            case 1:
                ((Float) obj).getClass();
                i = 4;
                break;
            case 2:
                i = hl2.i(((Long) obj).longValue());
                break;
            case 3:
                i = hl2.i(((Long) obj).longValue());
                break;
            case 4:
                i = hl2.i(((Integer) obj).intValue());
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
                    h = hl2.h(size);
                    i = size + h;
                    break;
                } else {
                    i = hl2.f((String) obj);
                    break;
                }
            case 9:
                i = ((bw4) ((p3) obj)).a(null);
                break;
            case 10:
                size = ((bw4) ((p3) obj)).a(null);
                h = hl2.h(size);
                i = size + h;
                break;
            case 11:
                if (obj instanceof o51) {
                    size = ((o51) obj).size();
                    h = hl2.h(size);
                } else {
                    size = ((byte[]) obj).length;
                    h = hl2.h(size);
                }
                i = size + h;
                break;
            case 12:
                i = hl2.h(((Integer) obj).intValue());
                break;
            case 13:
                i = hl2.i(((Integer) obj).intValue());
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
                i = hl2.h((intValue << 1) ^ (intValue >> 31));
                break;
            case 17:
                long longValue = ((Long) obj).longValue();
                i = hl2.i((longValue << 1) ^ (longValue >> 63));
                break;
            default:
                oj4.i("There is no way to get here, but the compiler thinks otherwise.");
                return 0;
        }
        int i4 = i + g;
        n7d n7dVar = (n7d) cn3Var.c;
        int g2 = hl2.g(2);
        if (n7dVar == m7dVar) {
            g2 <<= 1;
        }
        switch (n7dVar.ordinal()) {
            case 0:
                ((Double) obj2).getClass();
                i3 = 8;
                break;
            case 1:
                ((Float) obj2).getClass();
                i3 = 4;
                break;
            case 2:
                i3 = hl2.i(((Long) obj2).longValue());
                break;
            case 3:
                i3 = hl2.i(((Long) obj2).longValue());
                break;
            case 4:
                i3 = hl2.i(((Integer) obj2).intValue());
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
                    h2 = hl2.h(size2);
                    i3 = h2 + size2;
                    break;
                } else {
                    i3 = hl2.f((String) obj2);
                    break;
                }
            case 9:
                i3 = ((bw4) ((p3) obj2)).a(null);
                break;
            case 10:
                size2 = ((bw4) ((p3) obj2)).a(null);
                h2 = hl2.h(size2);
                i3 = h2 + size2;
                break;
            case 11:
                if (obj2 instanceof o51) {
                    size2 = ((o51) obj2).size();
                    h2 = hl2.h(size2);
                } else {
                    size2 = ((byte[]) obj2).length;
                    h2 = hl2.h(size2);
                }
                i3 = h2 + size2;
                break;
            case 12:
                i3 = hl2.h(((Integer) obj2).intValue());
                break;
            case 13:
                i3 = hl2.i(((Integer) obj2).intValue());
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
                i3 = hl2.h((intValue2 << 1) ^ (intValue2 >> 31));
                break;
            case 17:
                long longValue2 = ((Long) obj2).longValue();
                i3 = hl2.i((longValue2 << 1) ^ (longValue2 >> 63));
                break;
            default:
                oj4.i("There is no way to get here, but the compiler thinks otherwise.");
                return 0;
        }
        return i3 + g2 + i4;
    }
}

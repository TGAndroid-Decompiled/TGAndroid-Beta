package defpackage;
public final class iw6 {
    public final re3 a;

    public iw6(lod lodVar, nod nodVar, xz8 xz8Var) {
        this.a = new re3(lodVar, nodVar, xz8Var, (byte) 20);
    }

    public static int a(re3 re3Var, Object obj, Object obj2) {
        int i;
        int size;
        int h;
        int size2;
        int h2;
        lod lodVar = (lod) re3Var.b;
        int i2 = gi4.c;
        int i3 = 1;
        int g = mo2.g(1);
        mod modVar = pod.d;
        if (lodVar == modVar) {
            g <<= 1;
        }
        switch (lodVar.ordinal()) {
            case 0:
                ((Double) obj).getClass();
                i = 8;
                break;
            case 1:
                ((Float) obj).getClass();
                i = 4;
                break;
            case 2:
                i = mo2.i(((Long) obj).longValue());
                break;
            case 3:
                i = mo2.i(((Long) obj).longValue());
                break;
            case 4:
                i = mo2.i(((Integer) obj).intValue());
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
                if (obj instanceof q71) {
                    size = ((q71) obj).size();
                    h = mo2.h(size);
                    i = size + h;
                    break;
                } else {
                    i = mo2.f((String) obj);
                    break;
                }
            case 9:
                i = ((d35) ((p3) obj)).a(null);
                break;
            case 10:
                size = ((d35) ((p3) obj)).a(null);
                h = mo2.h(size);
                i = size + h;
                break;
            case 11:
                if (obj instanceof q71) {
                    size = ((q71) obj).size();
                    h = mo2.h(size);
                } else {
                    size = ((byte[]) obj).length;
                    h = mo2.h(size);
                }
                i = size + h;
                break;
            case 12:
                i = mo2.h(((Integer) obj).intValue());
                break;
            case 13:
                i = mo2.i(((Integer) obj).intValue());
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
                i = mo2.h((intValue << 1) ^ (intValue >> 31));
                break;
            case 17:
                long longValue = ((Long) obj).longValue();
                i = mo2.i((longValue << 1) ^ (longValue >> 63));
                break;
            default:
                cq4.i("There is no way to get here, but the compiler thinks otherwise.");
                return 0;
        }
        int i4 = i + g;
        nod nodVar = (nod) re3Var.c;
        int g2 = mo2.g(2);
        if (nodVar == modVar) {
            g2 <<= 1;
        }
        switch (nodVar.ordinal()) {
            case 0:
                ((Double) obj2).getClass();
                i3 = 8;
                break;
            case 1:
                ((Float) obj2).getClass();
                i3 = 4;
                break;
            case 2:
                i3 = mo2.i(((Long) obj2).longValue());
                break;
            case 3:
                i3 = mo2.i(((Long) obj2).longValue());
                break;
            case 4:
                i3 = mo2.i(((Integer) obj2).intValue());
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
                if (obj2 instanceof q71) {
                    size2 = ((q71) obj2).size();
                    h2 = mo2.h(size2);
                    i3 = h2 + size2;
                    break;
                } else {
                    i3 = mo2.f((String) obj2);
                    break;
                }
            case 9:
                i3 = ((d35) ((p3) obj2)).a(null);
                break;
            case 10:
                size2 = ((d35) ((p3) obj2)).a(null);
                h2 = mo2.h(size2);
                i3 = h2 + size2;
                break;
            case 11:
                if (obj2 instanceof q71) {
                    size2 = ((q71) obj2).size();
                    h2 = mo2.h(size2);
                } else {
                    size2 = ((byte[]) obj2).length;
                    h2 = mo2.h(size2);
                }
                i3 = h2 + size2;
                break;
            case 12:
                i3 = mo2.h(((Integer) obj2).intValue());
                break;
            case 13:
                i3 = mo2.i(((Integer) obj2).intValue());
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
                i3 = mo2.h((intValue2 << 1) ^ (intValue2 >> 31));
                break;
            case 17:
                long longValue2 = ((Long) obj2).longValue();
                i3 = mo2.i((longValue2 << 1) ^ (longValue2 >> 63));
                break;
            default:
                cq4.i("There is no way to get here, but the compiler thinks otherwise.");
                return 0;
        }
        return i3 + g2 + i4;
    }
}

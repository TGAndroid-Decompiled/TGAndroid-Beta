package defpackage;
public final class fm6 {
    public final wn3 a;

    public fm6(e6d e6dVar, g6d g6dVar, vm8 vm8Var) {
        this.a = new wn3(e6dVar, g6dVar, vm8Var, (byte) 16);
    }

    public static int a(wn3 wn3Var, Object obj, Object obj2) {
        int i;
        int size;
        int h;
        int size2;
        int h2;
        e6d e6dVar = (e6d) wn3Var.b;
        int i2 = wb4.c;
        int i3 = 1;
        int g = em2.g(1);
        f6d f6dVar = i6d.d;
        if (e6dVar == f6dVar) {
            g <<= 1;
        }
        switch (e6dVar.ordinal()) {
            case 0:
                ((Double) obj).getClass();
                i = 8;
                break;
            case 1:
                ((Float) obj).getClass();
                i = 4;
                break;
            case 2:
                i = em2.i(((Long) obj).longValue());
                break;
            case 3:
                i = em2.i(((Long) obj).longValue());
                break;
            case 4:
                i = em2.i(((Integer) obj).intValue());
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
                if (obj instanceof n61) {
                    size = ((n61) obj).size();
                    h = em2.h(size);
                    i = size + h;
                    break;
                } else {
                    i = em2.f((String) obj);
                    break;
                }
            case 9:
                i = ((bw4) ((p3) obj)).a(null);
                break;
            case 10:
                size = ((bw4) ((p3) obj)).a(null);
                h = em2.h(size);
                i = size + h;
                break;
            case 11:
                if (obj instanceof n61) {
                    size = ((n61) obj).size();
                    h = em2.h(size);
                } else {
                    size = ((byte[]) obj).length;
                    h = em2.h(size);
                }
                i = size + h;
                break;
            case 12:
                i = em2.h(((Integer) obj).intValue());
                break;
            case 13:
                i = em2.i(((Integer) obj).intValue());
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
                i = em2.h((intValue << 1) ^ (intValue >> 31));
                break;
            case 17:
                long longValue = ((Long) obj).longValue();
                i = em2.i((longValue << 1) ^ (longValue >> 63));
                break;
            default:
                qj4.k("There is no way to get here, but the compiler thinks otherwise.");
                return 0;
        }
        int i4 = i + g;
        g6d g6dVar = (g6d) wn3Var.c;
        int g2 = em2.g(2);
        if (g6dVar == f6dVar) {
            g2 <<= 1;
        }
        switch (g6dVar.ordinal()) {
            case 0:
                ((Double) obj2).getClass();
                i3 = 8;
                break;
            case 1:
                ((Float) obj2).getClass();
                i3 = 4;
                break;
            case 2:
                i3 = em2.i(((Long) obj2).longValue());
                break;
            case 3:
                i3 = em2.i(((Long) obj2).longValue());
                break;
            case 4:
                i3 = em2.i(((Integer) obj2).intValue());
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
                if (obj2 instanceof n61) {
                    size2 = ((n61) obj2).size();
                    h2 = em2.h(size2);
                    i3 = h2 + size2;
                    break;
                } else {
                    i3 = em2.f((String) obj2);
                    break;
                }
            case 9:
                i3 = ((bw4) ((p3) obj2)).a(null);
                break;
            case 10:
                size2 = ((bw4) ((p3) obj2)).a(null);
                h2 = em2.h(size2);
                i3 = h2 + size2;
                break;
            case 11:
                if (obj2 instanceof n61) {
                    size2 = ((n61) obj2).size();
                    h2 = em2.h(size2);
                } else {
                    size2 = ((byte[]) obj2).length;
                    h2 = em2.h(size2);
                }
                i3 = h2 + size2;
                break;
            case 12:
                i3 = em2.h(((Integer) obj2).intValue());
                break;
            case 13:
                i3 = em2.i(((Integer) obj2).intValue());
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
                i3 = em2.h((intValue2 << 1) ^ (intValue2 >> 31));
                break;
            case 17:
                long longValue2 = ((Long) obj2).longValue();
                i3 = em2.i((longValue2 << 1) ^ (longValue2 >> 63));
                break;
            default:
                qj4.k("There is no way to get here, but the compiler thinks otherwise.");
                return 0;
        }
        return i3 + g2 + i4;
    }
}

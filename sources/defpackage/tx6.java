package defpackage;
public final class tx6 {
    public final b73 a;

    public tx6(ard ardVar, crd crdVar, k19 k19Var) {
        this.a = new b73(ardVar, crdVar, k19Var, (byte) 21);
    }

    public static int a(b73 b73Var, Object obj, Object obj2) {
        int i;
        int size;
        int h;
        int size2;
        int h2;
        ard ardVar = (ard) b73Var.b;
        int i2 = kj4.c;
        int i3 = 1;
        int g = op2.g(1);
        brd brdVar = erd.d;
        if (ardVar == brdVar) {
            g <<= 1;
        }
        switch (ardVar.ordinal()) {
            case 0:
                ((Double) obj).getClass();
                i = 8;
                break;
            case 1:
                ((Float) obj).getClass();
                i = 4;
                break;
            case 2:
                i = op2.i(((Long) obj).longValue());
                break;
            case 3:
                i = op2.i(((Long) obj).longValue());
                break;
            case 4:
                i = op2.i(((Integer) obj).intValue());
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
                if (obj instanceof q81) {
                    size = ((q81) obj).size();
                    h = op2.h(size);
                    i = size + h;
                    break;
                } else {
                    i = op2.f((String) obj);
                    break;
                }
            case 9:
                i = ((h45) ((p3) obj)).a(null);
                break;
            case 10:
                size = ((h45) ((p3) obj)).a(null);
                h = op2.h(size);
                i = size + h;
                break;
            case 11:
                if (obj instanceof q81) {
                    size = ((q81) obj).size();
                    h = op2.h(size);
                } else {
                    size = ((byte[]) obj).length;
                    h = op2.h(size);
                }
                i = size + h;
                break;
            case 12:
                i = op2.h(((Integer) obj).intValue());
                break;
            case 13:
                i = op2.i(((Integer) obj).intValue());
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
                i = op2.h((intValue << 1) ^ (intValue >> 31));
                break;
            case 17:
                long longValue = ((Long) obj).longValue();
                i = op2.i((longValue << 1) ^ (longValue >> 63));
                break;
            default:
                jr4.h("There is no way to get here, but the compiler thinks otherwise.");
                return 0;
        }
        int i4 = i + g;
        crd crdVar = (crd) b73Var.c;
        int g2 = op2.g(2);
        if (crdVar == brdVar) {
            g2 <<= 1;
        }
        switch (crdVar.ordinal()) {
            case 0:
                ((Double) obj2).getClass();
                i3 = 8;
                break;
            case 1:
                ((Float) obj2).getClass();
                i3 = 4;
                break;
            case 2:
                i3 = op2.i(((Long) obj2).longValue());
                break;
            case 3:
                i3 = op2.i(((Long) obj2).longValue());
                break;
            case 4:
                i3 = op2.i(((Integer) obj2).intValue());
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
                if (obj2 instanceof q81) {
                    size2 = ((q81) obj2).size();
                    h2 = op2.h(size2);
                    i3 = h2 + size2;
                    break;
                } else {
                    i3 = op2.f((String) obj2);
                    break;
                }
            case 9:
                i3 = ((h45) ((p3) obj2)).a(null);
                break;
            case 10:
                size2 = ((h45) ((p3) obj2)).a(null);
                h2 = op2.h(size2);
                i3 = h2 + size2;
                break;
            case 11:
                if (obj2 instanceof q81) {
                    size2 = ((q81) obj2).size();
                    h2 = op2.h(size2);
                } else {
                    size2 = ((byte[]) obj2).length;
                    h2 = op2.h(size2);
                }
                i3 = h2 + size2;
                break;
            case 12:
                i3 = op2.h(((Integer) obj2).intValue());
                break;
            case 13:
                i3 = op2.i(((Integer) obj2).intValue());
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
                i3 = op2.h((intValue2 << 1) ^ (intValue2 >> 31));
                break;
            case 17:
                long longValue2 = ((Long) obj2).longValue();
                i3 = op2.i((longValue2 << 1) ^ (longValue2 >> 63));
                break;
            default:
                jr4.h("There is no way to get here, but the compiler thinks otherwise.");
                return 0;
        }
        return i3 + g2 + i4;
    }
}

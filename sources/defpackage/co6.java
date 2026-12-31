package defpackage;
public final class co6 {
    public final oh2 a;

    public co6(zbg zbgVar, bcg bcgVar, rp8 rp8Var) {
        this.a = new oh2(zbgVar, bcgVar, rp8Var, (byte) 28);
    }

    public static int a(oh2 oh2Var, Object obj, Object obj2) {
        int i;
        int size;
        int h;
        int size2;
        int h2;
        zbg zbgVar = (zbg) oh2Var.b;
        int i2 = id4.c;
        int i3 = 1;
        int g = fl2.g(1);
        acg acgVar = dcg.d;
        if (zbgVar == acgVar) {
            g <<= 1;
        }
        switch (zbgVar.ordinal()) {
            case 0:
                ((Double) obj).getClass();
                i = 8;
                break;
            case 1:
                ((Float) obj).getClass();
                i = 4;
                break;
            case 2:
                i = fl2.i(((Long) obj).longValue());
                break;
            case 3:
                i = fl2.i(((Long) obj).longValue());
                break;
            case 4:
                i = fl2.i(((Integer) obj).intValue());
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
                if (obj instanceof v61) {
                    size = ((v61) obj).size();
                    h = fl2.h(size);
                    i = size + h;
                    break;
                } else {
                    i = fl2.f((String) obj);
                    break;
                }
            case 9:
                i = ((mx4) ((q3) obj)).a(null);
                break;
            case 10:
                size = ((mx4) ((q3) obj)).a(null);
                h = fl2.h(size);
                i = size + h;
                break;
            case 11:
                if (obj instanceof v61) {
                    size = ((v61) obj).size();
                    h = fl2.h(size);
                } else {
                    size = ((byte[]) obj).length;
                    h = fl2.h(size);
                }
                i = size + h;
                break;
            case 12:
                i = fl2.h(((Integer) obj).intValue());
                break;
            case 13:
                i = fl2.i(((Integer) obj).intValue());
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
                i = fl2.h((intValue << 1) ^ (intValue >> 31));
                break;
            case 17:
                long longValue = ((Long) obj).longValue();
                i = fl2.i((longValue << 1) ^ (longValue >> 63));
                break;
            default:
                tk4.h("There is no way to get here, but the compiler thinks otherwise.");
                return 0;
        }
        int i4 = i + g;
        bcg bcgVar = (bcg) oh2Var.c;
        int g2 = fl2.g(2);
        if (bcgVar == acgVar) {
            g2 <<= 1;
        }
        switch (bcgVar.ordinal()) {
            case 0:
                ((Double) obj2).getClass();
                i3 = 8;
                break;
            case 1:
                ((Float) obj2).getClass();
                i3 = 4;
                break;
            case 2:
                i3 = fl2.i(((Long) obj2).longValue());
                break;
            case 3:
                i3 = fl2.i(((Long) obj2).longValue());
                break;
            case 4:
                i3 = fl2.i(((Integer) obj2).intValue());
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
                if (obj2 instanceof v61) {
                    size2 = ((v61) obj2).size();
                    h2 = fl2.h(size2);
                    i3 = h2 + size2;
                    break;
                } else {
                    i3 = fl2.f((String) obj2);
                    break;
                }
            case 9:
                i3 = ((mx4) ((q3) obj2)).a(null);
                break;
            case 10:
                size2 = ((mx4) ((q3) obj2)).a(null);
                h2 = fl2.h(size2);
                i3 = h2 + size2;
                break;
            case 11:
                if (obj2 instanceof v61) {
                    size2 = ((v61) obj2).size();
                    h2 = fl2.h(size2);
                } else {
                    size2 = ((byte[]) obj2).length;
                    h2 = fl2.h(size2);
                }
                i3 = h2 + size2;
                break;
            case 12:
                i3 = fl2.h(((Integer) obj2).intValue());
                break;
            case 13:
                i3 = fl2.i(((Integer) obj2).intValue());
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
                i3 = fl2.h((intValue2 << 1) ^ (intValue2 >> 31));
                break;
            case 17:
                long longValue2 = ((Long) obj2).longValue();
                i3 = fl2.i((longValue2 << 1) ^ (longValue2 >> 63));
                break;
            default:
                tk4.h("There is no way to get here, but the compiler thinks otherwise.");
                return 0;
        }
        return i3 + g2 + i4;
    }
}

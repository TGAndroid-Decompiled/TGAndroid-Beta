package defpackage;
public final class ln6 {
    public final un3 a;

    public ln6(q8d q8dVar, s8d s8dVar, ap8 ap8Var) {
        this.a = new un3(q8dVar, s8dVar, ap8Var, (byte) 16);
    }

    public static int a(un3 un3Var, Object obj, Object obj2) {
        int i;
        int size;
        int h;
        int size2;
        int h2;
        q8d q8dVar = (q8d) un3Var.b;
        int i2 = qc4.c;
        int i3 = 1;
        int g = am2.g(1);
        r8d r8dVar = u8d.d;
        if (q8dVar == r8dVar) {
            g <<= 1;
        }
        switch (q8dVar.ordinal()) {
            case 0:
                ((Double) obj).getClass();
                i = 8;
                break;
            case 1:
                ((Float) obj).getClass();
                i = 4;
                break;
            case 2:
                i = am2.i(((Long) obj).longValue());
                break;
            case 3:
                i = am2.i(((Long) obj).longValue());
                break;
            case 4:
                i = am2.i(((Integer) obj).intValue());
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
                if (obj instanceof z51) {
                    size = ((z51) obj).size();
                    h = am2.h(size);
                    i = size + h;
                    break;
                } else {
                    i = am2.f((String) obj);
                    break;
                }
            case 9:
                i = ((xw4) ((p3) obj)).a(null);
                break;
            case 10:
                size = ((xw4) ((p3) obj)).a(null);
                h = am2.h(size);
                i = size + h;
                break;
            case 11:
                if (obj instanceof z51) {
                    size = ((z51) obj).size();
                    h = am2.h(size);
                } else {
                    size = ((byte[]) obj).length;
                    h = am2.h(size);
                }
                i = size + h;
                break;
            case 12:
                i = am2.h(((Integer) obj).intValue());
                break;
            case 13:
                i = am2.i(((Integer) obj).intValue());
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
                i = am2.h((intValue << 1) ^ (intValue >> 31));
                break;
            case 17:
                long longValue = ((Long) obj).longValue();
                i = am2.i((longValue << 1) ^ (longValue >> 63));
                break;
            default:
                kk4.i("There is no way to get here, but the compiler thinks otherwise.");
                return 0;
        }
        int i4 = i + g;
        s8d s8dVar = (s8d) un3Var.c;
        int g2 = am2.g(2);
        if (s8dVar == r8dVar) {
            g2 <<= 1;
        }
        switch (s8dVar.ordinal()) {
            case 0:
                ((Double) obj2).getClass();
                i3 = 8;
                break;
            case 1:
                ((Float) obj2).getClass();
                i3 = 4;
                break;
            case 2:
                i3 = am2.i(((Long) obj2).longValue());
                break;
            case 3:
                i3 = am2.i(((Long) obj2).longValue());
                break;
            case 4:
                i3 = am2.i(((Integer) obj2).intValue());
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
                if (obj2 instanceof z51) {
                    size2 = ((z51) obj2).size();
                    h2 = am2.h(size2);
                    i3 = h2 + size2;
                    break;
                } else {
                    i3 = am2.f((String) obj2);
                    break;
                }
            case 9:
                i3 = ((xw4) ((p3) obj2)).a(null);
                break;
            case 10:
                size2 = ((xw4) ((p3) obj2)).a(null);
                h2 = am2.h(size2);
                i3 = h2 + size2;
                break;
            case 11:
                if (obj2 instanceof z51) {
                    size2 = ((z51) obj2).size();
                    h2 = am2.h(size2);
                } else {
                    size2 = ((byte[]) obj2).length;
                    h2 = am2.h(size2);
                }
                i3 = h2 + size2;
                break;
            case 12:
                i3 = am2.h(((Integer) obj2).intValue());
                break;
            case 13:
                i3 = am2.i(((Integer) obj2).intValue());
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
                i3 = am2.h((intValue2 << 1) ^ (intValue2 >> 31));
                break;
            case 17:
                long longValue2 = ((Long) obj2).longValue();
                i3 = am2.i((longValue2 << 1) ^ (longValue2 >> 63));
                break;
            default:
                kk4.i("There is no way to get here, but the compiler thinks otherwise.");
                return 0;
        }
        return i3 + g2 + i4;
    }
}

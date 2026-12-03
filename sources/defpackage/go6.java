package defpackage;
public final class go6 {
    public final oo3 a;

    public go6(o9d o9dVar, q9d q9dVar, pp8 pp8Var) {
        this.a = new oo3(o9dVar, q9dVar, pp8Var, (byte) 16);
    }

    public static int a(oo3 oo3Var, Object obj, Object obj2) {
        int i;
        int size;
        int h;
        int size2;
        int h2;
        o9d o9dVar = (o9d) oo3Var.b;
        int i2 = md4.c;
        int i3 = 1;
        int g = pm2.g(1);
        p9d p9dVar = s9d.d;
        if (o9dVar == p9dVar) {
            g <<= 1;
        }
        switch (o9dVar.ordinal()) {
            case 0:
                ((Double) obj).getClass();
                i = 8;
                break;
            case 1:
                ((Float) obj).getClass();
                i = 4;
                break;
            case 2:
                i = pm2.i(((Long) obj).longValue());
                break;
            case 3:
                i = pm2.i(((Long) obj).longValue());
                break;
            case 4:
                i = pm2.i(((Integer) obj).intValue());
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
                    h = pm2.h(size);
                    i = size + h;
                    break;
                } else {
                    i = pm2.f((String) obj);
                    break;
                }
            case 9:
                i = ((tx4) ((p3) obj)).a(null);
                break;
            case 10:
                size = ((tx4) ((p3) obj)).a(null);
                h = pm2.h(size);
                i = size + h;
                break;
            case 11:
                if (obj instanceof m61) {
                    size = ((m61) obj).size();
                    h = pm2.h(size);
                } else {
                    size = ((byte[]) obj).length;
                    h = pm2.h(size);
                }
                i = size + h;
                break;
            case 12:
                i = pm2.h(((Integer) obj).intValue());
                break;
            case 13:
                i = pm2.i(((Integer) obj).intValue());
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
                i = pm2.h((intValue << 1) ^ (intValue >> 31));
                break;
            case 17:
                long longValue = ((Long) obj).longValue();
                i = pm2.i((longValue << 1) ^ (longValue >> 63));
                break;
            default:
                el4.i("There is no way to get here, but the compiler thinks otherwise.");
                return 0;
        }
        int i4 = i + g;
        q9d q9dVar = (q9d) oo3Var.c;
        int g2 = pm2.g(2);
        if (q9dVar == p9dVar) {
            g2 <<= 1;
        }
        switch (q9dVar.ordinal()) {
            case 0:
                ((Double) obj2).getClass();
                i3 = 8;
                break;
            case 1:
                ((Float) obj2).getClass();
                i3 = 4;
                break;
            case 2:
                i3 = pm2.i(((Long) obj2).longValue());
                break;
            case 3:
                i3 = pm2.i(((Long) obj2).longValue());
                break;
            case 4:
                i3 = pm2.i(((Integer) obj2).intValue());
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
                    h2 = pm2.h(size2);
                    i3 = h2 + size2;
                    break;
                } else {
                    i3 = pm2.f((String) obj2);
                    break;
                }
            case 9:
                i3 = ((tx4) ((p3) obj2)).a(null);
                break;
            case 10:
                size2 = ((tx4) ((p3) obj2)).a(null);
                h2 = pm2.h(size2);
                i3 = h2 + size2;
                break;
            case 11:
                if (obj2 instanceof m61) {
                    size2 = ((m61) obj2).size();
                    h2 = pm2.h(size2);
                } else {
                    size2 = ((byte[]) obj2).length;
                    h2 = pm2.h(size2);
                }
                i3 = h2 + size2;
                break;
            case 12:
                i3 = pm2.h(((Integer) obj2).intValue());
                break;
            case 13:
                i3 = pm2.i(((Integer) obj2).intValue());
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
                i3 = pm2.h((intValue2 << 1) ^ (intValue2 >> 31));
                break;
            case 17:
                long longValue2 = ((Long) obj2).longValue();
                i3 = pm2.i((longValue2 << 1) ^ (longValue2 >> 63));
                break;
            default:
                el4.i("There is no way to get here, but the compiler thinks otherwise.");
                return 0;
        }
        return i3 + g2 + i4;
    }
}

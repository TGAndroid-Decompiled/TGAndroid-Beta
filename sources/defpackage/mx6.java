package defpackage;
public final class mx6 {
    public final t63 a;

    public mx6(faf fafVar, haf hafVar, h19 h19Var) {
        this.a = new t63(fafVar, hafVar, h19Var, (byte) 21);
    }

    public static int a(t63 t63Var, Object obj, Object obj2) {
        int i;
        int size;
        int h;
        int size2;
        int h2;
        faf fafVar = (faf) t63Var.b;
        int i2 = dj4.c;
        int i3 = 1;
        int g = gp2.g(1);
        gaf gafVar = jaf.d;
        if (fafVar == gafVar) {
            g <<= 1;
        }
        switch (fafVar.ordinal()) {
            case 0:
                ((Double) obj).getClass();
                i = 8;
                break;
            case 1:
                ((Float) obj).getClass();
                i = 4;
                break;
            case 2:
                i = gp2.i(((Long) obj).longValue());
                break;
            case 3:
                i = gp2.i(((Long) obj).longValue());
                break;
            case 4:
                i = gp2.i(((Integer) obj).intValue());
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
                if (obj instanceof k81) {
                    size = ((k81) obj).size();
                    h = gp2.h(size);
                    i = size + h;
                    break;
                } else {
                    i = gp2.f((String) obj);
                    break;
                }
            case 9:
                i = ((c45) ((p3) obj)).a(null);
                break;
            case 10:
                size = ((c45) ((p3) obj)).a(null);
                h = gp2.h(size);
                i = size + h;
                break;
            case 11:
                if (obj instanceof k81) {
                    size = ((k81) obj).size();
                    h = gp2.h(size);
                } else {
                    size = ((byte[]) obj).length;
                    h = gp2.h(size);
                }
                i = size + h;
                break;
            case 12:
                i = gp2.h(((Integer) obj).intValue());
                break;
            case 13:
                i = gp2.i(((Integer) obj).intValue());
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
                i = gp2.h((intValue << 1) ^ (intValue >> 31));
                break;
            case 17:
                long longValue = ((Long) obj).longValue();
                i = gp2.i((longValue << 1) ^ (longValue >> 63));
                break;
            default:
                ar4.i("There is no way to get here, but the compiler thinks otherwise.");
                return 0;
        }
        int i4 = i + g;
        haf hafVar = (haf) t63Var.c;
        int g2 = gp2.g(2);
        if (hafVar == gafVar) {
            g2 <<= 1;
        }
        switch (hafVar.ordinal()) {
            case 0:
                ((Double) obj2).getClass();
                i3 = 8;
                break;
            case 1:
                ((Float) obj2).getClass();
                i3 = 4;
                break;
            case 2:
                i3 = gp2.i(((Long) obj2).longValue());
                break;
            case 3:
                i3 = gp2.i(((Long) obj2).longValue());
                break;
            case 4:
                i3 = gp2.i(((Integer) obj2).intValue());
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
                if (obj2 instanceof k81) {
                    size2 = ((k81) obj2).size();
                    h2 = gp2.h(size2);
                    i3 = h2 + size2;
                    break;
                } else {
                    i3 = gp2.f((String) obj2);
                    break;
                }
            case 9:
                i3 = ((c45) ((p3) obj2)).a(null);
                break;
            case 10:
                size2 = ((c45) ((p3) obj2)).a(null);
                h2 = gp2.h(size2);
                i3 = h2 + size2;
                break;
            case 11:
                if (obj2 instanceof k81) {
                    size2 = ((k81) obj2).size();
                    h2 = gp2.h(size2);
                } else {
                    size2 = ((byte[]) obj2).length;
                    h2 = gp2.h(size2);
                }
                i3 = h2 + size2;
                break;
            case 12:
                i3 = gp2.h(((Integer) obj2).intValue());
                break;
            case 13:
                i3 = gp2.i(((Integer) obj2).intValue());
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
                i3 = gp2.h((intValue2 << 1) ^ (intValue2 >> 31));
                break;
            case 17:
                long longValue2 = ((Long) obj2).longValue();
                i3 = gp2.i((longValue2 << 1) ^ (longValue2 >> 63));
                break;
            default:
                ar4.i("There is no way to get here, but the compiler thinks otherwise.");
                return 0;
        }
        return i3 + g2 + i4;
    }
}

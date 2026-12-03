package defpackage;
public abstract class maf {
    public static faf a;

    public static void a(int i, int i2) {
        String a2;
        if (i >= 0 && i < i2) {
            return;
        }
        if (i >= 0) {
            if (i2 < 0) {
                nf6.i(cn9.k(i2, "negative size: "));
                return;
            }
            a2 = naf.a("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i), Integer.valueOf(i2));
        } else {
            a2 = naf.a("%s (%s) must not be negative", "index", Integer.valueOf(i));
        }
        throw new IndexOutOfBoundsException(a2);
    }

    public static void b(int i, int i2, int i3) {
        String c;
        if (i >= 0 && i2 >= i && i2 <= i3) {
            return;
        }
        if (i >= 0 && i <= i3) {
            if (i2 >= 0 && i2 <= i3) {
                c = naf.a("end index (%s) must not be less than start index (%s)", Integer.valueOf(i2), Integer.valueOf(i));
            } else {
                c = c(i2, i3, "end index");
            }
        } else {
            c = c(i, i3, "start index");
        }
        throw new IndexOutOfBoundsException(c);
    }

    public static String c(int i, int i2, String str) {
        if (i < 0) {
            return naf.a("%s (%s) must not be negative", str, Integer.valueOf(i));
        }
        if (i2 >= 0) {
            return naf.a("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i), Integer.valueOf(i2));
        }
        nf6.i(cn9.k(i2, "negative size: "));
        return null;
    }

    public static synchronized b9f d(o7f o7fVar) {
        b9f b9fVar;
        synchronized (maf.class) {
            faf fafVar = a;
            if (fafVar == null) {
                fafVar = new faf((byte) 0);
                a = fafVar;
            }
            b9fVar = (b9f) fafVar.c(o7fVar);
        }
        return b9fVar;
    }
}

package defpackage;
public abstract class kef {
    public static def a;

    public static void a(int i, int i2) {
        String a2;
        if (i >= 0 && i < i2) {
            return;
        }
        if (i >= 0) {
            if (i2 < 0) {
                ei6.j(ms9.j(i2, "negative size: "));
                return;
            }
            a2 = lef.a("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i), Integer.valueOf(i2));
        } else {
            a2 = lef.a("%s (%s) must not be negative", "index", Integer.valueOf(i));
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
                c = lef.a("end index (%s) must not be less than start index (%s)", Integer.valueOf(i2), Integer.valueOf(i));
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
            return lef.a("%s (%s) must not be negative", str, Integer.valueOf(i));
        }
        if (i2 >= 0) {
            return lef.a("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i), Integer.valueOf(i2));
        }
        ei6.j(ms9.j(i2, "negative size: "));
        return null;
    }

    public static synchronized zcf d(nbf nbfVar) {
        zcf zcfVar;
        synchronized (kef.class) {
            def defVar = a;
            if (defVar == null) {
                defVar = new def((byte) 0);
                a = defVar;
            }
            zcfVar = (zcf) defVar.c(nbfVar);
        }
        return zcfVar;
    }
}

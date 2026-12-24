package defpackage;
public abstract class oof {
    public static aif a;

    public static synchronized dnf a(kmf kmfVar) {
        dnf dnfVar;
        synchronized (oof.class) {
            aif aifVar = a;
            if (aifVar == null) {
                aifVar = new aif((byte) 2);
                a = aifVar;
            }
            dnfVar = (dnf) aifVar.c(kmfVar);
        }
        return dnfVar;
    }

    public static void b(int i, int i2) {
        String a2;
        if (i >= 0 && i < i2) {
            return;
        }
        if (i >= 0) {
            if (i2 < 0) {
                vi6.i(nu9.k(i2, "negative size: "));
                return;
            }
            a2 = zof.a("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i), Integer.valueOf(i2));
        } else {
            a2 = zof.a("%s (%s) must not be negative", "index", Integer.valueOf(i));
        }
        throw new IndexOutOfBoundsException(a2);
    }

    public static synchronized dnf c() {
        dnf a2;
        synchronized (oof.class) {
            a2 = a(new Object());
        }
        return a2;
    }

    public static void d(int i, int i2, int i3) {
        String e;
        if (i >= 0 && i2 >= i && i2 <= i3) {
            return;
        }
        if (i >= 0 && i <= i3) {
            if (i2 >= 0 && i2 <= i3) {
                e = zof.a("end index (%s) must not be less than start index (%s)", Integer.valueOf(i2), Integer.valueOf(i));
            } else {
                e = e(i2, i3, "end index");
            }
        } else {
            e = e(i, i3, "start index");
        }
        throw new IndexOutOfBoundsException(e);
    }

    public static String e(int i, int i2, String str) {
        if (i < 0) {
            return zof.a("%s (%s) must not be negative", str, Integer.valueOf(i));
        }
        if (i2 >= 0) {
            return zof.a("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i), Integer.valueOf(i2));
        }
        vi6.i(nu9.k(i2, "negative size: "));
        return null;
    }
}

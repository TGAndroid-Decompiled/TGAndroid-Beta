package defpackage;
public abstract class nof {
    public static zhf a;

    public static synchronized cnf a(jmf jmfVar) {
        cnf cnfVar;
        synchronized (nof.class) {
            zhf zhfVar = a;
            if (zhfVar == null) {
                zhfVar = new zhf((byte) 2);
                a = zhfVar;
            }
            cnfVar = (cnf) zhfVar.c(jmfVar);
        }
        return cnfVar;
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
            a2 = yof.a("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i), Integer.valueOf(i2));
        } else {
            a2 = yof.a("%s (%s) must not be negative", "index", Integer.valueOf(i));
        }
        throw new IndexOutOfBoundsException(a2);
    }

    public static synchronized cnf c() {
        cnf a2;
        synchronized (nof.class) {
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
                e = yof.a("end index (%s) must not be less than start index (%s)", Integer.valueOf(i2), Integer.valueOf(i));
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
            return yof.a("%s (%s) must not be negative", str, Integer.valueOf(i));
        }
        if (i2 >= 0) {
            return yof.a("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i), Integer.valueOf(i2));
        }
        vi6.i(nu9.k(i2, "negative size: "));
        return null;
    }
}

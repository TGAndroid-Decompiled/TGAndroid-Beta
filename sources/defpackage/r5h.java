package defpackage;
public abstract class r5h {
    public static void a(ms9 ms9Var, krd krdVar) {
        boolean o;
        if (krdVar != null) {
            o = krdVar.a();
        } else {
            o = ord.I.o();
        }
        ms9Var.p(ord.u0(ord.xi, krdVar), o);
    }

    public static int b(jn0 jn0Var) {
        int i = 0;
        if (jn0Var == null) {
            return 0;
        }
        int c = c(jn0Var);
        int max = Math.max(0, jn0Var.c);
        if (max > 0) {
            i = an.M(xr1.i(max, 1, 24, 28));
        }
        return c + i;
    }

    public static int c(jn0 jn0Var) {
        int size;
        if (jn0Var == null) {
            size = 0;
        } else {
            size = jn0Var.k.size();
        }
        if (size <= 0) {
            return 0;
        }
        return an.M(((size - 1) << 4) + 12);
    }

    public static int d(jn0 jn0Var) {
        int size;
        if (jn0Var == null) {
            size = 0;
        } else {
            size = jn0Var.k.size();
        }
        if (size <= 0) {
            return 0;
        }
        return an.M(((size - 1) << 4) + 8);
    }
}

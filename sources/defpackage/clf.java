package defpackage;
public abstract class clf {
    public static void a(sr9 sr9Var, z6c z6cVar) {
        boolean o;
        if (z6cVar != null) {
            o = z6cVar.a();
        } else {
            o = d7c.I.o();
        }
        sr9Var.p(d7c.u0(d7c.xi, z6cVar), o);
    }

    public static int b(mn0 mn0Var) {
        int i = 0;
        if (mn0Var == null) {
            return 0;
        }
        int c = c(mn0Var);
        int max = Math.max(0, mn0Var.c);
        if (max > 0) {
            i = cn.M(bs1.i(max, 1, 24, 28));
        }
        return c + i;
    }

    public static int c(mn0 mn0Var) {
        int size;
        if (mn0Var == null) {
            size = 0;
        } else {
            size = mn0Var.k.size();
        }
        if (size <= 0) {
            return 0;
        }
        return cn.M(((size - 1) << 4) + 12);
    }

    public static int d(mn0 mn0Var) {
        int size;
        if (mn0Var == null) {
            size = 0;
        } else {
            size = mn0Var.k.size();
        }
        if (size <= 0) {
            return 0;
        }
        return cn.M(((size - 1) << 4) + 8);
    }
}

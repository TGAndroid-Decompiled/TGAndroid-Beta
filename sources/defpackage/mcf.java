package defpackage;
public abstract class mcf {
    public static void a(yl9 yl9Var, k0c k0cVar) {
        boolean o;
        if (k0cVar != null) {
            o = k0cVar.a();
        } else {
            o = p0c.I.o();
        }
        yl9Var.p(p0c.u0(p0c.xi, k0cVar), o);
    }

    public static int b(vl0 vl0Var) {
        int i = 0;
        if (vl0Var == null) {
            return 0;
        }
        int c = c(vl0Var);
        int max = Math.max(0, vl0Var.c);
        if (max > 0) {
            i = bm.M(xr1.l(max, 1, 24, 28));
        }
        return c + i;
    }

    public static int c(vl0 vl0Var) {
        int size;
        if (vl0Var == null) {
            size = 0;
        } else {
            size = vl0Var.k.size();
        }
        if (size <= 0) {
            return 0;
        }
        return bm.M(((size - 1) << 4) + 12);
    }

    public static int d(vl0 vl0Var) {
        int size;
        if (vl0Var == null) {
            size = 0;
        } else {
            size = vl0Var.k.size();
        }
        if (size <= 0) {
            return 0;
        }
        return bm.M(((size - 1) << 4) + 8);
    }
}

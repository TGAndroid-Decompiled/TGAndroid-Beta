package defpackage;
public abstract class kmf {
    public static void a(ss9 ss9Var, h8c h8cVar) {
        boolean o;
        if (h8cVar != null) {
            o = h8cVar.a();
        } else {
            o = l8c.I.o();
        }
        ss9Var.p(l8c.u0(l8c.xi, h8cVar), o);
    }

    public static int b(nn0 nn0Var) {
        int i = 0;
        if (nn0Var == null) {
            return 0;
        }
        int c = c(nn0Var);
        int max = Math.max(0, nn0Var.c);
        if (max > 0) {
            i = cn.M(ds1.i(max, 1, 24, 28));
        }
        return c + i;
    }

    public static int c(nn0 nn0Var) {
        int size;
        if (nn0Var == null) {
            size = 0;
        } else {
            size = nn0Var.k.size();
        }
        if (size <= 0) {
            return 0;
        }
        return cn.M(((size - 1) << 4) + 12);
    }

    public static int d(nn0 nn0Var) {
        int size;
        if (nn0Var == null) {
            size = 0;
        } else {
            size = nn0Var.k.size();
        }
        if (size <= 0) {
            return 0;
        }
        return cn.M(((size - 1) << 4) + 8);
    }
}

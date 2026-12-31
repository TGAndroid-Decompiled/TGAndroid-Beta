package defpackage;
public abstract class a8i {
    public static void a(pf9 pf9Var, wue wueVar) {
        boolean o;
        if (wueVar != null) {
            o = wueVar.a();
        } else {
            o = ave.I.o();
        }
        pf9Var.p(ave.u0(ave.xi, wueVar), o);
    }

    public static int b(hm0 hm0Var) {
        int i = 0;
        if (hm0Var == null) {
            return 0;
        }
        int c = c(hm0Var);
        int max = Math.max(0, hm0Var.c);
        if (max > 0) {
            i = pm.M(vp1.i(max, 1, 24, 28));
        }
        return c + i;
    }

    public static int c(hm0 hm0Var) {
        int size;
        if (hm0Var == null) {
            size = 0;
        } else {
            size = hm0Var.k.size();
        }
        if (size <= 0) {
            return 0;
        }
        return pm.M(((size - 1) << 4) + 12);
    }

    public static int d(hm0 hm0Var) {
        int size;
        if (hm0Var == null) {
            size = 0;
        } else {
            size = hm0Var.k.size();
        }
        if (size <= 0) {
            return 0;
        }
        return pm.M(((size - 1) << 4) + 8);
    }
}

package defpackage;
public abstract class hwh {
    public static void a(ij9 ij9Var, wie wieVar) {
        boolean o;
        if (wieVar != null) {
            o = wieVar.a();
        } else {
            o = aje.I.o();
        }
        ij9Var.p(aje.u0(aje.xi, wieVar), o);
    }

    public static int b(nm0 nm0Var) {
        int i = 0;
        if (nm0Var == null) {
            return 0;
        }
        int c = c(nm0Var);
        int max = Math.max(0, nm0Var.c);
        if (max > 0) {
            i = nm.M(mq1.i(max, 1, 24, 28));
        }
        return c + i;
    }

    public static int c(nm0 nm0Var) {
        int size;
        if (nm0Var == null) {
            size = 0;
        } else {
            size = nm0Var.k.size();
        }
        if (size <= 0) {
            return 0;
        }
        return nm.M(((size - 1) << 4) + 12);
    }

    public static int d(nm0 nm0Var) {
        int size;
        if (nm0Var == null) {
            size = 0;
        } else {
            size = nm0Var.k.size();
        }
        if (size <= 0) {
            return 0;
        }
        return nm.M(((size - 1) << 4) + 8);
    }
}

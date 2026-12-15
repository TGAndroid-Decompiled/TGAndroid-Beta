package defpackage;
public abstract class e9f {
    public static void a(ak9 ak9Var, ayb aybVar) {
        boolean o;
        if (aybVar != null) {
            o = aybVar.a();
        } else {
            o = eyb.I.o();
        }
        ak9Var.p(eyb.u0(eyb.xi, aybVar), o);
    }

    public static int b(wl0 wl0Var) {
        int i = 0;
        if (wl0Var == null) {
            return 0;
        }
        int c = c(wl0Var);
        int max = Math.max(0, wl0Var.c);
        if (max > 0) {
            i = bm.M(ds1.l(max, 1, 24, 28));
        }
        return c + i;
    }

    public static int c(wl0 wl0Var) {
        int size;
        if (wl0Var == null) {
            size = 0;
        } else {
            size = wl0Var.k.size();
        }
        if (size <= 0) {
            return 0;
        }
        return bm.M(((size - 1) << 4) + 12);
    }

    public static int d(wl0 wl0Var) {
        int size;
        if (wl0Var == null) {
            size = 0;
        } else {
            size = wl0Var.k.size();
        }
        if (size <= 0) {
            return 0;
        }
        return bm.M(((size - 1) << 4) + 8);
    }
}

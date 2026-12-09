package defpackage;
public abstract class g7f {
    public static void a(dj9 dj9Var, iwb iwbVar) {
        boolean o;
        if (iwbVar != null) {
            o = iwbVar.b();
        } else {
            o = nwb.I.o();
        }
        dj9Var.p(nwb.w0(nwb.Di, iwbVar), o);
    }

    public static int b(vl0 vl0Var) {
        int i = 0;
        if (vl0Var == null) {
            return 0;
        }
        int c = c(vl0Var);
        int max = Math.max(0, vl0Var.c);
        if (max > 0) {
            i = bm.M(nq1.j(max, 1, 24, 28));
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

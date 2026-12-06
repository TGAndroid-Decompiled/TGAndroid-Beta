package defpackage;
public abstract class l6f {
    public static void a(ai9 ai9Var, nvb nvbVar) {
        boolean o;
        if (nvbVar != null) {
            o = nvbVar.b();
        } else {
            o = svb.I.o();
        }
        ai9Var.p(svb.w0(svb.Di, nvbVar), o);
    }

    public static int b(ql0 ql0Var) {
        int i = 0;
        if (ql0Var == null) {
            return 0;
        }
        int c = c(ql0Var);
        int max = Math.max(0, ql0Var.c);
        if (max > 0) {
            i = ul.M(iq1.j(max, 1, 24, 28));
        }
        return c + i;
    }

    public static int c(ql0 ql0Var) {
        int size;
        if (ql0Var == null) {
            size = 0;
        } else {
            size = ql0Var.k.size();
        }
        if (size <= 0) {
            return 0;
        }
        return ul.M(((size - 1) << 4) + 12);
    }

    public static int d(ql0 ql0Var) {
        int size;
        if (ql0Var == null) {
            size = 0;
        } else {
            size = ql0Var.k.size();
        }
        if (size <= 0) {
            return 0;
        }
        return ul.M(((size - 1) << 4) + 8);
    }
}

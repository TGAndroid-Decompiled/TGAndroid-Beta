package defpackage;
public abstract class k4f {
    public static void a(jg9 jg9Var, rtb rtbVar) {
        boolean o;
        if (rtbVar != null) {
            o = rtbVar.b();
        } else {
            o = wtb.I.o();
        }
        jg9Var.p(wtb.v0(wtb.Fi, rtbVar), o);
    }

    public static int b(jl0 jl0Var) {
        int i = 0;
        if (jl0Var == null) {
            return 0;
        }
        int c = c(jl0Var);
        int max = Math.max(0, jl0Var.c);
        if (max > 0) {
            i = ol.M(cq1.h(max, 1, 24, 28));
        }
        return c + i;
    }

    public static int c(jl0 jl0Var) {
        int size;
        if (jl0Var == null) {
            size = 0;
        } else {
            size = jl0Var.k.size();
        }
        if (size <= 0) {
            return 0;
        }
        return ol.M(((size - 1) << 4) + 12);
    }

    public static int d(jl0 jl0Var) {
        int size;
        if (jl0Var == null) {
            size = 0;
        } else {
            size = jl0Var.k.size();
        }
        if (size <= 0) {
            return 0;
        }
        return ol.M(((size - 1) << 4) + 8);
    }
}

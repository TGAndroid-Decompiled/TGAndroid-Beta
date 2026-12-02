package defpackage;
public abstract class l4f {
    public static void a(kg9 kg9Var, stb stbVar) {
        boolean o;
        if (stbVar != null) {
            o = stbVar.b();
        } else {
            o = xtb.I.o();
        }
        kg9Var.p(xtb.v0(xtb.Fi, stbVar), o);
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

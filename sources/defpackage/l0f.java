package defpackage;
public abstract class l0f {
    public static void a(id9 id9Var, kqb kqbVar) {
        boolean o;
        if (kqbVar != null) {
            o = kqbVar.a();
        } else {
            o = pqb.I.o();
        }
        id9Var.p(pqb.v0(pqb.Fi, kqbVar), o);
    }

    public static int b(mk0 mk0Var) {
        int i = 0;
        if (mk0Var == null) {
            return 0;
        }
        int c = c(mk0Var);
        int max = Math.max(0, mk0Var.c);
        if (max > 0) {
            i = gl.M(dp1.h(max, 1, 24, 28));
        }
        return c + i;
    }

    public static int c(mk0 mk0Var) {
        int size;
        if (mk0Var == null) {
            size = 0;
        } else {
            size = mk0Var.k.size();
        }
        if (size <= 0) {
            return 0;
        }
        return gl.M(((size - 1) << 4) + 12);
    }

    public static int d(mk0 mk0Var) {
        int size;
        if (mk0Var == null) {
            size = 0;
        } else {
            size = mk0Var.k.size();
        }
        if (size <= 0) {
            return 0;
        }
        return gl.M(((size - 1) << 4) + 8);
    }
}

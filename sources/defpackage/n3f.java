package defpackage;
public abstract class n3f {
    public static void a(uf9 uf9Var, atb atbVar) {
        boolean o;
        if (atbVar != null) {
            o = atbVar.b();
        } else {
            o = etb.I.o();
        }
        uf9Var.p(etb.v0(etb.Fi, atbVar), o);
    }

    public static int b(xk0 xk0Var) {
        int i = 0;
        if (xk0Var == null) {
            return 0;
        }
        int c = c(xk0Var);
        int max = Math.max(0, xk0Var.c);
        if (max > 0) {
            i = gl.M(pp1.h(max, 1, 24, 28));
        }
        return c + i;
    }

    public static int c(xk0 xk0Var) {
        int size;
        if (xk0Var == null) {
            size = 0;
        } else {
            size = xk0Var.k.size();
        }
        if (size <= 0) {
            return 0;
        }
        return gl.M(((size - 1) << 4) + 12);
    }

    public static int d(xk0 xk0Var) {
        int size;
        if (xk0Var == null) {
            size = 0;
        } else {
            size = xk0Var.k.size();
        }
        if (size <= 0) {
            return 0;
        }
        return gl.M(((size - 1) << 4) + 8);
    }
}

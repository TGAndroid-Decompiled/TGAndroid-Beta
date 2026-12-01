package defpackage;
public abstract class j3f {
    public static void a(qf9 qf9Var, vsb vsbVar) {
        boolean o;
        if (vsbVar != null) {
            o = vsbVar.b();
        } else {
            o = zsb.I.o();
        }
        qf9Var.p(zsb.v0(zsb.Fi, vsbVar), o);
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

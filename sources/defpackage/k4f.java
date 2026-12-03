package defpackage;
public abstract class k4f {
    public static void a(kg9 kg9Var, stb stbVar) {
        boolean o;
        if (stbVar != null) {
            o = stbVar.b();
        } else {
            o = wtb.I.o();
        }
        kg9Var.p(wtb.v0(wtb.Fi, stbVar), o);
    }

    public static int b(kl0 kl0Var) {
        int i = 0;
        if (kl0Var == null) {
            return 0;
        }
        int c = c(kl0Var);
        int max = Math.max(0, kl0Var.c);
        if (max > 0) {
            i = pl.M(dq1.i(max, 1, 24, 28));
        }
        return c + i;
    }

    public static int c(kl0 kl0Var) {
        int size;
        if (kl0Var == null) {
            size = 0;
        } else {
            size = kl0Var.k.size();
        }
        if (size <= 0) {
            return 0;
        }
        return pl.M(((size - 1) << 4) + 12);
    }

    public static int d(kl0 kl0Var) {
        int size;
        if (kl0Var == null) {
            size = 0;
        } else {
            size = kl0Var.k.size();
        }
        if (size <= 0) {
            return 0;
        }
        return pl.M(((size - 1) << 4) + 8);
    }
}

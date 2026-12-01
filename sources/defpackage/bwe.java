package defpackage;
public abstract class bwe {
    public static final void a(qy2 qy2Var) {
        gy5 gy5Var = (gy5) qy2Var.get(pi5.c);
        if (gy5Var != null && !gy5Var.isActive()) {
            throw gy5Var.getCancellationException();
        }
    }

    public static final gy5 b(qy2 qy2Var) {
        gy5 gy5Var = (gy5) qy2Var.get(pi5.c);
        if (gy5Var != null) {
            return gy5Var;
        }
        a95.h(qy2Var, "Current context doesn't contain Job in it: ");
        return null;
    }

    public static final kq3 c(gy5 gy5Var, boolean z, ky5 ky5Var) {
        if (gy5Var instanceof uy5) {
            return ((uy5) gy5Var).z(z, ky5Var);
        }
        return gy5Var.invokeOnCompletion(ky5Var.k(), z, new ru4(1, ky5Var, ky5.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0));
    }
}

package defpackage;
public abstract class qte {
    public static final void a(sy2 sy2Var) {
        ax5 ax5Var = (ax5) sy2Var.get(jh5.c);
        if (ax5Var != null && !ax5Var.isActive()) {
            throw ax5Var.getCancellationException();
        }
    }

    public static final ax5 b(sy2 sy2Var) {
        ax5 ax5Var = (ax5) sy2Var.get(jh5.c);
        if (ax5Var != null) {
            return ax5Var;
        }
        no5.h(sy2Var, "Current context doesn't contain Job in it: ");
        return null;
    }

    public static final lq3 c(ax5 ax5Var, boolean z, ex5 ex5Var) {
        if (ax5Var instanceof ox5) {
            return ((ox5) ax5Var).z(z, ex5Var);
        }
        return ax5Var.invokeOnCompletion(ex5Var.k(), z, new vt4(1, ex5Var, ex5.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0));
    }
}

package defpackage;
public abstract class tph {
    public static final void a(hz2 hz2Var) {
        h26 h26Var = (h26) hz2Var.get(gn7.b);
        if (h26Var != null && !h26Var.isActive()) {
            throw h26Var.getCancellationException();
        }
    }

    public static final h26 b(hz2 hz2Var) {
        h26 h26Var = (h26) hz2Var.get(gn7.b);
        if (h26Var != null) {
            return h26Var;
        }
        ua5.j(hz2Var, "Current context doesn't contain Job in it: ");
        return null;
    }

    public static final ts3 c(h26 h26Var, boolean z, l26 l26Var) {
        if (h26Var instanceof v26) {
            return ((v26) h26Var).z(z, l26Var);
        }
        return h26Var.invokeOnCompletion(l26Var.k(), z, new vx4(1, l26Var, l26.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0));
    }
}

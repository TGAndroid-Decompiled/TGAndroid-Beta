package defpackage;
public abstract class s1i {
    public static final void a(ux2 ux2Var) {
        xy5 xy5Var = (xy5) ux2Var.get(fk7.c);
        if (xy5Var != null && !xy5Var.isActive()) {
            throw xy5Var.getCancellationException();
        }
    }

    public static final xy5 b(ux2 ux2Var) {
        xy5 xy5Var = (xy5) ux2Var.get(fk7.c);
        if (xy5Var != null) {
            return xy5Var;
        }
        c85.j(ux2Var, "Current context doesn't contain Job in it: ");
        return null;
    }

    public static final er3 c(xy5 xy5Var, boolean z, bz5 bz5Var) {
        if (xy5Var instanceof lz5) {
            return ((lz5) xy5Var).z(z, bz5Var);
        }
        return xy5Var.invokeOnCompletion(bz5Var.k(), z, new gv4(1, bz5Var, bz5.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0));
    }
}

package defpackage;
public abstract class i1f {
    public static final void a(d03 d03Var) {
        p16 p16Var = (p16) d03Var.get(xl5.c);
        if (p16Var != null && !p16Var.isActive()) {
            throw p16Var.getCancellationException();
        }
    }

    public static final p16 b(d03 d03Var) {
        p16 p16Var = (p16) d03Var.get(xl5.c);
        if (p16Var != null) {
            return p16Var;
        }
        e95.j(d03Var, "Current context doesn't contain Job in it: ");
        return null;
    }

    public static final bs3 c(p16 p16Var, boolean z, t16 t16Var) {
        if (p16Var instanceof d26) {
            return ((d26) p16Var).z(z, t16Var);
        }
        return p16Var.invokeOnCompletion(t16Var.k(), z, new pw4(1, t16Var, t16.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0));
    }
}

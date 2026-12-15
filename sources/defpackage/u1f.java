package defpackage;
public abstract class u1f {
    public static final void a(d03 d03Var) {
        s16 s16Var = (s16) d03Var.get(am5.c);
        if (s16Var != null && !s16Var.isActive()) {
            throw s16Var.getCancellationException();
        }
    }

    public static final s16 b(d03 d03Var) {
        s16 s16Var = (s16) d03Var.get(am5.c);
        if (s16Var != null) {
            return s16Var;
        }
        h95.j(d03Var, "Current context doesn't contain Job in it: ");
        return null;
    }

    public static final es3 c(s16 s16Var, boolean z, w16 w16Var) {
        if (s16Var instanceof g26) {
            return ((g26) s16Var).z(z, w16Var);
        }
        return s16Var.invokeOnCompletion(w16Var.k(), z, new sw4(1, w16Var, w16.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0));
    }
}

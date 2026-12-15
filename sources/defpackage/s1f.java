package defpackage;
public abstract class s1f {
    public static final void a(d03 d03Var) {
        r16 r16Var = (r16) d03Var.get(zl5.c);
        if (r16Var != null && !r16Var.isActive()) {
            throw r16Var.getCancellationException();
        }
    }

    public static final r16 b(d03 d03Var) {
        r16 r16Var = (r16) d03Var.get(zl5.c);
        if (r16Var != null) {
            return r16Var;
        }
        g95.j(d03Var, "Current context doesn't contain Job in it: ");
        return null;
    }

    public static final ds3 c(r16 r16Var, boolean z, v16 v16Var) {
        if (r16Var instanceof f26) {
            return ((f26) r16Var).z(z, v16Var);
        }
        return r16Var.invokeOnCompletion(v16Var.k(), z, new rw4(1, v16Var, v16.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0));
    }
}

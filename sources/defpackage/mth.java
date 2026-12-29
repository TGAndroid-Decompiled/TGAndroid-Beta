package defpackage;
public abstract class mth {
    public static final void a(jz2 jz2Var) {
        i26 i26Var = (i26) jz2Var.get(lo7.b);
        if (i26Var != null && !i26Var.isActive()) {
            throw i26Var.getCancellationException();
        }
    }

    public static final i26 b(jz2 jz2Var) {
        i26 i26Var = (i26) jz2Var.get(lo7.b);
        if (i26Var != null) {
            return i26Var;
        }
        wa5.j(jz2Var, "Current context doesn't contain Job in it: ");
        return null;
    }

    public static final us3 c(i26 i26Var, boolean z, m26 m26Var) {
        if (i26Var instanceof w26) {
            return ((w26) i26Var).z(z, m26Var);
        }
        return i26Var.invokeOnCompletion(m26Var.k(), z, new wx4(1, m26Var, m26.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0));
    }
}

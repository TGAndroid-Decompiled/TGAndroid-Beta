package defpackage;
public abstract class cxe {
    public static final void a(jz2 jz2Var) {
        az5 az5Var = (az5) jz2Var.get(jj5.c);
        if (az5Var != null && !az5Var.isActive()) {
            throw az5Var.getCancellationException();
        }
    }

    public static final az5 b(jz2 jz2Var) {
        az5 az5Var = (az5) jz2Var.get(jj5.c);
        if (az5Var != null) {
            return az5Var;
        }
        u95.h(jz2Var, "Current context doesn't contain Job in it: ");
        return null;
    }

    public static final fr3 c(az5 az5Var, boolean z, ez5 ez5Var) {
        if (az5Var instanceof oz5) {
            return ((oz5) az5Var).z(z, ez5Var);
        }
        return az5Var.invokeOnCompletion(ez5Var.k(), z, new kv4(1, ez5Var, ez5.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0));
    }
}

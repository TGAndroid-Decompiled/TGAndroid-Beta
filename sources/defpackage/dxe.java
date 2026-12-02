package defpackage;
public abstract class dxe {
    public static final void a(jz2 jz2Var) {
        bz5 bz5Var = (bz5) jz2Var.get(kj5.c);
        if (bz5Var != null && !bz5Var.isActive()) {
            throw bz5Var.getCancellationException();
        }
    }

    public static final bz5 b(jz2 jz2Var) {
        bz5 bz5Var = (bz5) jz2Var.get(kj5.c);
        if (bz5Var != null) {
            return bz5Var;
        }
        v95.h(jz2Var, "Current context doesn't contain Job in it: ");
        return null;
    }

    public static final fr3 c(bz5 bz5Var, boolean z, fz5 fz5Var) {
        if (bz5Var instanceof pz5) {
            return ((pz5) bz5Var).z(z, fz5Var);
        }
        return bz5Var.invokeOnCompletion(fz5Var.k(), z, new lv4(1, fz5Var, fz5.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0));
    }
}

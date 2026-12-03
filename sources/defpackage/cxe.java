package defpackage;
public abstract class cxe {
    public static final void a(kz2 kz2Var) {
        cz5 cz5Var = (cz5) kz2Var.get(lj5.c);
        if (cz5Var != null && !cz5Var.isActive()) {
            throw cz5Var.getCancellationException();
        }
    }

    public static final cz5 b(kz2 kz2Var) {
        cz5 cz5Var = (cz5) kz2Var.get(lj5.c);
        if (cz5Var != null) {
            return cz5Var;
        }
        w95.i(kz2Var, "Current context doesn't contain Job in it: ");
        return null;
    }

    public static final gr3 c(cz5 cz5Var, boolean z, gz5 gz5Var) {
        if (cz5Var instanceof qz5) {
            return ((qz5) cz5Var).z(z, gz5Var);
        }
        return cz5Var.invokeOnCompletion(gz5Var.k(), z, new mv4(1, gz5Var, gz5.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0));
    }
}

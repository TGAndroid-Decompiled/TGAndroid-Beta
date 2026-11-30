package defpackage;
public abstract class dte {
    public static final void a(vx2 vx2Var) {
        fw5 fw5Var = (fw5) vx2Var.get(og5.c);
        if (fw5Var != null && !fw5Var.isActive()) {
            throw fw5Var.getCancellationException();
        }
    }

    public static final fw5 b(vx2 vx2Var) {
        fw5 fw5Var = (fw5) vx2Var.get(og5.c);
        if (fw5Var != null) {
            return fw5Var;
        }
        kr5.h(vx2Var, "Current context doesn't contain Job in it: ");
        return null;
    }

    public static final op3 c(fw5 fw5Var, boolean z, jw5 jw5Var) {
        if (fw5Var instanceof tw5) {
            return ((tw5) fw5Var).z(z, jw5Var);
        }
        return fw5Var.invokeOnCompletion(jw5Var.k(), z, new qt4(1, jw5Var, jw5.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0));
    }
}

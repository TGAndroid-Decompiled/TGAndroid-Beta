package defpackage;
public final class g12 implements Runnable {
    public final byte a;
    public final w22 b;
    public final boolean c;

    public g12(w22 w22Var, boolean z, byte b) {
        this.a = b;
        this.b = w22Var;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        w22 w22Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    w22Var.C0.setVisibility(8);
                    return;
                }
                return;
            case 1:
                if (!z) {
                    w22Var.E0.setVisibility(8);
                    return;
                }
                return;
            default:
                if (z) {
                    w22Var.B2.setVisibility(4);
                    return;
                } else {
                    w22Var.getClass();
                    return;
                }
        }
    }
}

package defpackage;
public final class i12 implements Runnable {
    public final byte a;
    public final v22 b;
    public final boolean c;

    public i12(v22 v22Var, boolean z, byte b) {
        this.a = b;
        this.b = v22Var;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        v22 v22Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    v22Var.F0.setVisibility(8);
                    return;
                }
                return;
            case 1:
                if (!z) {
                    v22Var.H0.setVisibility(8);
                    return;
                }
                return;
            default:
                if (z) {
                    v22Var.E2.setVisibility(4);
                    return;
                } else {
                    v22Var.getClass();
                    return;
                }
        }
    }
}

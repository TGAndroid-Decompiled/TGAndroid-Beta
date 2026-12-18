package defpackage;
public final class n22 implements Runnable {
    public final byte a;
    public final d42 b;
    public final boolean c;

    public n22(d42 d42Var, boolean z, byte b) {
        this.a = b;
        this.b = d42Var;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        d42 d42Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    d42Var.F0.setVisibility(8);
                    return;
                }
                return;
            case 1:
                if (!z) {
                    d42Var.H0.setVisibility(8);
                    return;
                }
                return;
            default:
                if (z) {
                    d42Var.E2.setVisibility(4);
                    return;
                } else {
                    d42Var.getClass();
                    return;
                }
        }
    }
}

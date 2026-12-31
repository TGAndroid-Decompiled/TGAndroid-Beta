package defpackage;
public final class f02 implements Runnable {
    public final byte a;
    public final s12 b;
    public final boolean c;

    public f02(s12 s12Var, boolean z, byte b) {
        this.a = b;
        this.b = s12Var;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        s12 s12Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    s12Var.F0.setVisibility(8);
                    return;
                }
                return;
            case 1:
                if (!z) {
                    s12Var.H0.setVisibility(8);
                    return;
                }
                return;
            default:
                if (z) {
                    s12Var.E2.setVisibility(4);
                    return;
                } else {
                    s12Var.getClass();
                    return;
                }
        }
    }
}

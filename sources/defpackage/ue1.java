package defpackage;
public final class ue1 implements Runnable {
    public final byte a;
    public final ve1 b;
    public final boolean c;

    public ue1(ve1 ve1Var, boolean z, byte b) {
        this.a = b;
        this.b = ve1Var;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        ve1 ve1Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    ve1Var.Y0.setVisibility(8);
                    return;
                }
                return;
            default:
                if (!z) {
                    ve1Var.c1.setVisibility(8);
                    return;
                }
                return;
        }
    }
}

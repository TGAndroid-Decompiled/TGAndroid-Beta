package defpackage;
public final class gc1 implements Runnable {
    public final byte a;
    public final hc1 b;
    public final boolean c;

    public gc1(hc1 hc1Var, boolean z, byte b) {
        this.a = b;
        this.b = hc1Var;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        hc1 hc1Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    hc1Var.V0.setVisibility(8);
                    return;
                }
                return;
            default:
                if (!z) {
                    hc1Var.Z0.setVisibility(8);
                    return;
                }
                return;
        }
    }
}

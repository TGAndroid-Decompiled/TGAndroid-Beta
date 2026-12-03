package defpackage;
public final class tc1 implements Runnable {
    public final byte a;
    public final uc1 b;
    public final boolean c;

    public tc1(uc1 uc1Var, boolean z, byte b) {
        this.a = b;
        this.b = uc1Var;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        uc1 uc1Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    uc1Var.V0.setVisibility(8);
                    return;
                }
                return;
            default:
                if (!z) {
                    uc1Var.Z0.setVisibility(8);
                    return;
                }
                return;
        }
    }
}

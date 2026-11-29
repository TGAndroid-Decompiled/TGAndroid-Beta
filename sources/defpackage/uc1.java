package defpackage;
public final class uc1 implements Runnable {
    public final byte a;
    public final vc1 b;
    public final boolean c;

    public uc1(vc1 vc1Var, boolean z, byte b) {
        this.a = b;
        this.b = vc1Var;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        vc1 vc1Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    vc1Var.V0.setVisibility(8);
                    return;
                }
                return;
            default:
                if (!z) {
                    vc1Var.Z0.setVisibility(8);
                    return;
                }
                return;
        }
    }
}

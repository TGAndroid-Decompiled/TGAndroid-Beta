package defpackage;
public final class vb1 implements Runnable {
    public final byte a;
    public final wb1 b;
    public final boolean c;

    public vb1(wb1 wb1Var, boolean z, byte b) {
        this.a = b;
        this.b = wb1Var;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        wb1 wb1Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    wb1Var.V0.setVisibility(8);
                    return;
                }
                return;
            default:
                if (!z) {
                    wb1Var.Z0.setVisibility(8);
                    return;
                }
                return;
        }
    }
}

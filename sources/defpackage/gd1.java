package defpackage;
public final class gd1 implements Runnable {
    public final byte a;
    public final hd1 b;
    public final boolean c;

    public gd1(hd1 hd1Var, boolean z, byte b) {
        this.a = b;
        this.b = hd1Var;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        hd1 hd1Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    hd1Var.V0.setVisibility(8);
                    return;
                }
                return;
            default:
                if (!z) {
                    hd1Var.Z0.setVisibility(8);
                    return;
                }
                return;
        }
    }
}

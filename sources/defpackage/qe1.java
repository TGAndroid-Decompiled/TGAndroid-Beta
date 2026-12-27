package defpackage;
public final class qe1 implements Runnable {
    public final byte a;
    public final re1 b;
    public final boolean c;

    public qe1(re1 re1Var, boolean z, byte b) {
        this.a = b;
        this.b = re1Var;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        re1 re1Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    re1Var.Y0.setVisibility(8);
                    return;
                }
                return;
            default:
                if (!z) {
                    re1Var.c1.setVisibility(8);
                    return;
                }
                return;
        }
    }
}

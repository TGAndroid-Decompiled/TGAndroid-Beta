package defpackage;
public final class k32 implements Runnable {
    public final byte a;
    public final a52 b;
    public final boolean c;

    public k32(a52 a52Var, boolean z, byte b) {
        this.a = b;
        this.b = a52Var;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        a52 a52Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    a52Var.F0.setVisibility(8);
                    return;
                }
                return;
            case 1:
                if (!z) {
                    a52Var.H0.setVisibility(8);
                    return;
                }
                return;
            default:
                if (z) {
                    a52Var.E2.setVisibility(4);
                    return;
                } else {
                    a52Var.getClass();
                    return;
                }
        }
    }
}

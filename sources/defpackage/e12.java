package defpackage;
public final class e12 implements Runnable {
    public final byte a;
    public final u22 b;
    public final boolean c;

    public e12(u22 u22Var, boolean z, byte b) {
        this.a = b;
        this.b = u22Var;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        u22 u22Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    u22Var.C0.setVisibility(8);
                    return;
                }
                return;
            case 1:
                if (!z) {
                    u22Var.E0.setVisibility(8);
                    return;
                }
                return;
            default:
                if (z) {
                    u22Var.B2.setVisibility(4);
                    return;
                } else {
                    u22Var.getClass();
                    return;
                }
        }
    }
}

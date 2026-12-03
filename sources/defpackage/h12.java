package defpackage;
public final class h12 implements Runnable {
    public final byte a;
    public final x22 b;
    public final boolean c;

    public h12(x22 x22Var, boolean z, byte b) {
        this.a = b;
        this.b = x22Var;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        x22 x22Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    x22Var.C0.setVisibility(8);
                    return;
                }
                return;
            case 1:
                if (!z) {
                    x22Var.E0.setVisibility(8);
                    return;
                }
                return;
            default:
                if (z) {
                    x22Var.B2.setVisibility(4);
                    return;
                } else {
                    x22Var.getClass();
                    return;
                }
        }
    }
}

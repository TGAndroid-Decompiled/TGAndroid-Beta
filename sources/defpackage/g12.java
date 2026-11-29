package defpackage;
public final class g12 implements Runnable {
    public final byte a;
    public final o22 b;
    public final boolean c;

    public g12(o22 o22Var, boolean z, byte b) {
        this.a = b;
        this.b = o22Var;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        o22 o22Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    o22Var.Z2.setVisibility(8);
                    return;
                }
                return;
            case 1:
                if (!z) {
                    o22Var.v1.setVisibility(8);
                    return;
                }
                return;
            case 2:
                if (!z) {
                    o22Var.x1.setVisibility(8);
                    return;
                }
                return;
            default:
                if (z) {
                    o22Var.u3.setVisibility(4);
                    return;
                } else {
                    o22Var.getClass();
                    return;
                }
        }
    }
}

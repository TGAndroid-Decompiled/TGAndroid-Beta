package defpackage;
public final class d32 implements Runnable {
    public final byte a;
    public final t42 b;
    public final boolean c;

    public d32(t42 t42Var, boolean z, byte b) {
        this.a = b;
        this.b = t42Var;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        t42 t42Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    t42Var.F0.setVisibility(8);
                    return;
                }
                return;
            case 1:
                if (!z) {
                    t42Var.H0.setVisibility(8);
                    return;
                }
                return;
            default:
                if (z) {
                    t42Var.E2.setVisibility(4);
                    return;
                } else {
                    t42Var.getClass();
                    return;
                }
        }
    }
}

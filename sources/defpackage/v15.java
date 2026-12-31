package defpackage;
public final class v15 implements Runnable {
    public final byte a;
    public final x15 b;
    public final boolean c;

    public v15(x15 x15Var, boolean z, byte b) {
        this.a = b;
        this.b = x15Var;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        x15 x15Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    x15Var.K.setVisibility(8);
                    return;
                }
                return;
            default:
                if (!z) {
                    x15Var.w.setVisibility(8);
                    return;
                }
                return;
        }
    }
}

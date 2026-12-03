package defpackage;
public final class a15 implements Runnable {
    public final byte a;
    public final c15 b;
    public final boolean c;

    public a15(c15 c15Var, boolean z, byte b) {
        this.a = b;
        this.b = c15Var;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        c15 c15Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    c15Var.H.setVisibility(8);
                    return;
                }
                return;
            default:
                if (!z) {
                    c15Var.w.setVisibility(8);
                    return;
                }
                return;
        }
    }
}

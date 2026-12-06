package defpackage;
public final class o15 implements Runnable {
    public final byte a;
    public final q15 b;
    public final boolean c;

    public o15(q15 q15Var, boolean z, byte b) {
        this.a = b;
        this.b = q15Var;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        q15 q15Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    q15Var.H.setVisibility(8);
                    return;
                }
                return;
            default:
                if (!z) {
                    q15Var.w.setVisibility(8);
                    return;
                }
                return;
        }
    }
}

package defpackage;
public final class i15 implements Runnable {
    public final byte a;
    public final k15 b;
    public final boolean c;

    public i15(k15 k15Var, boolean z, byte b) {
        this.a = b;
        this.b = k15Var;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        k15 k15Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    k15Var.H.setVisibility(8);
                    return;
                }
                return;
            default:
                if (!z) {
                    k15Var.w.setVisibility(8);
                    return;
                }
                return;
        }
    }
}

package defpackage;
public final class i35 implements Runnable {
    public final byte a;
    public final k35 b;
    public final boolean c;

    public i35(k35 k35Var, boolean z, byte b) {
        this.a = b;
        this.b = k35Var;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        k35 k35Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    k35Var.H.setVisibility(8);
                    return;
                }
                return;
            default:
                if (!z) {
                    k35Var.w.setVisibility(8);
                    return;
                }
                return;
        }
    }
}

package defpackage;
public final class iz4 implements Runnable {
    public final byte a;
    public final kz4 b;
    public final boolean c;

    public iz4(kz4 kz4Var, boolean z, byte b) {
        this.a = b;
        this.b = kz4Var;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        kz4 kz4Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    kz4Var.H.setVisibility(8);
                    return;
                }
                return;
            default:
                if (!z) {
                    kz4Var.w.setVisibility(8);
                    return;
                }
                return;
        }
    }
}

package defpackage;
public final class jz4 implements Runnable {
    public final byte a;
    public final lz4 b;
    public final boolean c;

    public jz4(lz4 lz4Var, boolean z, byte b) {
        this.a = b;
        this.b = lz4Var;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        lz4 lz4Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    lz4Var.H.setVisibility(8);
                    return;
                }
                return;
            default:
                if (!z) {
                    lz4Var.w.setVisibility(8);
                    return;
                }
                return;
        }
    }
}

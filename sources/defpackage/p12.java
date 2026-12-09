package defpackage;
public final class p12 implements Runnable {
    public final byte a;
    public final f32 b;
    public final boolean c;

    public p12(f32 f32Var, boolean z, byte b) {
        this.a = b;
        this.b = f32Var;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        f32 f32Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    f32Var.C0.setVisibility(8);
                    return;
                }
                return;
            case 1:
                if (!z) {
                    f32Var.E0.setVisibility(8);
                    return;
                }
                return;
            default:
                if (z) {
                    f32Var.B2.setVisibility(4);
                    return;
                } else {
                    f32Var.getClass();
                    return;
                }
        }
    }
}

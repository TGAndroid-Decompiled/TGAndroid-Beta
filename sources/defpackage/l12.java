package defpackage;
public final class l12 implements Runnable {
    public final byte a;
    public final b32 b;
    public final boolean c;

    public l12(b32 b32Var, boolean z, byte b) {
        this.a = b;
        this.b = b32Var;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        b32 b32Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    b32Var.C0.setVisibility(8);
                    return;
                }
                return;
            case 1:
                if (!z) {
                    b32Var.E0.setVisibility(8);
                    return;
                }
                return;
            default:
                if (z) {
                    b32Var.B2.setVisibility(4);
                    return;
                } else {
                    b32Var.getClass();
                    return;
                }
        }
    }
}

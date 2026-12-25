package defpackage;
public final class i32 implements Runnable {
    public final byte a;
    public final y42 b;
    public final boolean c;

    public i32(y42 y42Var, boolean z, byte b) {
        this.a = b;
        this.b = y42Var;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        y42 y42Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    y42Var.F0.setVisibility(8);
                    return;
                }
                return;
            case 1:
                if (!z) {
                    y42Var.H0.setVisibility(8);
                    return;
                }
                return;
            default:
                if (z) {
                    y42Var.E2.setVisibility(4);
                    return;
                } else {
                    y42Var.getClass();
                    return;
                }
        }
    }
}

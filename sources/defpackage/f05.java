package defpackage;
public final class f05 implements Runnable {
    public final byte a;
    public final h05 b;
    public final boolean c;

    public f05(h05 h05Var, boolean z, byte b) {
        this.a = b;
        this.b = h05Var;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        h05 h05Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    h05Var.H.setVisibility(8);
                    return;
                }
                return;
            default:
                if (!z) {
                    h05Var.w.setVisibility(8);
                    return;
                }
                return;
        }
    }
}

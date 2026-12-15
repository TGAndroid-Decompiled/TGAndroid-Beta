package defpackage;
public final class f35 implements Runnable {
    public final byte a;
    public final h35 b;
    public final boolean c;

    public f35(h35 h35Var, boolean z, byte b) {
        this.a = b;
        this.b = h35Var;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        h35 h35Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    h35Var.H.setVisibility(8);
                    return;
                }
                return;
            default:
                if (!z) {
                    h35Var.w.setVisibility(8);
                    return;
                }
                return;
        }
    }
}

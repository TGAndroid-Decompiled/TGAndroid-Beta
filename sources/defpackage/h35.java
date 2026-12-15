package defpackage;
public final class h35 implements Runnable {
    public final byte a;
    public final j35 b;
    public final boolean c;

    public h35(j35 j35Var, boolean z, byte b) {
        this.a = b;
        this.b = j35Var;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        j35 j35Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    j35Var.H.setVisibility(8);
                    return;
                }
                return;
            default:
                if (!z) {
                    j35Var.w.setVisibility(8);
                    return;
                }
                return;
        }
    }
}

package defpackage;
public final class u85 implements Runnable {
    public final byte a;
    public final w85 b;
    public final boolean c;

    public u85(w85 w85Var, boolean z, byte b) {
        this.a = b;
        this.b = w85Var;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        w85 w85Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    w85Var.K.setVisibility(8);
                    return;
                }
                return;
            default:
                if (!z) {
                    w85Var.w.setVisibility(8);
                    return;
                }
                return;
        }
    }
}

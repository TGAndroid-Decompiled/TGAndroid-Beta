package defpackage;
public final class p85 implements Runnable {
    public final byte a;
    public final r85 b;
    public final boolean c;

    public p85(r85 r85Var, boolean z, byte b) {
        this.a = b;
        this.b = r85Var;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        r85 r85Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    r85Var.K.setVisibility(8);
                    return;
                }
                return;
            default:
                if (!z) {
                    r85Var.w.setVisibility(8);
                    return;
                }
                return;
        }
    }
}

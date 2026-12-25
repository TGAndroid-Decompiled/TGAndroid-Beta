package defpackage;
public final class s85 implements Runnable {
    public final byte a;
    public final u85 b;
    public final boolean c;

    public s85(u85 u85Var, boolean z, byte b) {
        this.a = b;
        this.b = u85Var;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        u85 u85Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    u85Var.K.setVisibility(8);
                    return;
                }
                return;
            default:
                if (!z) {
                    u85Var.w.setVisibility(8);
                    return;
                }
                return;
        }
    }
}

package defpackage;
public final class s25 implements Runnable {
    public final byte a;
    public final u25 b;
    public final boolean c;

    public s25(u25 u25Var, boolean z, byte b) {
        this.a = b;
        this.b = u25Var;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        u25 u25Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    u25Var.H.setVisibility(8);
                    return;
                }
                return;
            default:
                if (!z) {
                    u25Var.w.setVisibility(8);
                    return;
                }
                return;
        }
    }
}

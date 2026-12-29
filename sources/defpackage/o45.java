package defpackage;
public final class o45 implements Runnable {
    public final byte a;
    public final q45 b;
    public final boolean c;

    public o45(q45 q45Var, boolean z, byte b) {
        this.a = b;
        this.b = q45Var;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        q45 q45Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    q45Var.K.setVisibility(8);
                    return;
                }
                return;
            default:
                if (!z) {
                    q45Var.w.setVisibility(8);
                    return;
                }
                return;
        }
    }
}

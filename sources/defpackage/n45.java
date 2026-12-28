package defpackage;
public final class n45 implements Runnable {
    public final byte a;
    public final p45 b;
    public final boolean c;

    public n45(p45 p45Var, boolean z, byte b) {
        this.a = b;
        this.b = p45Var;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        p45 p45Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    p45Var.K.setVisibility(8);
                    return;
                }
                return;
            default:
                if (!z) {
                    p45Var.w.setVisibility(8);
                    return;
                }
                return;
        }
    }
}

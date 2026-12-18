package defpackage;
public final class m75 implements Runnable {
    public final byte a;
    public final o75 b;
    public final boolean c;

    public m75(o75 o75Var, boolean z, byte b) {
        this.a = b;
        this.b = o75Var;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        o75 o75Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    o75Var.K.setVisibility(8);
                    return;
                }
                return;
            default:
                if (!z) {
                    o75Var.w.setVisibility(8);
                    return;
                }
                return;
        }
    }
}

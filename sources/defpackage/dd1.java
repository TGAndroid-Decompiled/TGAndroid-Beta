package defpackage;
public final class dd1 implements Runnable {
    public final byte a;
    public final ed1 b;
    public final boolean c;

    public dd1(ed1 ed1Var, boolean z, byte b) {
        this.a = b;
        this.b = ed1Var;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        ed1 ed1Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    ed1Var.V0.setVisibility(8);
                    return;
                }
                return;
            default:
                if (!z) {
                    ed1Var.Z0.setVisibility(8);
                    return;
                }
                return;
        }
    }
}

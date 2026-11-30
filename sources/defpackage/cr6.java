package defpackage;
public final class cr6 implements Runnable {
    public final byte a;
    public final ot6 b;
    public final boolean c;
    public final int d;

    public cr6(ot6 ot6Var, boolean z, int i, byte b) {
        this.a = b;
        this.b = ot6Var;
        this.c = z;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.d;
        boolean z = this.c;
        ot6 ot6Var = this.b;
        switch (b) {
            case 0:
                ot6Var.r0[z ? 1 : 0] = i;
                return;
            default:
                ot6Var.x0[z ? 1 : 0] = false;
                ot6Var.y0[z ? 1 : 0] = true;
                ot6Var.r0[z ? 1 : 0] = i;
                return;
        }
    }
}

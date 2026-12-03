package defpackage;
public final class vt6 implements Runnable {
    public final byte a;
    public final gw6 b;
    public final boolean c;
    public final int d;

    public vt6(gw6 gw6Var, boolean z, int i, byte b) {
        this.a = b;
        this.b = gw6Var;
        this.c = z;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.d;
        boolean z = this.c;
        gw6 gw6Var = this.b;
        switch (b) {
            case 0:
                gw6Var.r0[z ? 1 : 0] = i;
                return;
            default:
                gw6Var.x0[z ? 1 : 0] = false;
                gw6Var.y0[z ? 1 : 0] = true;
                gw6Var.r0[z ? 1 : 0] = i;
                return;
        }
    }
}

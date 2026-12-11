package defpackage;
public final class gv6 implements Runnable {
    public final byte a;
    public final rx6 b;
    public final boolean c;
    public final int d;

    public gv6(rx6 rx6Var, boolean z, int i, byte b) {
        this.a = b;
        this.b = rx6Var;
        this.c = z;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.d;
        boolean z = this.c;
        rx6 rx6Var = this.b;
        switch (b) {
            case 0:
                rx6Var.r0[z ? 1 : 0] = i;
                return;
            default:
                rx6Var.x0[z ? 1 : 0] = false;
                rx6Var.y0[z ? 1 : 0] = true;
                rx6Var.r0[z ? 1 : 0] = i;
                return;
        }
    }
}

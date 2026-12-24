package defpackage;
public final class hx6 implements Runnable {
    public final byte a;
    public final uz6 b;
    public final boolean c;
    public final int d;

    public hx6(uz6 uz6Var, boolean z, int i, byte b) {
        this.a = b;
        this.b = uz6Var;
        this.c = z;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.d;
        boolean z = this.c;
        uz6 uz6Var = this.b;
        switch (b) {
            case 0:
                uz6Var.r0[z ? 1 : 0] = i;
                return;
            default:
                uz6Var.x0[z ? 1 : 0] = false;
                uz6Var.y0[z ? 1 : 0] = true;
                uz6Var.r0[z ? 1 : 0] = i;
                return;
        }
    }
}

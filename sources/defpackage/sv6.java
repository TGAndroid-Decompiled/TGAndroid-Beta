package defpackage;
public final class sv6 implements Runnable {
    public final byte a;
    public final dy6 b;
    public final boolean c;
    public final int d;

    public sv6(dy6 dy6Var, boolean z, int i, byte b) {
        this.a = b;
        this.b = dy6Var;
        this.c = z;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.d;
        boolean z = this.c;
        dy6 dy6Var = this.b;
        switch (b) {
            case 0:
                dy6Var.r0[z ? 1 : 0] = i;
                return;
            default:
                dy6Var.x0[z ? 1 : 0] = false;
                dy6Var.y0[z ? 1 : 0] = true;
                dy6Var.r0[z ? 1 : 0] = i;
                return;
        }
    }
}

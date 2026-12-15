package defpackage;
public final class fw6 implements Runnable {
    public final byte a;
    public final qy6 b;
    public final boolean c;
    public final int d;

    public fw6(qy6 qy6Var, boolean z, int i, byte b) {
        this.a = b;
        this.b = qy6Var;
        this.c = z;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.d;
        boolean z = this.c;
        qy6 qy6Var = this.b;
        switch (b) {
            case 0:
                qy6Var.r0[z ? 1 : 0] = i;
                return;
            default:
                qy6Var.x0[z ? 1 : 0] = false;
                qy6Var.y0[z ? 1 : 0] = true;
                qy6Var.r0[z ? 1 : 0] = i;
                return;
        }
    }
}

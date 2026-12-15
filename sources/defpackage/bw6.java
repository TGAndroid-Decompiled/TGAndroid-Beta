package defpackage;
public final class bw6 implements Runnable {
    public final byte a;
    public final my6 b;
    public final boolean c;
    public final int d;

    public bw6(my6 my6Var, boolean z, int i, byte b) {
        this.a = b;
        this.b = my6Var;
        this.c = z;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.d;
        boolean z = this.c;
        my6 my6Var = this.b;
        switch (b) {
            case 0:
                my6Var.r0[z ? 1 : 0] = i;
                return;
            default:
                my6Var.x0[z ? 1 : 0] = false;
                my6Var.y0[z ? 1 : 0] = true;
                my6Var.r0[z ? 1 : 0] = i;
                return;
        }
    }
}

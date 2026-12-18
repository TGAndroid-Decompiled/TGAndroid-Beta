package defpackage;
public final class b92 implements Runnable {
    public final byte a;
    public final y92 b;
    public final int c;

    public b92(y92 y92Var, int i, byte b) {
        this.a = b;
        this.b = y92Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        y92 y92Var = this.b;
        switch (b) {
            case 0:
                y92Var.v0(i, null);
                return;
            case 1:
                y92Var.r0(i);
                return;
            default:
                y92Var.v0(i, null);
                return;
        }
    }
}

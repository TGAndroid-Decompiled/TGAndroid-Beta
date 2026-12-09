package defpackage;
public final class b82 implements Runnable {
    public final byte a;
    public final x82 b;
    public final int c;

    public b82(x82 x82Var, int i, byte b) {
        this.a = b;
        this.b = x82Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        x82 x82Var = this.b;
        switch (b) {
            case 0:
                x82Var.v0(i, null);
                return;
            case 1:
                x82Var.r0(i);
                return;
            default:
                x82Var.v0(i, null);
                return;
        }
    }
}

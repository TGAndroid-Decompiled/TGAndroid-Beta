package defpackage;
public final class cc8 implements Runnable {
    public final byte a;
    public final nc8 b;

    public cc8(nc8 nc8Var, byte b) {
        this.a = b;
        this.b = nc8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nc8 nc8Var = this.b;
        switch (b) {
            case 0:
                if (nc8Var.H) {
                    nc8Var.b.invalidate();
                    return;
                }
                return;
            case 1:
                nc8Var.h();
                return;
            default:
                int i = nc8.r0;
                nc8Var.h();
                return;
        }
    }
}

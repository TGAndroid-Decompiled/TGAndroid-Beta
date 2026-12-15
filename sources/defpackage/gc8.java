package defpackage;
public final class gc8 implements Runnable {
    public final byte a;
    public final rc8 b;

    public gc8(rc8 rc8Var, byte b) {
        this.a = b;
        this.b = rc8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rc8 rc8Var = this.b;
        switch (b) {
            case 0:
                if (rc8Var.H) {
                    rc8Var.b.invalidate();
                    return;
                }
                return;
            case 1:
                rc8Var.h();
                return;
            default:
                int i = rc8.r0;
                rc8Var.h();
                return;
        }
    }
}

package defpackage;
public final class ic8 implements Runnable {
    public final byte a;
    public final tc8 b;

    public ic8(tc8 tc8Var, byte b) {
        this.a = b;
        this.b = tc8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tc8 tc8Var = this.b;
        switch (b) {
            case 0:
                if (tc8Var.H) {
                    tc8Var.b.invalidate();
                    return;
                }
                return;
            case 1:
                tc8Var.h();
                return;
            default:
                int i = tc8.r0;
                tc8Var.h();
                return;
        }
    }
}

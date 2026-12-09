package defpackage;
public final class jb8 implements Runnable {
    public final byte a;
    public final ub8 b;

    public jb8(ub8 ub8Var, byte b) {
        this.a = b;
        this.b = ub8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ub8 ub8Var = this.b;
        switch (b) {
            case 0:
                if (ub8Var.H) {
                    ub8Var.b.invalidate();
                    return;
                }
                return;
            case 1:
                ub8Var.h();
                return;
            default:
                int i = ub8.r0;
                ub8Var.h();
                return;
        }
    }
}

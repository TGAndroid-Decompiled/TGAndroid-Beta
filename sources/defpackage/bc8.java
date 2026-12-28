package defpackage;
public final class bc8 implements Runnable {
    public final byte a;
    public final mc8 b;

    public bc8(mc8 mc8Var, byte b) {
        this.a = b;
        this.b = mc8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mc8 mc8Var = this.b;
        switch (b) {
            case 0:
                if (mc8Var.K) {
                    mc8Var.b.invalidate();
                    return;
                }
                return;
            case 1:
                mc8Var.h();
                return;
            default:
                int i = mc8.u0;
                mc8Var.h();
                return;
        }
    }
}

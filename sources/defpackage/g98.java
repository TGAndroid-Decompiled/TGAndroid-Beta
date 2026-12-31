package defpackage;
public final class g98 implements Runnable {
    public final byte a;
    public final o98 b;

    public g98(o98 o98Var, byte b) {
        this.a = b;
        this.b = o98Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        o98 o98Var = this.b;
        switch (b) {
            case 0:
                if (o98Var.K) {
                    o98Var.b.invalidate();
                    return;
                }
                return;
            case 1:
                o98Var.h();
                return;
            default:
                int i = o98.u0;
                o98Var.h();
                return;
        }
    }
}

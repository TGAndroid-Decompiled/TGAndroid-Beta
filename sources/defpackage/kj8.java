package defpackage;
public final class kj8 implements Runnable {
    public final byte a;
    public final vj8 b;

    public kj8(vj8 vj8Var, byte b) {
        this.a = b;
        this.b = vj8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vj8 vj8Var = this.b;
        switch (b) {
            case 0:
                if (vj8Var.K) {
                    vj8Var.b.invalidate();
                    return;
                }
                return;
            case 1:
                vj8Var.h();
                return;
            default:
                int i = vj8.u0;
                vj8Var.h();
                return;
        }
    }
}

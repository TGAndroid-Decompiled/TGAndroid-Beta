package defpackage;
public final class oi4 implements Runnable {
    public final byte a;
    public final mj4 b;

    public oi4(mj4 mj4Var, byte b) {
        this.a = b;
        this.b = mj4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mj4 mj4Var = this.b;
        switch (b) {
            case 0:
                mj4Var.q0();
                return;
            default:
                mj4Var.p0();
                return;
        }
    }
}

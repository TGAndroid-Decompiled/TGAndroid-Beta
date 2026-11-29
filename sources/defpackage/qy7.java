package defpackage;
public final class qy7 implements Runnable {
    public final byte a;
    public final mz7 b;
    public final hs9 c;

    public qy7(mz7 mz7Var, hs9 hs9Var, byte b) {
        this.a = b;
        this.b = mz7Var;
        this.c = hs9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hs9 hs9Var = this.c;
        mz7 mz7Var = this.b;
        switch (b) {
            case 0:
                mz7Var.C0(hs9Var, true);
                return;
            default:
                mz7Var.B0(hs9Var);
                return;
        }
    }
}

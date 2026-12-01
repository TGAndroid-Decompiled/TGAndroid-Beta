package defpackage;
public final class q08 implements Runnable {
    public final byte a;
    public final l18 b;
    public final iu9 c;

    public q08(l18 l18Var, iu9 iu9Var, byte b) {
        this.a = b;
        this.b = l18Var;
        this.c = iu9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        iu9 iu9Var = this.c;
        l18 l18Var = this.b;
        switch (b) {
            case 0:
                l18Var.C0(iu9Var, true);
                return;
            default:
                l18Var.B0(iu9Var);
                return;
        }
    }
}

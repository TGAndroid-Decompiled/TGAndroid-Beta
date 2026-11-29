package defpackage;
public final class fl3 implements Runnable {
    public final byte a;
    public final ml3 b;

    public fl3(ml3 ml3Var, byte b) {
        this.a = b;
        this.b = ml3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ml3 ml3Var = this.b;
        switch (b) {
            case 0:
                for (al3 al3Var : ml3Var.S.f0) {
                    ((v66) al3Var.a.getLayoutManager()).u = false;
                }
                return;
            default:
                ml3Var.K();
                return;
        }
    }
}

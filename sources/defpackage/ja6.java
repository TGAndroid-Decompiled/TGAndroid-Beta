package defpackage;
public final class ja6 implements Runnable {
    public final byte a;
    public final ka6 b;
    public final oa6 c;

    public ja6(ka6 ka6Var, oa6 oa6Var, byte b) {
        this.a = b;
        this.b = ka6Var;
        this.c = oa6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        oa6 oa6Var = this.c;
        ka6 ka6Var = this.b;
        switch (b) {
            case 0:
                ka6Var.l(oa6Var, false);
                return;
            default:
                ka6Var.l(oa6Var, false);
                return;
        }
    }
}

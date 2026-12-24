package defpackage;
public final class uc6 implements Runnable {
    public final byte a;
    public final bd6 b;

    public uc6(bd6 bd6Var, byte b) {
        this.a = b;
        this.b = bd6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bd6 bd6Var = this.b;
        switch (b) {
            case 0:
                s11.u(bd6Var.getParentActivity(), wi6.M0(2131745746, null));
                return;
            case 1:
                bd6Var.r.d.requestFocus();
                bm.I3(bd6Var.r.d);
                return;
            default:
                bd6Var.r.d.clearFocus();
                bm.x1(bd6Var.r.d);
                return;
        }
    }
}

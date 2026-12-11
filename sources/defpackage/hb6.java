package defpackage;
public final class hb6 implements Runnable {
    public final byte a;
    public final ob6 b;

    public hb6(ob6 ob6Var, byte b) {
        this.a = b;
        this.b = ob6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ob6 ob6Var = this.b;
        switch (b) {
            case 0:
                v11.u(ob6Var.getParentActivity(), jh6.M0(2131745812, null));
                return;
            case 1:
                ob6Var.r.d.requestFocus();
                am.H3(ob6Var.r.d);
                return;
            default:
                ob6Var.r.d.clearFocus();
                am.w1(ob6Var.r.d);
                return;
        }
    }
}

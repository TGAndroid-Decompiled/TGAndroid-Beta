package defpackage;
public final class pi6 implements Runnable {
    public final byte a;
    public final wi6 b;

    public pi6(wi6 wi6Var, byte b) {
        this.a = b;
        this.b = wi6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wi6 wi6Var = this.b;
        switch (b) {
            case 0:
                g31.u(wi6Var.getParentActivity(), qo6.M0(2131745718, null));
                return;
            case 1:
                wi6Var.r.d.requestFocus();
                an.J3(wi6Var.r.d);
                return;
            default:
                wi6Var.r.d.clearFocus();
                an.x1(wi6Var.r.d);
                return;
        }
    }
}

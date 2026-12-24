package defpackage;
public final class mh1 implements Runnable {
    public final byte a;
    public final nh1 b;

    public mh1(nh1 nh1Var, byte b) {
        this.a = b;
        this.b = nh1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nh1 nh1Var = this.b;
        switch (b) {
            case 0:
                e71 e71Var = nh1Var.a;
                if (e71Var != null) {
                    e71Var.d.requestFocus();
                    cn.I3(nh1Var.a.d);
                    return;
                }
                return;
            default:
                nh1Var.g0();
                return;
        }
    }
}

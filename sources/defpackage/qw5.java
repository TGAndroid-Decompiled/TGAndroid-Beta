package defpackage;
public final class qw5 implements Runnable {
    public final byte a;
    public final tw5 b;

    public qw5(tw5 tw5Var, byte b) {
        this.a = b;
        this.b = tw5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tw5 tw5Var = this.b;
        switch (b) {
            case 0:
                o21 o21Var = tw5Var.A;
                if (o21Var != null) {
                    tw5Var.a.g(o21Var);
                    tw5Var.A = null;
                    return;
                }
                return;
            default:
                tw5Var.a(null, true, null);
                return;
        }
    }
}

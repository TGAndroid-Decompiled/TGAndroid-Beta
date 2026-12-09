package defpackage;
public final class vt3 implements Runnable {
    public final byte a;
    public final xt3 b;
    public final yt3 c;

    public vt3(xt3 xt3Var, yt3 yt3Var, byte b) {
        this.a = b;
        this.b = xt3Var;
        this.c = yt3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yt3 yt3Var = this.c;
        xt3 xt3Var = this.b;
        switch (b) {
            case 0:
                yt3Var.I(xt3Var.a, xt3Var.b);
                return;
            default:
                yt3Var.y(xt3Var.a, xt3Var.b);
                return;
        }
    }
}

package defpackage;
public final class h65 implements Runnable {
    public final byte a;
    public final q65 b;

    public h65(q65 q65Var, byte b) {
        this.a = b;
        this.b = q65Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        q65 q65Var = this.b;
        switch (b) {
            case 0:
                q65Var.n.setVisibility(8);
                return;
            case 1:
                if (!q65Var.B) {
                    q65Var.o.setVisibility(8);
                    return;
                }
                return;
            case 2:
                q65Var.b.presentFragment(new eib());
                return;
            case 3:
                q65Var.b.presentFragment(new x0c());
                return;
            case 4:
                if (!q65Var.A) {
                    q65Var.i.setVisibility(8);
                }
                q65Var.f.a.H0();
                return;
            default:
                q65Var.f();
                return;
        }
    }
}

package defpackage;
public final class i05 implements Runnable {
    public final byte a;
    public final q05 b;

    public i05(q05 q05Var, byte b) {
        this.a = b;
        this.b = q05Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        q05 q05Var = this.b;
        switch (b) {
            case 0:
                if (!q05Var.B) {
                    q05Var.o.setVisibility(8);
                    return;
                }
                return;
            case 1:
                q05Var.b.presentFragment(new y7b());
                return;
            case 2:
                q05Var.b.presentFragment(new gqb());
                return;
            case 3:
                if (!q05Var.A) {
                    q05Var.i.setVisibility(8);
                }
                q05Var.f.a.u0();
                return;
            case 4:
                q05Var.n.setVisibility(8);
                return;
            default:
                q05Var.f();
                return;
        }
    }
}

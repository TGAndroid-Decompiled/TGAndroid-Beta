package defpackage;
public final class h05 implements Runnable {
    public final byte a;
    public final q05 b;

    public h05(q05 q05Var, byte b) {
        this.a = b;
        this.b = q05Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        q05 q05Var = this.b;
        switch (b) {
            case 0:
                q05Var.n.setVisibility(8);
                return;
            case 1:
                if (!q05Var.B) {
                    q05Var.o.setVisibility(8);
                    return;
                }
                return;
            case 2:
                q05Var.b.presentFragment(new t7b());
                return;
            case 3:
                q05Var.b.presentFragment(new cqb());
                return;
            case 4:
                if (!q05Var.A) {
                    q05Var.i.setVisibility(8);
                }
                q05Var.f.a.A0();
                return;
            default:
                q05Var.f();
                return;
        }
    }
}

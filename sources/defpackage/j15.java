package defpackage;
public final class j15 implements Runnable {
    public final byte a;
    public final s15 b;

    public j15(s15 s15Var, byte b) {
        this.a = b;
        this.b = s15Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        s15 s15Var = this.b;
        switch (b) {
            case 0:
                s15Var.n.setVisibility(8);
                return;
            case 1:
                if (!s15Var.B) {
                    s15Var.o.setVisibility(8);
                    return;
                }
                return;
            case 2:
                s15Var.b.presentFragment(new fbb());
                return;
            case 3:
                s15Var.b.presentFragment(new hub());
                return;
            case 4:
                if (!s15Var.A) {
                    s15Var.i.setVisibility(8);
                }
                s15Var.f.a.C0();
                return;
            default:
                s15Var.f();
                return;
        }
    }
}

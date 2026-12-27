package defpackage;
public final class e65 implements Runnable {
    public final byte a;
    public final n65 b;

    public e65(n65 n65Var, byte b) {
        this.a = b;
        this.b = n65Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        n65 n65Var = this.b;
        switch (b) {
            case 0:
                n65Var.n.setVisibility(8);
                return;
            case 1:
                if (!n65Var.B) {
                    n65Var.o.setVisibility(8);
                    return;
                }
                return;
            case 2:
                n65Var.b.presentFragment(new wib());
                return;
            case 3:
                n65Var.b.presentFragment(new ild());
                return;
            case 4:
                if (!n65Var.A) {
                    n65Var.i.setVisibility(8);
                }
                n65Var.f.a.F0();
                return;
            default:
                n65Var.f();
                return;
        }
    }
}

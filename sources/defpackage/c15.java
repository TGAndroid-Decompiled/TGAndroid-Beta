package defpackage;
public final class c15 implements Runnable {
    public final byte a;
    public final l15 b;

    public c15(l15 l15Var, byte b) {
        this.a = b;
        this.b = l15Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        l15 l15Var = this.b;
        switch (b) {
            case 0:
                l15Var.n.setVisibility(8);
                return;
            case 1:
                if (!l15Var.B) {
                    l15Var.o.setVisibility(8);
                    return;
                }
                return;
            case 2:
                l15Var.b.presentFragment(new m9b());
                return;
            case 3:
                l15Var.b.presentFragment(new bsb());
                return;
            case 4:
                if (!l15Var.A) {
                    l15Var.i.setVisibility(8);
                }
                l15Var.f.a.z0();
                return;
            default:
                l15Var.f();
                return;
        }
    }
}

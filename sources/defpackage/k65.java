package defpackage;
public final class k65 implements Runnable {
    public final byte a;
    public final t65 b;

    public k65(t65 t65Var, byte b) {
        this.a = b;
        this.b = t65Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        t65 t65Var = this.b;
        switch (b) {
            case 0:
                t65Var.n.setVisibility(8);
                return;
            case 1:
                if (!t65Var.B) {
                    t65Var.o.setVisibility(8);
                    return;
                }
                return;
            case 2:
                t65Var.b.presentFragment(new djb());
                return;
            case 3:
                t65Var.b.presentFragment(new d2c());
                return;
            case 4:
                if (!t65Var.A) {
                    t65Var.i.setVisibility(8);
                }
                t65Var.f.a.J0();
                return;
            default:
                t65Var.f();
                return;
        }
    }
}

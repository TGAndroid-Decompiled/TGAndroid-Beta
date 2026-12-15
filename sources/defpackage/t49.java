package defpackage;
public final class t49 implements Runnable {
    public final byte a;
    public final x49 b;

    public t49(x49 x49Var, byte b) {
        this.a = b;
        this.b = x49Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        x49 x49Var = this.b;
        switch (b) {
            case 0:
                if (!x49Var.T && !x49Var.S) {
                    x49Var.a(1.0f);
                    return;
                }
                return;
            default:
                if (!x49Var.T && !x49Var.S) {
                    em0.d(x49Var.F, x49Var.h);
                    x49Var.G.d();
                    u1d u1dVar = x49Var.r;
                    t49 t49Var = new t49(x49Var, (byte) 0);
                    o1d o1dVar = u1dVar.E;
                    if (o1dVar != null) {
                        if (o1dVar.b != null) {
                            t49Var.run();
                            return;
                        } else {
                            o1dVar.d = t49Var;
                            return;
                        }
                    }
                    t49Var.run();
                    return;
                }
                return;
        }
    }
}

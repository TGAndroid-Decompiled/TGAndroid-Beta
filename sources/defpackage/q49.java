package defpackage;
public final class q49 implements Runnable {
    public final byte a;
    public final u49 b;

    public q49(u49 u49Var, byte b) {
        this.a = b;
        this.b = u49Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        u49 u49Var = this.b;
        switch (b) {
            case 0:
                if (!u49Var.T && !u49Var.S) {
                    u49Var.a(1.0f);
                    return;
                }
                return;
            default:
                if (!u49Var.T && !u49Var.S) {
                    em0.d(u49Var.F, u49Var.h);
                    u49Var.G.d();
                    l1d l1dVar = u49Var.r;
                    q49 q49Var = new q49(u49Var, (byte) 0);
                    f1d f1dVar = l1dVar.E;
                    if (f1dVar != null) {
                        if (f1dVar.b != null) {
                            q49Var.run();
                            return;
                        } else {
                            f1dVar.d = q49Var;
                            return;
                        }
                    }
                    q49Var.run();
                    return;
                }
                return;
        }
    }
}

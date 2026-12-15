package defpackage;
public final class u49 implements Runnable {
    public final byte a;
    public final y49 b;

    public u49(y49 y49Var, byte b) {
        this.a = b;
        this.b = y49Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        y49 y49Var = this.b;
        switch (b) {
            case 0:
                if (!y49Var.T && !y49Var.S) {
                    y49Var.a(1.0f);
                    return;
                }
                return;
            default:
                if (!y49Var.T && !y49Var.S) {
                    em0.d(y49Var.F, y49Var.h);
                    y49Var.G.d();
                    w1d w1dVar = y49Var.r;
                    u49 u49Var = new u49(y49Var, (byte) 0);
                    q1d q1dVar = w1dVar.E;
                    if (q1dVar != null) {
                        if (q1dVar.b != null) {
                            u49Var.run();
                            return;
                        } else {
                            q1dVar.d = u49Var;
                            return;
                        }
                    }
                    u49Var.run();
                    return;
                }
                return;
        }
    }
}

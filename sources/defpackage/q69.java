package defpackage;
public final class q69 implements Runnable {
    public final byte a;
    public final u69 b;

    public q69(u69 u69Var, byte b) {
        this.a = b;
        this.b = u69Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        u69 u69Var = this.b;
        switch (b) {
            case 0:
                if (!u69Var.T && !u69Var.S) {
                    u69Var.a(1.0f);
                    return;
                }
                return;
            default:
                if (!u69Var.T && !u69Var.S) {
                    dm0.d(u69Var.F, u69Var.h);
                    u69Var.G.d();
                    f5d f5dVar = u69Var.r;
                    q69 q69Var = new q69(u69Var, (byte) 0);
                    y4d y4dVar = f5dVar.E;
                    if (y4dVar != null) {
                        if (y4dVar.b != null) {
                            q69Var.run();
                            return;
                        } else {
                            y4dVar.d = q69Var;
                            return;
                        }
                    }
                    q69Var.run();
                    return;
                }
                return;
        }
    }
}

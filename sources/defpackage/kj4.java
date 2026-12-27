package defpackage;
public final class kj4 implements Runnable {
    public final byte a;
    public final rj4 b;
    public final qj4 c;

    public kj4(rj4 rj4Var, qj4 qj4Var, byte b) {
        this.a = b;
        this.b = rj4Var;
        this.c = qj4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qj4 qj4Var = this.c;
        rj4 rj4Var = this.b;
        switch (b) {
            case 0:
                rj4Var.k(qj4Var, null);
                qj4Var.f.freeResources();
                return;
            default:
                qj4Var.l = null;
                rj4Var.I0.remove(qj4Var);
                qj4Var.k = true;
                return;
        }
    }
}

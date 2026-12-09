package defpackage;
public final class ke4 implements Runnable {
    public final byte a;
    public final re4 b;
    public final qe4 c;

    public ke4(re4 re4Var, qe4 qe4Var, byte b) {
        this.a = b;
        this.b = re4Var;
        this.c = qe4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qe4 qe4Var = this.c;
        re4 re4Var = this.b;
        switch (b) {
            case 0:
                re4Var.k(qe4Var, null);
                qe4Var.f.freeResources();
                return;
            default:
                qe4Var.l = null;
                re4Var.H0.remove(qe4Var);
                qe4Var.k = true;
                return;
        }
    }
}

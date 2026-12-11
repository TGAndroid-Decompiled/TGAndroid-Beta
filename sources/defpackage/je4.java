package defpackage;
public final class je4 implements Runnable {
    public final byte a;
    public final qe4 b;
    public final pe4 c;

    public je4(qe4 qe4Var, pe4 pe4Var, byte b) {
        this.a = b;
        this.b = qe4Var;
        this.c = pe4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pe4 pe4Var = this.c;
        qe4 qe4Var = this.b;
        switch (b) {
            case 0:
                qe4Var.k(pe4Var, null);
                pe4Var.f.freeResources();
                return;
            default:
                pe4Var.l = null;
                qe4Var.H0.remove(pe4Var);
                pe4Var.k = true;
                return;
        }
    }
}

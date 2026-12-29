package defpackage;
public final class v03 implements Runnable {
    public final byte a;
    public final qe1 b;
    public final w89 c;

    public v03(qe1 qe1Var, w89 w89Var, byte b) {
        this.a = b;
        this.b = qe1Var;
        this.c = w89Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        w89 w89Var = this.c;
        qe1 qe1Var = this.b;
        switch (b) {
            case 0:
                qe1Var.a(w89Var);
                return;
            default:
                qe1Var.a(w89Var);
                return;
        }
    }
}

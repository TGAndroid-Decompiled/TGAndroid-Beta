package defpackage;
public final class rf4 implements Runnable {
    public final byte a;
    public final qg4 b;

    public rf4(qg4 qg4Var, byte b) {
        this.a = b;
        this.b = qg4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qg4 qg4Var = this.b;
        switch (b) {
            case 0:
                qg4Var.o0();
                return;
            default:
                qg4Var.n0();
                return;
        }
    }
}

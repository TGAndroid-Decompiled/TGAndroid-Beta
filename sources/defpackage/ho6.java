package defpackage;
public final class ho6 implements Runnable {
    public final byte a;
    public final h56 b;
    public final qo6 c;

    public ho6(h56 h56Var, qo6 qo6Var, byte b) {
        this.a = b;
        this.b = h56Var;
        this.c = qo6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qo6 qo6Var = this.c;
        h56 h56Var = this.b;
        switch (b) {
            case 0:
                h56Var.run();
                qo6Var.a();
                return;
            default:
                h56Var.run();
                qo6Var.a();
                return;
        }
    }
}

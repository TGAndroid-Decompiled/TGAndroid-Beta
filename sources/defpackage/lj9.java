package defpackage;
public final class lj9 implements Runnable {
    public final byte a;
    public final rj9 b;

    public lj9(rj9 rj9Var, byte b) {
        this.a = b;
        this.b = rj9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rj9 rj9Var = this.b;
        switch (b) {
            case 0:
                qj9 qj9Var = rj9Var.a;
                if (qj9Var != null) {
                    qj9Var.u();
                    return;
                }
                return;
            case 1:
                rj9Var.c.a(rj9Var.r);
                pj9 pj9Var = rj9Var.d;
                pj9Var.getClass();
                pj9Var.postRunnable(new oj9(pj9Var, (byte) 1));
                rj9Var.d = null;
                return;
            default:
                rj9Var.c.q(rj9Var.y);
                return;
        }
    }
}

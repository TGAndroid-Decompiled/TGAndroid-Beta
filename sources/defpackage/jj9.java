package defpackage;
public final class jj9 implements Runnable {
    public final byte a;
    public final pj9 b;

    public jj9(pj9 pj9Var, byte b) {
        this.a = b;
        this.b = pj9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pj9 pj9Var = this.b;
        switch (b) {
            case 0:
                oj9 oj9Var = pj9Var.a;
                if (oj9Var != null) {
                    oj9Var.u();
                    return;
                }
                return;
            case 1:
                pj9Var.c.a(pj9Var.r);
                nj9 nj9Var = pj9Var.d;
                nj9Var.getClass();
                nj9Var.postRunnable(new mj9(nj9Var, (byte) 1));
                pj9Var.d = null;
                return;
            default:
                pj9Var.c.q(pj9Var.y);
                return;
        }
    }
}

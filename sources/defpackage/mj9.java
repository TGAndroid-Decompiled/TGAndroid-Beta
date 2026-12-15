package defpackage;
public final class mj9 implements Runnable {
    public final byte a;
    public final nj9 b;

    public mj9(nj9 nj9Var, byte b) {
        this.a = b;
        this.b = nj9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nj9 nj9Var = this.b;
        switch (b) {
            case 0:
                pj9 pj9Var = nj9Var.b.d;
                if (pj9Var != null) {
                    pj9Var.postRunnable(pj9Var.x);
                    return;
                }
                return;
            case 1:
                pj9 pj9Var2 = nj9Var.b.d;
                if (pj9Var2 != null) {
                    pj9Var2.postRunnable(pj9Var2.x);
                    return;
                }
                return;
            default:
                rj9 rj9Var = nj9Var.b;
                pj9 pj9Var3 = rj9Var.d;
                pj9Var3.getClass();
                pj9Var3.postRunnable(new oj9(pj9Var3, (byte) 1));
                rj9Var.d = null;
                return;
        }
    }
}

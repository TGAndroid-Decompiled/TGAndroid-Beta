package defpackage;
public final class fj9 implements Runnable {
    public final byte a;
    public final lj9 b;

    public fj9(lj9 lj9Var, byte b) {
        this.a = b;
        this.b = lj9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lj9 lj9Var = this.b;
        switch (b) {
            case 0:
                kj9 kj9Var = lj9Var.a;
                if (kj9Var != null) {
                    kj9Var.u();
                    return;
                }
                return;
            case 1:
                lj9Var.c.a(lj9Var.r);
                jj9 jj9Var = lj9Var.d;
                jj9Var.getClass();
                jj9Var.postRunnable(new ij9(jj9Var, (byte) 1));
                lj9Var.d = null;
                return;
            default:
                lj9Var.c.q(lj9Var.y);
                return;
        }
    }
}

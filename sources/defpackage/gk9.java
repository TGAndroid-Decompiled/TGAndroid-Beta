package defpackage;
public final class gk9 implements Runnable {
    public final byte a;
    public final mk9 b;

    public gk9(mk9 mk9Var, byte b) {
        this.a = b;
        this.b = mk9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mk9 mk9Var = this.b;
        switch (b) {
            case 0:
                lk9 lk9Var = mk9Var.a;
                if (lk9Var != null) {
                    lk9Var.D();
                    return;
                }
                return;
            case 1:
                mk9Var.c.a(mk9Var.r);
                kk9 kk9Var = mk9Var.d;
                kk9Var.getClass();
                kk9Var.postRunnable(new jk9(kk9Var, (byte) 1));
                mk9Var.d = null;
                return;
            default:
                mk9Var.c.q(mk9Var.y);
                return;
        }
    }
}

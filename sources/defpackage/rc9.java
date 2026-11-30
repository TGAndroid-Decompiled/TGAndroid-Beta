package defpackage;
public final class rc9 implements Runnable {
    public final byte a;
    public final xc9 b;

    public rc9(xc9 xc9Var, byte b) {
        this.a = b;
        this.b = xc9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xc9 xc9Var = this.b;
        switch (b) {
            case 0:
                wc9 wc9Var = xc9Var.a;
                if (wc9Var != null) {
                    wc9Var.u();
                    return;
                }
                return;
            case 1:
                xc9Var.c.a(xc9Var.r);
                vc9 vc9Var = xc9Var.d;
                vc9Var.getClass();
                vc9Var.postRunnable(new uc9(vc9Var, (byte) 1));
                xc9Var.d = null;
                return;
            default:
                xc9Var.c.q(xc9Var.y);
                return;
        }
    }
}

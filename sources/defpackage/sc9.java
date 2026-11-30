package defpackage;
public final class sc9 implements Runnable {
    public final byte a;
    public final tc9 b;

    public sc9(tc9 tc9Var, byte b) {
        this.a = b;
        this.b = tc9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tc9 tc9Var = this.b;
        switch (b) {
            case 0:
                vc9 vc9Var = tc9Var.b.d;
                if (vc9Var != null) {
                    vc9Var.postRunnable(vc9Var.x);
                    return;
                }
                return;
            case 1:
                vc9 vc9Var2 = tc9Var.b.d;
                if (vc9Var2 != null) {
                    vc9Var2.postRunnable(vc9Var2.x);
                    return;
                }
                return;
            default:
                xc9 xc9Var = tc9Var.b;
                vc9 vc9Var3 = xc9Var.d;
                vc9Var3.getClass();
                vc9Var3.postRunnable(new uc9(vc9Var3, (byte) 1));
                xc9Var.d = null;
                return;
        }
    }
}

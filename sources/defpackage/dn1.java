package defpackage;
public final class dn1 implements Runnable {
    public final byte a;
    public final ex9 b;

    public dn1(ex9 ex9Var, byte b) {
        this.a = b;
        this.b = ex9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ex9 ex9Var = this.b;
        switch (b) {
            case 0:
                if (!ex9Var.N) {
                    ex9Var.N = true;
                    ex9Var.a(new dn1(ex9Var, (byte) 2), false);
                    ex9Var.s.invalidate();
                    return;
                }
                return;
            case 1:
                ex9Var.dismiss();
                return;
            case 2:
                ex9Var.getClass();
                hm.c3(new dn1(ex9Var, (byte) 4));
                return;
            case 3:
                hm.c3(new dn1(ex9Var, (byte) 5));
                return;
            case 4:
                ex9Var.c();
                return;
            default:
                ex9Var.b();
                return;
        }
    }
}

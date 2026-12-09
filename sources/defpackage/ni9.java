package defpackage;
public final class ni9 implements Runnable {
    public final byte a;
    public final oi9 b;

    public ni9(oi9 oi9Var, byte b) {
        this.a = b;
        this.b = oi9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        oi9 oi9Var = this.b;
        switch (b) {
            case 0:
                qi9 qi9Var = oi9Var.b.d;
                if (qi9Var != null) {
                    qi9Var.postRunnable(qi9Var.x);
                    return;
                }
                return;
            case 1:
                qi9 qi9Var2 = oi9Var.b.d;
                if (qi9Var2 != null) {
                    qi9Var2.postRunnable(qi9Var2.x);
                    return;
                }
                return;
            default:
                si9 si9Var = oi9Var.b;
                qi9 qi9Var3 = si9Var.d;
                qi9Var3.getClass();
                qi9Var3.postRunnable(new pi9(qi9Var3, (byte) 1));
                si9Var.d = null;
                return;
        }
    }
}

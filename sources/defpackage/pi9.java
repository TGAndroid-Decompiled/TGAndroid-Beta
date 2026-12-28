package defpackage;
public final class pi9 implements Runnable {
    public final byte a;
    public final qi9 b;

    public pi9(qi9 qi9Var, byte b) {
        this.a = b;
        this.b = qi9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qi9 qi9Var = this.b;
        switch (b) {
            case 0:
                si9 si9Var = qi9Var.b.d;
                if (si9Var != null) {
                    si9Var.postRunnable(si9Var.x);
                    return;
                }
                return;
            case 1:
                si9 si9Var2 = qi9Var.b.d;
                if (si9Var2 != null) {
                    si9Var2.postRunnable(si9Var2.x);
                    return;
                }
                return;
            default:
                ui9 ui9Var = qi9Var.b;
                si9 si9Var3 = ui9Var.d;
                si9Var3.getClass();
                si9Var3.postRunnable(new ri9(si9Var3, (byte) 1));
                ui9Var.d = null;
                return;
        }
    }
}

package defpackage;
public final class oi9 implements Runnable {
    public final byte a;
    public final ui9 b;

    public oi9(ui9 ui9Var, byte b) {
        this.a = b;
        this.b = ui9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ui9 ui9Var = this.b;
        switch (b) {
            case 0:
                ti9 ti9Var = ui9Var.a;
                if (ti9Var != null) {
                    ti9Var.D();
                    return;
                }
                return;
            case 1:
                ui9Var.c.a(ui9Var.r);
                si9 si9Var = ui9Var.d;
                si9Var.getClass();
                si9Var.postRunnable(new ri9(si9Var, (byte) 1));
                ui9Var.d = null;
                return;
            default:
                ui9Var.c.q(ui9Var.y);
                return;
        }
    }
}

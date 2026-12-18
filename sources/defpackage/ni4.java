package defpackage;
public final class ni4 implements Runnable {
    public final byte a;
    public final ui4 b;
    public final ti4 c;

    public ni4(ui4 ui4Var, ti4 ti4Var, byte b) {
        this.a = b;
        this.b = ui4Var;
        this.c = ti4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ti4 ti4Var = this.c;
        ui4 ui4Var = this.b;
        switch (b) {
            case 0:
                ui4Var.k(ti4Var, null);
                ti4Var.f.freeResources();
                return;
            default:
                ti4Var.l = null;
                ui4Var.H0.remove(ti4Var);
                ti4Var.k = true;
                return;
        }
    }
}

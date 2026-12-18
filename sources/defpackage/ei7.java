package defpackage;
public final class ei7 implements Runnable {
    public final byte a;
    public final ui7 b;

    public ei7(ui7 ui7Var, byte b) {
        this.a = b;
        this.b = ui7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ui7 ui7Var = this.b;
        switch (b) {
            case 0:
                ui7Var.l();
                return;
            case 1:
                ui7Var.getClass();
                a7b.f(false);
                a7b a7bVar = ui7Var.l0;
                if (a7bVar != null) {
                    a7bVar.b(ui7Var.I);
                }
                cm.f3(new ei7(ui7Var, (byte) 0));
                return;
            case 2:
                a7b.f(false);
                a7b a7bVar2 = ui7Var.l0;
                if (a7bVar2 != null) {
                    a7bVar2.b(ui7Var.I);
                }
                cm.f3(new ei7(ui7Var, (byte) 3));
                return;
            default:
                ui7Var.k();
                return;
        }
    }
}

package defpackage;
public final class ci1 implements Runnable {
    public final byte a;
    public final ui1 b;

    public ci1(ui1 ui1Var, byte b) {
        this.a = b;
        this.b = ui1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ui1 ui1Var = this.b;
        switch (b) {
            case 0:
                ui1Var.i1(false);
                ui1Var.I.f();
                return;
            case 1:
                ui1Var.L0 = Integer.MAX_VALUE;
                ui1Var.q1();
                ui1Var.M0 = null;
                return;
            default:
                ui1Var.h1();
                return;
        }
    }
}

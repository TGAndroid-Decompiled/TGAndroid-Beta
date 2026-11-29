package defpackage;
public final class bd6 implements Runnable {
    public final byte a;
    public final gu5 b;
    public final kd6 c;

    public bd6(gu5 gu5Var, kd6 kd6Var, byte b) {
        this.a = b;
        this.b = gu5Var;
        this.c = kd6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kd6 kd6Var = this.c;
        gu5 gu5Var = this.b;
        switch (b) {
            case 0:
                gu5Var.run();
                kd6Var.a();
                return;
            default:
                gu5Var.run();
                kd6Var.a();
                return;
        }
    }
}

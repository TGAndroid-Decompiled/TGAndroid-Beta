package defpackage;
public final class bf6 implements Runnable {
    public final byte a;
    public final ow5 b;
    public final kf6 c;

    public bf6(ow5 ow5Var, kf6 kf6Var, byte b) {
        this.a = b;
        this.b = ow5Var;
        this.c = kf6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kf6 kf6Var = this.c;
        ow5 ow5Var = this.b;
        switch (b) {
            case 0:
                ow5Var.run();
                kf6Var.a();
                return;
            default:
                ow5Var.run();
                kf6Var.a();
                return;
        }
    }
}

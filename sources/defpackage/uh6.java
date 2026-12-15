package defpackage;
public final class uh6 implements Runnable {
    public final byte a;
    public final rz5 b;
    public final di6 c;

    public uh6(rz5 rz5Var, di6 di6Var, byte b) {
        this.a = b;
        this.b = rz5Var;
        this.c = di6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        di6 di6Var = this.c;
        rz5 rz5Var = this.b;
        switch (b) {
            case 0:
                rz5Var.run();
                di6Var.a();
                return;
            default:
                rz5Var.run();
                di6Var.a();
                return;
        }
    }
}

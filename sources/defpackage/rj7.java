package defpackage;
public final class rj7 implements Runnable {
    public final byte a;
    public final sj7 b;

    public rj7(sj7 sj7Var, byte b) {
        this.a = b;
        this.b = sj7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sj7 sj7Var = this.b;
        switch (b) {
            case 0:
                sj7Var.x();
                return;
            default:
                sj7Var.m(true);
                return;
        }
    }
}

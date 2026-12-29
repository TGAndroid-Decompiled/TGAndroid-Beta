package defpackage;
public final class nn8 implements Runnable {
    public final byte a;
    public final rn8 b;

    public nn8(rn8 rn8Var, byte b) {
        this.a = b;
        this.b = rn8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rn8 rn8Var = this.b;
        switch (b) {
            case 0:
                rn8Var.c();
                return;
            default:
                rn8Var.e();
                return;
        }
    }
}

package defpackage;
public final class lk9 implements Runnable {
    public final byte a;
    public final ok9 b;

    public lk9(ok9 ok9Var, byte b) {
        this.a = b;
        this.b = ok9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ok9 ok9Var = this.b;
        switch (b) {
            case 0:
                ok9Var.T0();
                return;
            default:
                ok9Var.Z1.O(true);
                ul.f3(new lk9(ok9Var, (byte) 0), 150L);
                return;
        }
    }
}

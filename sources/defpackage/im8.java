package defpackage;
public final class im8 implements Runnable {
    public final byte a;
    public final mm8 b;

    public im8(mm8 mm8Var, byte b) {
        this.a = b;
        this.b = mm8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mm8 mm8Var = this.b;
        switch (b) {
            case 0:
                mm8Var.d();
                return;
            default:
                mm8Var.f();
                return;
        }
    }
}

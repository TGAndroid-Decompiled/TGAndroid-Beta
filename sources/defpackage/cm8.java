package defpackage;
public final class cm8 implements Runnable {
    public final byte a;
    public final gm8 b;

    public cm8(gm8 gm8Var, byte b) {
        this.a = b;
        this.b = gm8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gm8 gm8Var = this.b;
        switch (b) {
            case 0:
                gm8Var.d();
                return;
            default:
                gm8Var.f();
                return;
        }
    }
}

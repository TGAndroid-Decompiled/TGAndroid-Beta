package defpackage;
public final class gm8 implements Runnable {
    public final byte a;
    public final km8 b;

    public gm8(km8 km8Var, byte b) {
        this.a = b;
        this.b = km8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        km8 km8Var = this.b;
        switch (b) {
            case 0:
                km8Var.d();
                return;
            default:
                km8Var.f();
                return;
        }
    }
}

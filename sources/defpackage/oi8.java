package defpackage;
public final class oi8 implements Runnable {
    public final byte a;
    public final si8 b;

    public oi8(si8 si8Var, byte b) {
        this.a = b;
        this.b = si8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        si8 si8Var = this.b;
        switch (b) {
            case 0:
                si8Var.d();
                return;
            default:
                si8Var.f();
                return;
        }
    }
}

package defpackage;
public final class fm8 implements Runnable {
    public final byte a;
    public final jm8 b;

    public fm8(jm8 jm8Var, byte b) {
        this.a = b;
        this.b = jm8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jm8 jm8Var = this.b;
        switch (b) {
            case 0:
                jm8Var.d();
                return;
            default:
                jm8Var.f();
                return;
        }
    }
}

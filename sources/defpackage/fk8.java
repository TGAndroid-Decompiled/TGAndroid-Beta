package defpackage;
public final class fk8 implements Runnable {
    public final byte a;
    public final jk8 b;

    public fk8(jk8 jk8Var, byte b) {
        this.a = b;
        this.b = jk8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jk8 jk8Var = this.b;
        switch (b) {
            case 0:
                jk8Var.d();
                return;
            default:
                jk8Var.f();
                return;
        }
    }
}

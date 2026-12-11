package defpackage;
public final class cl8 implements Runnable {
    public final byte a;
    public final gl8 b;

    public cl8(gl8 gl8Var, byte b) {
        this.a = b;
        this.b = gl8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gl8 gl8Var = this.b;
        switch (b) {
            case 0:
                gl8Var.d();
                return;
            default:
                gl8Var.f();
                return;
        }
    }
}

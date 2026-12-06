package defpackage;
public final class v28 implements Runnable {
    public final byte a;
    public final q38 b;
    public final rw9 c;

    public v28(q38 q38Var, rw9 rw9Var, byte b) {
        this.a = b;
        this.b = q38Var;
        this.c = rw9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rw9 rw9Var = this.c;
        q38 q38Var = this.b;
        switch (b) {
            case 0:
                q38Var.x0(rw9Var, true);
                return;
            default:
                q38Var.v0(rw9Var);
                return;
        }
    }
}

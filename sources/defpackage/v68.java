package defpackage;
public final class v68 implements Runnable {
    public final byte a;
    public final q78 b;
    public final uz9 c;

    public v68(q78 q78Var, uz9 uz9Var, byte b) {
        this.a = b;
        this.b = q78Var;
        this.c = uz9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        uz9 uz9Var = this.c;
        q78 q78Var = this.b;
        switch (b) {
            case 0:
                q78Var.x0(uz9Var, true);
                return;
            default:
                q78Var.v0(uz9Var);
                return;
        }
    }
}

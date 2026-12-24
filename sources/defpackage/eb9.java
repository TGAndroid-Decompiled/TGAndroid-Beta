package defpackage;
public final class eb9 implements Runnable {
    public final byte a;
    public final ob9 b;

    public eb9(ob9 ob9Var, byte b) {
        this.a = b;
        this.b = ob9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ob9 ob9Var = this.b;
        switch (b) {
            case 0:
                ob9Var.c();
                return;
            case 1:
                ob9Var.d();
                return;
            case 2:
                ob9Var.g(false);
                return;
            default:
                ob9Var.e();
                return;
        }
    }
}

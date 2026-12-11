package defpackage;
public final class sb6 implements Runnable {
    public final byte a;
    public final wb6 b;

    public sb6(wb6 wb6Var, byte b) {
        this.a = b;
        this.b = wb6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wb6 wb6Var = this.b;
        switch (b) {
            case 0:
                wb6Var.b();
                return;
            case 1:
                wb6Var.v(new hzc(), false);
                return;
            default:
                wb6Var.c();
                return;
        }
    }
}

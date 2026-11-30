package defpackage;
public final class mr9 implements Runnable {
    public final byte a;
    public final pr9 b;

    public mr9(pr9 pr9Var, byte b) {
        this.a = b;
        this.b = pr9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pr9 pr9Var = this.b;
        switch (b) {
            case 0:
                if (pr9Var.W != 0) {
                    pr9Var.V = true;
                    return;
                }
                return;
            default:
                pr9Var.c();
                return;
        }
    }
}

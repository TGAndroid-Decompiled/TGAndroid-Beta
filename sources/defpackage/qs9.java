package defpackage;
public final class qs9 implements Runnable {
    public final byte a;
    public final ts9 b;

    public qs9(ts9 ts9Var, byte b) {
        this.a = b;
        this.b = ts9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ts9 ts9Var = this.b;
        switch (b) {
            case 0:
                if (ts9Var.W != 0) {
                    ts9Var.V = true;
                    return;
                }
                return;
            default:
                ts9Var.c();
                return;
        }
    }
}

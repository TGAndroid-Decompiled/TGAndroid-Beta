package defpackage;
public final class oq9 implements Runnable {
    public final byte a;
    public final rq9 b;

    public oq9(rq9 rq9Var, byte b) {
        this.a = b;
        this.b = rq9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rq9 rq9Var = this.b;
        switch (b) {
            case 0:
                if (rq9Var.W != 0) {
                    rq9Var.V = true;
                    return;
                }
                return;
            default:
                rq9Var.c();
                return;
        }
    }
}

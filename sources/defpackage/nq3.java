package defpackage;
public final class nq3 implements Runnable {
    public final byte a;
    public final rq3 b;

    public nq3(rq3 rq3Var, byte b) {
        this.a = b;
        this.b = rq3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rq3 rq3Var = this.b;
        switch (b) {
            case 0:
                rq3Var.X(false);
                return;
            default:
                rq3Var.O(true);
                return;
        }
    }
}

package defpackage;
public final class cq0 implements Runnable {
    public final byte a;
    public final rq0 b;

    public cq0(rq0 rq0Var, byte b) {
        this.a = b;
        this.b = rq0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rq0 rq0Var = this.b;
        switch (b) {
            case 0:
                rq0Var.a(null);
                return;
            default:
                cn.g3(new cq0(rq0Var, (byte) 0));
                return;
        }
    }
}

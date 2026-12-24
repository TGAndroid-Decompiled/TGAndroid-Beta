package defpackage;
public final class kq3 implements Runnable {
    public final byte a;
    public final rq3 b;

    public kq3(rq3 rq3Var, byte b) {
        this.a = b;
        this.b = rq3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rq3 rq3Var = this.b;
        switch (b) {
            case 0:
                for (fq3 fq3Var : rq3Var.V.i0) {
                    ((di6) fq3Var.a.getLayoutManager()).u = false;
                }
                return;
            default:
                rq3Var.K();
                return;
        }
    }
}

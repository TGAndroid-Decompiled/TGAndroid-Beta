package defpackage;
public final class mq3 implements Runnable {
    public final byte a;
    public final sq3 b;

    public mq3(sq3 sq3Var, byte b) {
        this.a = b;
        this.b = sq3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sq3 sq3Var = this.b;
        switch (b) {
            case 0:
                sq3Var.b();
                return;
            case 1:
                sq3Var.e = false;
                pq3 pq3Var = sq3Var.s;
                if (pq3Var != null) {
                    pq3Var.a(true);
                    sq3Var.s = null;
                }
                rq3 rq3Var = sq3Var.n;
                if (rq3Var != null) {
                    rq3Var.a();
                }
                sq3Var.c = false;
                sq3Var.d();
                return;
            default:
                if (sq3Var.c && sq3Var.r != null) {
                    sq3Var.n.b(2131624012, 3500, xd6.N0("VideoConvertFail"));
                    sq3Var.c = false;
                    sq3Var.d();
                    return;
                }
                return;
        }
    }
}

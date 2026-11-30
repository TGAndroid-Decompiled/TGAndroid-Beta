package defpackage;
public final class jq3 implements Runnable {
    public final byte a;
    public final pq3 b;

    public jq3(pq3 pq3Var, byte b) {
        this.a = b;
        this.b = pq3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pq3 pq3Var = this.b;
        switch (b) {
            case 0:
                pq3Var.b();
                return;
            case 1:
                pq3Var.e = false;
                mq3 mq3Var = pq3Var.s;
                if (mq3Var != null) {
                    mq3Var.a(true);
                    pq3Var.s = null;
                }
                oq3 oq3Var = pq3Var.n;
                if (oq3Var != null) {
                    oq3Var.a();
                }
                pq3Var.c = false;
                pq3Var.d();
                return;
            default:
                if (pq3Var.c && pq3Var.r != null) {
                    pq3Var.n.b(2131624012, 3500, sc6.N0("VideoConvertFail"));
                    pq3Var.c = false;
                    pq3Var.d();
                    return;
                }
                return;
        }
    }
}

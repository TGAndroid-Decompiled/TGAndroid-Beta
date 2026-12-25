package defpackage;
public final class iq3 implements Runnable {
    public final byte a;
    public final pq3 b;

    public iq3(pq3 pq3Var, byte b) {
        this.a = b;
        this.b = pq3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pq3 pq3Var = this.b;
        switch (b) {
            case 0:
                for (dq3 dq3Var : pq3Var.V.i0) {
                    ((bi6) dq3Var.a.getLayoutManager()).u = false;
                }
                return;
            default:
                pq3Var.K();
                return;
        }
    }
}

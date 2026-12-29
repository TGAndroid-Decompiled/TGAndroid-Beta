package defpackage;
public final class iq4 implements Runnable {
    public final byte a;
    public final pq4 b;

    public iq4(pq4 pq4Var, byte b) {
        this.a = b;
        this.b = pq4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pq4 pq4Var = this.b;
        switch (b) {
            case 0:
                pq4Var.t();
                if (pq4Var.b.g()) {
                    nm.i3(this, 500L);
                    return;
                }
                return;
            default:
                if (pq4Var.b.z()) {
                    nm.i3(this, 1500L);
                    return;
                }
                pq4Var.y = false;
                pq4Var.q(false);
                pq4Var.A = false;
                return;
        }
    }
}

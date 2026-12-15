package defpackage;
public final class hn6 implements Runnable {
    public final byte a;
    public final pn6 b;
    public final int c;

    public hn6(pn6 pn6Var, int i, byte b) {
        this.a = b;
        this.b = pn6Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        pn6 pn6Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new hn6(pn6Var, i, (byte) 1));
                return;
            case 1:
                pn6Var.z(i);
                return;
            default:
                pn6Var.f.f[i].E(1.0f);
                return;
        }
    }
}

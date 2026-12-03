package defpackage;
public final class uq5 implements Runnable {
    public final byte a;
    public final wq5 b;
    public final Boolean c;

    public uq5(wq5 wq5Var, Boolean bool, byte b) {
        this.a = b;
        this.b = wq5Var;
        this.c = bool;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Boolean bool = this.c;
        wq5 wq5Var = this.b;
        switch (b) {
            case 0:
                wq5Var.h.u.remove(wq5Var.a.e);
                ol.d3(new uq5(wq5Var, bool, (byte) 1));
                return;
            default:
                boolean booleanValue = bool.booleanValue();
                pq5 pq5Var = wq5Var.a;
                if (booleanValue) {
                    ds7.f(pq5Var.o).k(143, pq5Var.e, pq5Var.p);
                    return;
                } else {
                    ds7.f(pq5Var.o).k(144, pq5Var.e, 2);
                    return;
                }
        }
    }
}

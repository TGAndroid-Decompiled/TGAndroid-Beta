package defpackage;
public final class vq5 implements Runnable {
    public final byte a;
    public final xq5 b;
    public final Boolean c;

    public vq5(xq5 xq5Var, Boolean bool, byte b) {
        this.a = b;
        this.b = xq5Var;
        this.c = bool;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Boolean bool = this.c;
        xq5 xq5Var = this.b;
        switch (b) {
            case 0:
                xq5Var.h.u.remove(xq5Var.a.e);
                ol.d3(new vq5(xq5Var, bool, (byte) 1));
                return;
            default:
                boolean booleanValue = bool.booleanValue();
                qq5 qq5Var = xq5Var.a;
                if (booleanValue) {
                    es7.f(qq5Var.o).k(143, qq5Var.e, qq5Var.p);
                    return;
                } else {
                    es7.f(qq5Var.o).k(144, qq5Var.e, 2);
                    return;
                }
        }
    }
}

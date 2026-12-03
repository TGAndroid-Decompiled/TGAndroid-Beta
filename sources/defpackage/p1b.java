package defpackage;
public final class p1b implements Runnable {
    public final byte a;
    public final qy4 b;

    public p1b(qy4 qy4Var, byte b) {
        this.a = b;
        this.b = qy4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qy4 qy4Var = this.b;
        switch (b) {
            case 0:
                qy4Var.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                return;
            case 1:
                qy4Var.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                return;
            case 2:
                ol.d3(new p1b(qy4Var, (byte) 3));
                return;
            default:
                qy4Var.a(Boolean.FALSE, null);
                return;
        }
    }
}

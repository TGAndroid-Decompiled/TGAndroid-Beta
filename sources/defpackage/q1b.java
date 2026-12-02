package defpackage;
public final class q1b implements Runnable {
    public final byte a;
    public final ry4 b;

    public q1b(ry4 ry4Var, byte b) {
        this.a = b;
        this.b = ry4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ry4 ry4Var = this.b;
        switch (b) {
            case 0:
                ry4Var.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                return;
            case 1:
                ry4Var.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                return;
            case 2:
                ol.d3(new q1b(ry4Var, (byte) 3));
                return;
            default:
                ry4Var.a(Boolean.FALSE, null);
                return;
        }
    }
}

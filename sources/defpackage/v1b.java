package defpackage;
public final class v1b implements Runnable {
    public final byte a;
    public final gg2 b;

    public v1b(gg2 gg2Var, byte b) {
        this.a = b;
        this.b = gg2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gg2 gg2Var = this.b;
        switch (b) {
            case 0:
                gg2Var.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                return;
            case 1:
                gg2Var.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                return;
            case 2:
                gg2Var.a(Boolean.FALSE, null);
                return;
            default:
                ol.d3(new v1b(gg2Var, (byte) 2));
                return;
        }
    }
}

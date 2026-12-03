package defpackage;
public final class v1b implements Runnable {
    public final byte a;
    public final hg2 b;

    public v1b(hg2 hg2Var, byte b) {
        this.a = b;
        this.b = hg2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hg2 hg2Var = this.b;
        switch (b) {
            case 0:
                hg2Var.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                return;
            case 1:
                hg2Var.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                return;
            case 2:
                hg2Var.a(Boolean.FALSE, null);
                return;
            default:
                pl.e3(new v1b(hg2Var, (byte) 2));
                return;
        }
    }
}

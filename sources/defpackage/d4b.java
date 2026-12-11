package defpackage;
public final class d4b implements Runnable {
    public final byte a;
    public final iz4 b;

    public d4b(iz4 iz4Var, byte b) {
        this.a = b;
        this.b = iz4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        iz4 iz4Var = this.b;
        switch (b) {
            case 0:
                iz4Var.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                return;
            case 1:
                iz4Var.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                return;
            case 2:
                am.f3(new d4b(iz4Var, (byte) 3));
                return;
            default:
                iz4Var.a(Boolean.FALSE, null);
                return;
        }
    }
}

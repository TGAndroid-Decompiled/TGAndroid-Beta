package defpackage;
public final class h4b implements Runnable {
    public final byte a;
    public final kz4 b;

    public h4b(kz4 kz4Var, byte b) {
        this.a = b;
        this.b = kz4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kz4 kz4Var = this.b;
        switch (b) {
            case 0:
                kz4Var.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                return;
            case 1:
                kz4Var.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                return;
            case 2:
                bm.f3(new h4b(kz4Var, (byte) 3));
                return;
            default:
                kz4Var.a(Boolean.FALSE, null);
                return;
        }
    }
}

package defpackage;
public final class t5b implements Runnable {
    public final byte a;
    public final zz4 b;

    public t5b(zz4 zz4Var, byte b) {
        this.a = b;
        this.b = zz4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zz4 zz4Var = this.b;
        switch (b) {
            case 0:
                zz4Var.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                return;
            case 1:
                zz4Var.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                return;
            case 2:
                bm.f3(new t5b(zz4Var, (byte) 3));
                return;
            default:
                zz4Var.a(Boolean.FALSE, null);
                return;
        }
    }
}

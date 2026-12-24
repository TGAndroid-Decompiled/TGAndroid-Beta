package defpackage;
public final class p7b implements Runnable {
    public final byte a;
    public final f05 b;

    public p7b(f05 f05Var, byte b) {
        this.a = b;
        this.b = f05Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        f05 f05Var = this.b;
        switch (b) {
            case 0:
                f05Var.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                return;
            case 1:
                f05Var.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                return;
            case 2:
                bm.g3(new p7b(f05Var, (byte) 3));
                return;
            default:
                f05Var.a(Boolean.FALSE, null);
                return;
        }
    }
}

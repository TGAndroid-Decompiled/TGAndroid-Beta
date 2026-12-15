package defpackage;
public final class p5b implements Runnable {
    public final byte a;
    public final wz4 b;

    public p5b(wz4 wz4Var, byte b) {
        this.a = b;
        this.b = wz4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wz4 wz4Var = this.b;
        switch (b) {
            case 0:
                wz4Var.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                return;
            case 1:
                wz4Var.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                return;
            case 2:
                bm.f3(new p5b(wz4Var, (byte) 3));
                return;
            default:
                wz4Var.a(Boolean.FALSE, null);
                return;
        }
    }
}

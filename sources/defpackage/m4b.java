package defpackage;
public final class m4b implements Runnable {
    public final byte a;
    public final pg2 b;

    public m4b(pg2 pg2Var, byte b) {
        this.a = b;
        this.b = pg2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pg2 pg2Var = this.b;
        switch (b) {
            case 0:
                pg2Var.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                return;
            case 1:
                pg2Var.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                return;
            case 2:
                pg2Var.a(Boolean.FALSE, null);
                return;
            default:
                bm.f3(new m4b(pg2Var, (byte) 2));
                return;
        }
    }
}

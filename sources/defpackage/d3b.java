package defpackage;
public final class d3b implements Runnable {
    public final byte a;
    public final az4 b;

    public d3b(az4 az4Var, byte b) {
        this.a = b;
        this.b = az4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        az4 az4Var = this.b;
        switch (b) {
            case 0:
                az4Var.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                return;
            case 1:
                az4Var.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                return;
            case 2:
                pl.e3(new d3b(az4Var, (byte) 3));
                return;
            default:
                az4Var.a(Boolean.FALSE, null);
                return;
        }
    }
}

package defpackage;
public final class m3b implements Runnable {
    public final byte a;
    public final gz4 b;

    public m3b(gz4 gz4Var, byte b) {
        this.a = b;
        this.b = gz4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gz4 gz4Var = this.b;
        switch (b) {
            case 0:
                gz4Var.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                return;
            case 1:
                gz4Var.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                return;
            case 2:
                ul.e3(new m3b(gz4Var, (byte) 3));
                return;
            default:
                gz4Var.a(Boolean.FALSE, null);
                return;
        }
    }
}

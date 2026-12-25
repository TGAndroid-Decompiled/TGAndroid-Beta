package defpackage;
public final class seb implements Runnable {
    public final byte a;
    public final cj2 b;

    public seb(cj2 cj2Var, byte b) {
        this.a = b;
        this.b = cj2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cj2 cj2Var = this.b;
        switch (b) {
            case 0:
                cj2Var.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                return;
            case 1:
                cj2Var.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                return;
            case 2:
                cj2Var.a(Boolean.FALSE, null);
                return;
            default:
                cn.g3(new seb(cj2Var, (byte) 2));
                return;
        }
    }
}

package defpackage;
public final class qya implements Runnable {
    public final byte a;
    public final ze2 b;

    public qya(ze2 ze2Var, byte b) {
        this.a = b;
        this.b = ze2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ze2 ze2Var = this.b;
        switch (b) {
            case 0:
                ze2Var.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                return;
            case 1:
                ze2Var.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                return;
            case 2:
                ze2Var.a(Boolean.FALSE, null);
                return;
            default:
                gl.d3(new qya(ze2Var, (byte) 2));
                return;
        }
    }
}

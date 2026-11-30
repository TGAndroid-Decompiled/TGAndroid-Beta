package defpackage;
public final class lya implements Runnable {
    public final byte a;
    public final fw4 b;

    public lya(fw4 fw4Var, byte b) {
        this.a = b;
        this.b = fw4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fw4 fw4Var = this.b;
        switch (b) {
            case 0:
                fw4Var.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                return;
            case 1:
                fw4Var.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                return;
            case 2:
                gl.d3(new lya(fw4Var, (byte) 3));
                return;
            default:
                fw4Var.a(Boolean.FALSE, null);
                return;
        }
    }
}

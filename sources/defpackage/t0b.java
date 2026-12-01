package defpackage;
public final class t0b implements Runnable {
    public final byte a;
    public final wx4 b;

    public t0b(wx4 wx4Var, byte b) {
        this.a = b;
        this.b = wx4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wx4 wx4Var = this.b;
        switch (b) {
            case 0:
                wx4Var.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                return;
            case 1:
                wx4Var.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                return;
            case 2:
                gl.d3(new t0b(wx4Var, (byte) 3));
                return;
            default:
                wx4Var.a(Boolean.FALSE, null);
                return;
        }
    }
}

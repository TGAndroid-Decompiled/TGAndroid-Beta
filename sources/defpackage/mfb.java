package defpackage;
public final class mfb implements Runnable {
    public final byte a;
    public final g55 b;

    public mfb(g55 g55Var, byte b) {
        this.a = b;
        this.b = g55Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        g55 g55Var = this.b;
        switch (b) {
            case 0:
                g55Var.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                return;
            case 1:
                g55Var.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                return;
            case 2:
                cn.g3(new mfb(g55Var, (byte) 3));
                return;
            default:
                g55Var.a(Boolean.FALSE, null);
                return;
        }
    }
}

package defpackage;
public final class r3b implements Runnable {
    public final byte a;
    public final lg2 b;

    public r3b(lg2 lg2Var, byte b) {
        this.a = b;
        this.b = lg2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lg2 lg2Var = this.b;
        switch (b) {
            case 0:
                lg2Var.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                return;
            case 1:
                lg2Var.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                return;
            case 2:
                lg2Var.a(Boolean.FALSE, null);
                return;
            default:
                ul.e3(new r3b(lg2Var, (byte) 2));
                return;
        }
    }
}

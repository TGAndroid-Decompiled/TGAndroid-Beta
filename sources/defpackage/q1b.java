package defpackage;
public final class q1b implements Runnable {
    public final byte a;
    public final sy4 b;

    public q1b(sy4 sy4Var, byte b) {
        this.a = b;
        this.b = sy4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sy4 sy4Var = this.b;
        switch (b) {
            case 0:
                sy4Var.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                return;
            case 1:
                sy4Var.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                return;
            case 2:
                pl.e3(new q1b(sy4Var, (byte) 3));
                return;
            default:
                sy4Var.a(Boolean.FALSE, null);
                return;
        }
    }
}

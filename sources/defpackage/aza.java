package defpackage;
public final class aza implements Runnable {
    public final byte a;
    public final ly4 b;

    public aza(ly4 ly4Var, byte b) {
        this.a = b;
        this.b = ly4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ly4 ly4Var = this.b;
        switch (b) {
            case 0:
                ly4Var.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                return;
            case 1:
                ly4Var.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                return;
            case 2:
                ly4Var.a(Boolean.FALSE, null);
                return;
            default:
                pm.h3(new aza(ly4Var, (byte) 2));
                return;
        }
    }
}

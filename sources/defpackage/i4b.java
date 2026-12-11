package defpackage;
public final class i4b implements Runnable {
    public final byte a;
    public final og2 b;

    public i4b(og2 og2Var, byte b) {
        this.a = b;
        this.b = og2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        og2 og2Var = this.b;
        switch (b) {
            case 0:
                og2Var.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                return;
            case 1:
                og2Var.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                return;
            case 2:
                og2Var.a(Boolean.FALSE, null);
                return;
            default:
                am.f3(new i4b(og2Var, (byte) 2));
                return;
        }
    }
}

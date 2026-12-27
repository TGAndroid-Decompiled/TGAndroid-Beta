package defpackage;
public final class lfb implements Runnable {
    public final byte a;
    public final vi2 b;

    public lfb(vi2 vi2Var, byte b) {
        this.a = b;
        this.b = vi2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vi2 vi2Var = this.b;
        switch (b) {
            case 0:
                vi2Var.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                return;
            case 1:
                vi2Var.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                return;
            case 2:
                vi2Var.a(Boolean.FALSE, null);
                return;
            default:
                an.h3(new lfb(vi2Var, (byte) 2));
                return;
        }
    }
}

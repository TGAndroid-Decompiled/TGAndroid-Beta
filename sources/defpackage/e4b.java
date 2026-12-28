package defpackage;
public final class e4b implements Runnable {
    public final byte a;
    public final jg2 b;

    public e4b(jg2 jg2Var, byte b) {
        this.a = b;
        this.b = jg2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jg2 jg2Var = this.b;
        switch (b) {
            case 0:
                jg2Var.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                return;
            case 1:
                jg2Var.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                return;
            case 2:
                jg2Var.a(Boolean.FALSE, null);
                return;
            default:
                nm.h3(new e4b(jg2Var, (byte) 2));
                return;
        }
    }
}

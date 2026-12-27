package defpackage;
public final class gfb implements Runnable {
    public final byte a;
    public final b55 b;

    public gfb(b55 b55Var, byte b) {
        this.a = b;
        this.b = b55Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        b55 b55Var = this.b;
        switch (b) {
            case 0:
                b55Var.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                return;
            case 1:
                b55Var.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                return;
            case 2:
                an.h3(new gfb(b55Var, (byte) 3));
                return;
            default:
                b55Var.a(Boolean.FALSE, null);
                return;
        }
    }
}

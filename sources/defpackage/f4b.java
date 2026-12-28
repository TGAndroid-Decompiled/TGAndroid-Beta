package defpackage;
public final class f4b implements Runnable {
    public final byte a;
    public final a15 b;

    public f4b(a15 a15Var, byte b) {
        this.a = b;
        this.b = a15Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        a15 a15Var = this.b;
        switch (b) {
            case 0:
                a15Var.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                return;
            case 1:
                a15Var.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                return;
            case 2:
                a15Var.a(Boolean.FALSE, null);
                return;
            default:
                nm.h3(new f4b(a15Var, (byte) 2));
                return;
        }
    }
}

package defpackage;
public final class neb implements Runnable {
    public final byte a;
    public final e55 b;

    public neb(e55 e55Var, byte b) {
        this.a = b;
        this.b = e55Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        e55 e55Var = this.b;
        switch (b) {
            case 0:
                e55Var.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                return;
            case 1:
                e55Var.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                return;
            case 2:
                cn.g3(new neb(e55Var, (byte) 3));
                return;
            default:
                e55Var.a(Boolean.FALSE, null);
                return;
        }
    }
}

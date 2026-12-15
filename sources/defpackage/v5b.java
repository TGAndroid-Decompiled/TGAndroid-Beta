package defpackage;
public final class v5b implements Runnable {
    public final byte a;
    public final b05 b;

    public v5b(b05 b05Var, byte b) {
        this.a = b;
        this.b = b05Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        b05 b05Var = this.b;
        switch (b) {
            case 0:
                b05Var.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                return;
            case 1:
                b05Var.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                return;
            case 2:
                bm.f3(new v5b(b05Var, (byte) 3));
                return;
            default:
                b05Var.a(Boolean.FALSE, null);
                return;
        }
    }
}

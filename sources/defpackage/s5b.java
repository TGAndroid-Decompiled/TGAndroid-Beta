package defpackage;
public final class s5b implements Runnable {
    public final byte a;
    public final yz4 b;

    public s5b(yz4 yz4Var, byte b) {
        this.a = b;
        this.b = yz4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yz4 yz4Var = this.b;
        switch (b) {
            case 0:
                yz4Var.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                return;
            case 1:
                yz4Var.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                return;
            case 2:
                bm.f3(new s5b(yz4Var, (byte) 3));
                return;
            default:
                yz4Var.a(Boolean.FALSE, null);
                return;
        }
    }
}

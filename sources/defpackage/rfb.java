package defpackage;
public final class rfb implements Runnable {
    public final byte a;
    public final ej2 b;

    public rfb(ej2 ej2Var, byte b) {
        this.a = b;
        this.b = ej2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ej2 ej2Var = this.b;
        switch (b) {
            case 0:
                ej2Var.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                return;
            case 1:
                ej2Var.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                return;
            case 2:
                ej2Var.a(Boolean.FALSE, null);
                return;
            default:
                cn.g3(new rfb(ej2Var, (byte) 2));
                return;
        }
    }
}

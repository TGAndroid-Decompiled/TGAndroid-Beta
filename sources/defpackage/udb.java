package defpackage;
public final class udb implements Runnable {
    public final byte a;
    public final ai2 b;

    public udb(ai2 ai2Var, byte b) {
        this.a = b;
        this.b = ai2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ai2 ai2Var = this.b;
        switch (b) {
            case 0:
                ai2Var.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                return;
            case 1:
                ai2Var.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                return;
            case 2:
                ai2Var.a(Boolean.FALSE, null);
                return;
            default:
                cm.f3(new udb(ai2Var, (byte) 2));
                return;
        }
    }
}

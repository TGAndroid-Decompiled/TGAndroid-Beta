package defpackage;
public final class sza implements Runnable {
    public final byte a;
    public final ax4 b;

    public sza(ax4 ax4Var, byte b) {
        this.a = b;
        this.b = ax4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ax4 ax4Var = this.b;
        switch (b) {
            case 0:
                ax4Var.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                return;
            case 1:
                ax4Var.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                return;
            case 2:
                hl.d3(new sza(ax4Var, (byte) 3));
                return;
            default:
                ax4Var.a(Boolean.FALSE, null);
                return;
        }
    }
}

package defpackage;
public final class pdb implements Runnable {
    public final byte a;
    public final c45 b;

    public pdb(c45 c45Var, byte b) {
        this.a = b;
        this.b = c45Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        c45 c45Var = this.b;
        switch (b) {
            case 0:
                c45Var.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                return;
            case 1:
                c45Var.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                return;
            case 2:
                cm.f3(new pdb(c45Var, (byte) 3));
                return;
            default:
                c45Var.a(Boolean.FALSE, null);
                return;
        }
    }
}

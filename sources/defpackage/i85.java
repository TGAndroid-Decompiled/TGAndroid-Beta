package defpackage;
public final class i85 implements Runnable {
    public final byte a;
    public final c95 b;
    public final kyc c;

    public i85(c95 c95Var, kyc kycVar, byte b) {
        this.a = b;
        this.b = c95Var;
        this.c = kycVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kyc kycVar = this.c;
        c95 c95Var = this.b;
        switch (b) {
            case 0:
                if (kycVar != null) {
                    kycVar.a(Boolean.FALSE);
                }
                c95Var.dismiss();
                return;
            case 1:
                if (kycVar != null) {
                    kycVar.a(Boolean.FALSE);
                }
                c95Var.dismiss();
                return;
            default:
                if (kycVar != null) {
                    kycVar.a(Boolean.FALSE);
                }
                c95Var.dismiss();
                return;
        }
    }
}

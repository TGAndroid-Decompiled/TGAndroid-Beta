package defpackage;
public final class rt3 implements Runnable {
    public final byte a = 1;
    public final String b;
    public final kyc c;

    public rt3(kyc kycVar, String str) {
        this.c = kycVar;
        this.b = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kyc kycVar = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                kycVar.a(str);
                return;
            default:
                cn.g3(new bh9(kycVar, lg9.c(str, cn.M(240.0f), tb4.M, 0.75f, null), (byte) 7));
                return;
        }
    }

    public rt3(String str, kyc kycVar) {
        this.b = str;
        this.c = kycVar;
    }
}

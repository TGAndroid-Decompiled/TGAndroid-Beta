package defpackage;
public final class jyc implements Runnable {
    public final byte a;
    public final kyc b;

    public jyc(kyc kycVar, byte b) {
        this.a = b;
        this.b = kycVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kyc kycVar = this.b;
        switch (b) {
            case 0:
                pl.e3(new jyc(kycVar, (byte) 1));
                return;
            default:
                kycVar.a();
                return;
        }
    }
}

package defpackage;
public final class rg implements Runnable {
    public final byte a;
    public final kyc b;
    public final long c;

    public rg(kyc kycVar, long j, byte b) {
        this.a = b;
        this.b = kycVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        kyc kycVar = this.b;
        switch (b) {
            case 0:
                kycVar.a(Long.valueOf(j));
                return;
            default:
                kycVar.a(Long.valueOf(j));
                return;
        }
    }
}

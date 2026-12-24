package defpackage;
public final class vs9 implements Runnable {
    public final byte a;
    public final boolean[] b;
    public final kyc c;

    public vs9(ygb ygbVar, boolean[] zArr, kyc kycVar) {
        this.a = (byte) 2;
        this.b = zArr;
        this.c = kycVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kyc kycVar = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0] && kycVar != null) {
                    zArr[0] = true;
                    kycVar.a(Boolean.FALSE);
                    return;
                }
                return;
            case 1:
                if (!zArr[0] && kycVar != null) {
                    zArr[0] = true;
                    kycVar.a(Boolean.TRUE);
                }
                cn.h3(new hz6((byte) 18), 220L);
                return;
            default:
                if (!zArr[0] && kycVar != null) {
                    kycVar.a("cancelled");
                    zArr[0] = true;
                    return;
                }
                return;
        }
    }

    public vs9(byte b, kyc kycVar, boolean[] zArr) {
        this.a = b;
        this.b = zArr;
        this.c = kycVar;
    }
}

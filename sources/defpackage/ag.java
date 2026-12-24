package defpackage;
public final class ag implements we {
    public final byte a;
    public final kyc b;
    public final boolean[] c;

    public ag(byte b, kyc kycVar, boolean[] zArr) {
        this.a = b;
        this.b = kycVar;
        this.c = zArr;
    }

    @Override
    public final void y(ef efVar, int i) {
        byte b = this.a;
        boolean[] zArr = this.c;
        kyc kycVar = this.b;
        switch (b) {
            case 0:
                kycVar.a(Boolean.valueOf(zArr[0]));
                return;
            default:
                kycVar.a(Boolean.TRUE);
                zArr[0] = true;
                efVar.dismiss();
                return;
        }
    }
}

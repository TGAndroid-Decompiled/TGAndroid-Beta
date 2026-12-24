package defpackage;
public final class hfb implements kyc {
    public final byte a = 1;
    public final ygb b;
    public final int c;
    public final kyc d;
    public final boolean[] e;
    public final kyc f;

    public hfb(ygb ygbVar, int i, kyc kycVar, boolean[] zArr, kyc kycVar2) {
        this.b = ygbVar;
        this.c = i;
        this.d = kycVar;
        this.e = zArr;
        this.f = kycVar2;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        String str = "failed";
        kyc kycVar = this.f;
        boolean[] zArr = this.e;
        kyc kycVar2 = this.d;
        int i = this.c;
        ygb ygbVar = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                zArr[0] = true;
                if (i > 0) {
                    ygbVar.P();
                }
                if (kycVar2 != null) {
                    if (bool.booleanValue()) {
                        str = "paid";
                    }
                    kycVar2.a(str);
                }
                if (kycVar != null) {
                    kycVar.a(Boolean.TRUE);
                    return;
                }
                return;
            default:
                if (i > 0) {
                    ygbVar.P();
                }
                if (kycVar2 != null) {
                    kycVar2.a(Boolean.TRUE);
                }
                zArr[0] = true;
                if (kycVar != null) {
                    if (bool.booleanValue()) {
                        str = "paid";
                    }
                    kycVar.a(str);
                    return;
                }
                return;
        }
    }

    public hfb(ygb ygbVar, boolean[] zArr, int i, kyc kycVar, kyc kycVar2) {
        this.b = ygbVar;
        this.e = zArr;
        this.c = i;
        this.d = kycVar;
        this.f = kycVar2;
    }
}

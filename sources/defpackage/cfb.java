package defpackage;
public final class cfb implements dyc {
    public final byte a = 0;
    public final boolean[] b;
    public final dyc c;
    public final kyc d;

    public cfb(kyc kycVar, boolean[] zArr, dyc dycVar) {
        this.d = kycVar;
        this.b = zArr;
        this.c = dycVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        String str = "failed";
        kyc kycVar = this.d;
        dyc dycVar = this.c;
        boolean[] zArr = this.b;
        Long l = (Long) obj;
        Boolean bool = (Boolean) obj2;
        switch (b) {
            case 0:
                if (kycVar != null) {
                    kycVar.a(Boolean.TRUE);
                }
                zArr[0] = true;
                if (bool.booleanValue()) {
                    str = "paid";
                }
                dycVar.a(str, l);
                return;
            default:
                zArr[0] = true;
                if (bool.booleanValue()) {
                    str = "paid";
                }
                dycVar.a(str, l);
                if (kycVar != null) {
                    kycVar.a(Boolean.TRUE);
                    return;
                }
                return;
        }
    }

    public cfb(boolean[] zArr, dyc dycVar, kyc kycVar) {
        this.b = zArr;
        this.c = dycVar;
        this.d = kycVar;
    }
}

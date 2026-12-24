package defpackage;

import org.telegram.tgnet.tl.TL_stars;
public final class ga2 implements kyc {
    public final byte a;
    public final kyc b;

    public ga2(kyc kycVar, byte b) {
        this.a = b;
        this.b = kycVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        kyc kycVar = this.b;
        switch (b) {
            case 0:
                kycVar.a(new fy8((String) obj));
                return;
            case 1:
                xid xidVar = (xid) obj;
                if (xidVar != null) {
                    kycVar.a(xidVar);
                    return;
                }
                return;
            case 2:
                String str = (String) obj;
                fh5.m("disconnect session", str);
                kycVar.a(str);
                return;
            case 3:
                int[] iArr = (int[]) obj;
                boolean z = false;
                if (iArr.length >= 1 && iArr[0] == 0) {
                    z = true;
                }
                kycVar.a(Boolean.valueOf(z));
                return;
            case 4:
                kycVar.a((TL_stars.StarGift) obj);
                return;
            default:
                kycVar.a((Boolean) obj);
                return;
        }
    }
}

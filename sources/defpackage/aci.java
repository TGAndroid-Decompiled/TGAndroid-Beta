package defpackage;

import org.telegram.tgnet.TLObject;
public abstract class aci {
    public static void a(kyc kycVar) {
        kycVar.subscription = TLObject.hasFlag(kycVar.flags, 4096);
        kycVar.floodskip = TLObject.hasFlag(kycVar.flags, 32768);
        kycVar.paid_message = TLObject.hasFlag(kycVar.flags, 524288);
        kycVar.premium_gift = TLObject.hasFlag(kycVar.flags, 1048576);
    }
}

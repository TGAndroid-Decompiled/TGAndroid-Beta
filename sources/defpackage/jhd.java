package defpackage;

import org.telegram.tgnet.tl.TL_wallet;
public final class jhd implements kyc {
    public final byte a;
    public final thd b;

    public jhd(thd thdVar, byte b) {
        this.a = b;
        this.b = thdVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        thd thdVar = this.b;
        switch (b) {
            case 0:
                thdVar.z0((String) obj);
                return;
            case 1:
                thdVar.u0 = (TL_wallet.walletTransaction) obj;
                return;
            case 2:
                thdVar.u0 = (TL_wallet.walletTransaction) obj;
                return;
            default:
                thdVar.u0 = (TL_wallet.walletTransaction) obj;
                return;
        }
    }
}

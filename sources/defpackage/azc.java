package defpackage;

import org.telegram.tgnet.tl.TL_wallet;
public final class azc implements phc {
    public final byte a;
    public final kzc b;

    public azc(kzc kzcVar, byte b) {
        this.a = b;
        this.b = kzcVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        kzc kzcVar = this.b;
        switch (b) {
            case 0:
                kzcVar.q0((String) obj);
                return;
            case 1:
                kzcVar.r0 = (TL_wallet.walletTransaction) obj;
                return;
            case 2:
                kzcVar.r0 = (TL_wallet.walletTransaction) obj;
                return;
            default:
                kzcVar.r0 = (TL_wallet.walletTransaction) obj;
                return;
        }
    }
}

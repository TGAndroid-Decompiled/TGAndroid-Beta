package defpackage;

import org.telegram.tgnet.tl.TL_wallet;
public final class fzc implements vhc {
    public final byte a;
    public final pzc b;

    public fzc(pzc pzcVar, byte b) {
        this.a = b;
        this.b = pzcVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        pzc pzcVar = this.b;
        switch (b) {
            case 0:
                pzcVar.r0((String) obj);
                return;
            case 1:
                pzcVar.r0 = (TL_wallet.walletTransaction) obj;
                return;
            case 2:
                pzcVar.r0 = (TL_wallet.walletTransaction) obj;
                return;
            default:
                pzcVar.r0 = (TL_wallet.walletTransaction) obj;
                return;
        }
    }
}

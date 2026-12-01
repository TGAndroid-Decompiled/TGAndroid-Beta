package defpackage;

import org.telegram.tgnet.tl.TL_wallet;
public final class dzc implements shc {
    public final byte a;
    public final nzc b;

    public dzc(nzc nzcVar, byte b) {
        this.a = b;
        this.b = nzcVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        nzc nzcVar = this.b;
        switch (b) {
            case 0:
                nzcVar.q0((String) obj);
                return;
            case 1:
                nzcVar.r0 = (TL_wallet.walletTransaction) obj;
                return;
            case 2:
                nzcVar.r0 = (TL_wallet.walletTransaction) obj;
                return;
            default:
                nzcVar.r0 = (TL_wallet.walletTransaction) obj;
                return;
        }
    }
}

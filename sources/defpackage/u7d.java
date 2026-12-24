package defpackage;

import org.telegram.tgnet.tl.TL_wallet;
public final class u7d implements cqc {
    public final byte a;
    public final e8d b;

    public u7d(e8d e8dVar, byte b) {
        this.a = b;
        this.b = e8dVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        e8d e8dVar = this.b;
        switch (b) {
            case 0:
                e8dVar.s0((String) obj);
                return;
            case 1:
                e8dVar.r0 = (TL_wallet.walletTransaction) obj;
                return;
            case 2:
                e8dVar.r0 = (TL_wallet.walletTransaction) obj;
                return;
            default:
                e8dVar.r0 = (TL_wallet.walletTransaction) obj;
                return;
        }
    }
}

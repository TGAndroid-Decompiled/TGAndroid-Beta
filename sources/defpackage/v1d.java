package defpackage;

import org.telegram.tgnet.tl.TL_wallet;
public final class v1d implements mkc {
    public final byte a;
    public final e2d b;

    public v1d(e2d e2dVar, byte b) {
        this.a = b;
        this.b = e2dVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        e2d e2dVar = this.b;
        switch (b) {
            case 0:
                e2dVar.r0((String) obj);
                return;
            case 1:
                e2dVar.r0 = (TL_wallet.walletTransaction) obj;
                return;
            case 2:
                e2dVar.r0 = (TL_wallet.walletTransaction) obj;
                return;
            default:
                e2dVar.r0 = (TL_wallet.walletTransaction) obj;
                return;
        }
    }
}

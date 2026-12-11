package defpackage;

import org.telegram.tgnet.tl.TL_wallet;
public final class f2d implements xkc {
    public final byte a;
    public final p2d b;

    public f2d(p2d p2dVar, byte b) {
        this.a = b;
        this.b = p2dVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        p2d p2dVar = this.b;
        switch (b) {
            case 0:
                p2dVar.s0((String) obj);
                return;
            case 1:
                p2dVar.r0 = (TL_wallet.walletTransaction) obj;
                return;
            case 2:
                p2dVar.r0 = (TL_wallet.walletTransaction) obj;
                return;
            default:
                p2dVar.r0 = (TL_wallet.walletTransaction) obj;
                return;
        }
    }
}

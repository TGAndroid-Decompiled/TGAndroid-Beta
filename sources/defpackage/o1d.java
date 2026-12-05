package defpackage;

import org.telegram.tgnet.tl.TL_wallet;
public final class o1d implements fkc {
    public final byte a;
    public final x1d b;

    public o1d(x1d x1dVar, byte b) {
        this.a = b;
        this.b = x1dVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        x1d x1dVar = this.b;
        switch (b) {
            case 0:
                x1dVar.r0((String) obj);
                return;
            case 1:
                x1dVar.r0 = (TL_wallet.walletTransaction) obj;
                return;
            case 2:
                x1dVar.r0 = (TL_wallet.walletTransaction) obj;
                return;
            default:
                x1dVar.r0 = (TL_wallet.walletTransaction) obj;
                return;
        }
    }
}

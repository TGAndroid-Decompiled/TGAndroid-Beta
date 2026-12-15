package defpackage;

import org.telegram.tgnet.tl.TL_wallet;
public final class a4d implements qmc {
    public final byte a;
    public final j4d b;

    public a4d(j4d j4dVar, byte b) {
        this.a = b;
        this.b = j4dVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        j4d j4dVar = this.b;
        switch (b) {
            case 0:
                j4dVar.s0((String) obj);
                return;
            case 1:
                j4dVar.r0 = (TL_wallet.walletTransaction) obj;
                return;
            case 2:
                j4dVar.r0 = (TL_wallet.walletTransaction) obj;
                return;
            default:
                j4dVar.r0 = (TL_wallet.walletTransaction) obj;
                return;
        }
    }
}

package defpackage;

import org.telegram.tgnet.tl.TL_wallet;
public final class m4d implements zmc {
    public final byte a;
    public final v4d b;

    public m4d(v4d v4dVar, byte b) {
        this.a = b;
        this.b = v4dVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        v4d v4dVar = this.b;
        switch (b) {
            case 0:
                v4dVar.s0((String) obj);
                return;
            case 1:
                v4dVar.r0 = (TL_wallet.walletTransaction) obj;
                return;
            case 2:
                v4dVar.r0 = (TL_wallet.walletTransaction) obj;
                return;
            default:
                v4dVar.r0 = (TL_wallet.walletTransaction) obj;
                return;
        }
    }
}

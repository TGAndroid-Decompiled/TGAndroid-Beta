package defpackage;

import org.telegram.tgnet.tl.TL_wallet;
public final class o4d implements cnc {
    public final byte a;
    public final x4d b;

    public o4d(x4d x4dVar, byte b) {
        this.a = b;
        this.b = x4dVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        x4d x4dVar = this.b;
        switch (b) {
            case 0:
                x4dVar.s0((String) obj);
                return;
            case 1:
                x4dVar.r0 = (TL_wallet.walletTransaction) obj;
                return;
            case 2:
                x4dVar.r0 = (TL_wallet.walletTransaction) obj;
                return;
            default:
                x4dVar.r0 = (TL_wallet.walletTransaction) obj;
                return;
        }
    }
}

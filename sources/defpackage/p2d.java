package defpackage;

import org.telegram.tgnet.tl.TL_wallet;
public final class p2d implements glc {
    public final byte a;
    public final a3d b;

    public p2d(a3d a3dVar, byte b) {
        this.a = b;
        this.b = a3dVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        a3d a3dVar = this.b;
        switch (b) {
            case 0:
                a3dVar.r0((String) obj);
                return;
            case 1:
                a3dVar.r0 = (TL_wallet.walletTransaction) obj;
                return;
            case 2:
                a3dVar.r0 = (TL_wallet.walletTransaction) obj;
                return;
            default:
                a3dVar.r0 = (TL_wallet.walletTransaction) obj;
                return;
        }
    }
}

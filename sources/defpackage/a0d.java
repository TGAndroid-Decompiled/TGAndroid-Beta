package defpackage;

import org.telegram.tgnet.tl.TL_wallet;
public final class a0d implements qic {
    public final byte a;
    public final k0d b;

    public a0d(k0d k0dVar, byte b) {
        this.a = b;
        this.b = k0dVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        k0d k0dVar = this.b;
        switch (b) {
            case 0:
                k0dVar.r0((String) obj);
                return;
            case 1:
                k0dVar.r0 = (TL_wallet.walletTransaction) obj;
                return;
            case 2:
                k0dVar.r0 = (TL_wallet.walletTransaction) obj;
                return;
            default:
                k0dVar.r0 = (TL_wallet.walletTransaction) obj;
                return;
        }
    }
}

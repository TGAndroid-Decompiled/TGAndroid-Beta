package defpackage;

import org.telegram.tgnet.tl.TL_wallet;
public final class r0f implements qhe {
    public final byte a;
    public final c1f b;

    public r0f(c1f c1fVar, byte b) {
        this.a = b;
        this.b = c1fVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        c1f c1fVar = this.b;
        switch (b) {
            case 0:
                c1fVar.z0((String) obj);
                return;
            case 1:
                c1fVar.u0 = (TL_wallet.walletTransaction) obj;
                return;
            case 2:
                c1fVar.u0 = (TL_wallet.walletTransaction) obj;
                return;
            default:
                c1fVar.u0 = (TL_wallet.walletTransaction) obj;
                return;
        }
    }
}

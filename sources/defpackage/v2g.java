package defpackage;

import org.telegram.tgnet.tl.TL_wallet;
public final class v2g implements yjf {
    public final byte a;
    public final e3g b;

    public v2g(e3g e3gVar, byte b) {
        this.a = b;
        this.b = e3gVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        e3g e3gVar = this.b;
        switch (b) {
            case 0:
                e3gVar.y0((String) obj);
                return;
            case 1:
                e3gVar.u0 = (TL_wallet.walletTransaction) obj;
                return;
            case 2:
                e3gVar.u0 = (TL_wallet.walletTransaction) obj;
                return;
            default:
                e3gVar.u0 = (TL_wallet.walletTransaction) obj;
                return;
        }
    }
}

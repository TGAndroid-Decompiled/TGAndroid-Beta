package defpackage;

import org.telegram.tgnet.tl.TL_wallet;
public final class k4d implements xmc {
    public final byte a;
    public final t4d b;

    public k4d(t4d t4dVar, byte b) {
        this.a = b;
        this.b = t4dVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        t4d t4dVar = this.b;
        switch (b) {
            case 0:
                t4dVar.s0((String) obj);
                return;
            case 1:
                t4dVar.r0 = (TL_wallet.walletTransaction) obj;
                return;
            case 2:
                t4dVar.r0 = (TL_wallet.walletTransaction) obj;
                return;
            default:
                t4dVar.r0 = (TL_wallet.walletTransaction) obj;
                return;
        }
    }
}

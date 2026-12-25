package defpackage;

import org.telegram.tgnet.tl.TL_wallet;
public final class bgd implements cxc {
    public final byte a;
    public final kgd b;

    public bgd(kgd kgdVar, byte b) {
        this.a = b;
        this.b = kgdVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        kgd kgdVar = this.b;
        switch (b) {
            case 0:
                kgdVar.z0((String) obj);
                return;
            case 1:
                kgdVar.u0 = (TL_wallet.walletTransaction) obj;
                return;
            case 2:
                kgdVar.u0 = (TL_wallet.walletTransaction) obj;
                return;
            default:
                kgdVar.u0 = (TL_wallet.walletTransaction) obj;
                return;
        }
    }
}

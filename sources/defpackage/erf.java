package defpackage;

import org.telegram.tgnet.tl.TL_wallet;
public final class erf implements d8f {
    public final byte a;
    public final nrf b;

    public erf(nrf nrfVar, byte b) {
        this.a = b;
        this.b = nrfVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        nrf nrfVar = this.b;
        switch (b) {
            case 0:
                nrfVar.z0((String) obj);
                return;
            case 1:
                nrfVar.u0 = (TL_wallet.walletTransaction) obj;
                return;
            case 2:
                nrfVar.u0 = (TL_wallet.walletTransaction) obj;
                return;
            default:
                nrfVar.u0 = (TL_wallet.walletTransaction) obj;
                return;
        }
    }
}

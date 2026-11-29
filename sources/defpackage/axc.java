package defpackage;

import org.telegram.tgnet.tl.TL_wallet;
public final class axc implements rfc {
    public final byte a;
    public final jxc b;

    public axc(jxc jxcVar, byte b) {
        this.a = b;
        this.b = jxcVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        jxc jxcVar = this.b;
        switch (b) {
            case 0:
                jxcVar.r0((String) obj);
                return;
            case 1:
                jxcVar.r0 = (TL_wallet.walletTransaction) obj;
                return;
            case 2:
                jxcVar.r0 = (TL_wallet.walletTransaction) obj;
                return;
            default:
                jxcVar.r0 = (TL_wallet.walletTransaction) obj;
                return;
        }
    }
}

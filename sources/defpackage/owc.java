package defpackage;

import org.telegram.tgnet.tl.TL_wallet;
public final class owc implements gfc {
    public final byte a;
    public final zwc b;

    public owc(zwc zwcVar, byte b) {
        this.a = b;
        this.b = zwcVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        zwc zwcVar = this.b;
        switch (b) {
            case 0:
                zwcVar.p0((String) obj);
                return;
            case 1:
                zwcVar.r0 = (TL_wallet.walletTransaction) obj;
                return;
            case 2:
                zwcVar.r0 = (TL_wallet.walletTransaction) obj;
                return;
            default:
                zwcVar.r0 = (TL_wallet.walletTransaction) obj;
                return;
        }
    }
}

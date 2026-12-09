package defpackage;

import org.telegram.tgnet.tl.TL_wallet;
public final class uac extends TL_wallet.walletTransaction {
    public final TL_wallet.walletTransaction a;

    public uac(TL_wallet.walletTransaction wallettransaction) {
        this.a = wallettransaction;
    }
}

package defpackage;

import org.telegram.tgnet.tl.TL_wallet;
public final class oac extends TL_wallet.walletTransaction {
    public final TL_wallet.walletTransaction a;

    public oac(TL_wallet.walletTransaction wallettransaction) {
        this.a = wallettransaction;
    }
}

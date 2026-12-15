package defpackage;

import org.telegram.tgnet.tl.TL_wallet;
public final class pcc extends TL_wallet.walletTransactionPeerAddress {
    public pcc(String str) {
        this.address = str;
    }
}

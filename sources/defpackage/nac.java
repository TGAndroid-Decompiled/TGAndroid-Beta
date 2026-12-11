package defpackage;

import org.telegram.tgnet.tl.TL_wallet;
public final class nac extends TL_wallet.walletTransactionPeerAddress {
    public nac(String str) {
        this.address = str;
    }
}

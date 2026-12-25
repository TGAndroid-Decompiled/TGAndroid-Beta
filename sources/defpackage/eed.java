package defpackage;

import org.telegram.tlgen.TLMethod_wallet_sendTransfer;
import org.telegram.ui.Wallet.WalletEngine2;
public final class eed implements Runnable {
    public final byte a;
    public final WalletEngine2 b;
    public final vwc c;
    public final TLMethod_wallet_sendTransfer d;
    public final String e;

    public eed(WalletEngine2 walletEngine2, vwc vwcVar, TLMethod_wallet_sendTransfer tLMethod_wallet_sendTransfer, String str, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = vwcVar;
        this.d = tLMethod_wallet_sendTransfer;
        this.e = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.e;
        TLMethod_wallet_sendTransfer tLMethod_wallet_sendTransfer = this.d;
        vwc vwcVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$prepareTonConnectTransfer$4(vwcVar, tLMethod_wallet_sendTransfer, str);
                return;
            case 1:
                walletEngine2.lambda$prepareTonConnectTransferPair$7(vwcVar, tLMethod_wallet_sendTransfer, str);
                return;
            default:
                walletEngine2.lambda$prepareSendNFT$28(vwcVar, tLMethod_wallet_sendTransfer, str);
                return;
        }
    }
}

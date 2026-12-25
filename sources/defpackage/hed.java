package defpackage;

import org.telegram.ui.Wallet.WalletEngine2;
public final class hed implements Runnable {
    public final byte a;
    public final WalletEngine2 b;
    public final vwc c;

    public hed(WalletEngine2 walletEngine2, vwc vwcVar, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = vwcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vwc vwcVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$emulateRotateKey$33(vwcVar);
                return;
            case 1:
                walletEngine2.lambda$prepareSendNFT$27(vwcVar);
                return;
            default:
                walletEngine2.lambda$balance$17(vwcVar);
                return;
        }
    }
}

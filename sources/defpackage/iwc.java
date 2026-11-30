package defpackage;

import org.telegram.ui.Wallet.WalletEngine2;
public final class iwc implements Runnable {
    public final byte a;
    public final WalletEngine2 b;
    public final ggc c;

    public iwc(WalletEngine2 walletEngine2, ggc ggcVar, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = ggcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ggc ggcVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$emulateRotateKey$33(ggcVar);
                return;
            case 1:
                walletEngine2.lambda$prepareSendNFT$27(ggcVar);
                return;
            default:
                walletEngine2.lambda$balance$17(ggcVar);
                return;
        }
    }
}

package defpackage;

import org.telegram.ui.Wallet.WalletEngine2;
public final class ivc implements Runnable {
    public final byte a;
    public final WalletEngine2 b;
    public final kfc c;

    public ivc(WalletEngine2 walletEngine2, kfc kfcVar, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = kfcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kfc kfcVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$emulateRotateKey$33(kfcVar);
                return;
            case 1:
                walletEngine2.lambda$prepareSendNFT$27(kfcVar);
                return;
            default:
                walletEngine2.lambda$balance$17(kfcVar);
                return;
        }
    }
}

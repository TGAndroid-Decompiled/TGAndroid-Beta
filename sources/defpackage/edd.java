package defpackage;

import org.telegram.ui.Wallet.WalletEngine2;
public final class edd implements Runnable {
    public final byte a;
    public final WalletEngine2 b;
    public final rvc c;

    public edd(WalletEngine2 walletEngine2, rvc rvcVar, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = rvcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rvc rvcVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$emulateRotateKey$33(rvcVar);
                return;
            case 1:
                walletEngine2.lambda$prepareSendNFT$27(rvcVar);
                return;
            default:
                walletEngine2.lambda$balance$17(rvcVar);
                return;
        }
    }
}

package defpackage;

import org.telegram.ui.Wallet.WalletEngine2;
public final class lpf implements Runnable {
    public final byte a;
    public final WalletEngine2 b;
    public final w7f c;

    public lpf(WalletEngine2 walletEngine2, w7f w7fVar, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = w7fVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        w7f w7fVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$emulateRotateKey$33(w7fVar);
                return;
            case 1:
                walletEngine2.lambda$prepareSendNFT$27(w7fVar);
                return;
            default:
                walletEngine2.lambda$balance$17(w7fVar);
                return;
        }
    }
}

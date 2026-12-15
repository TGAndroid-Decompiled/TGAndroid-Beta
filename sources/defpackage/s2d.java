package defpackage;

import org.telegram.ui.Wallet.WalletEngine2;
public final class s2d implements Runnable {
    public final byte a;
    public final WalletEngine2 b;
    public final qmc c;

    public s2d(WalletEngine2 walletEngine2, qmc qmcVar, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = qmcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qmc qmcVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$emulateRotateKey$33(qmcVar);
                return;
            case 1:
                walletEngine2.lambda$prepareSendNFT$27(qmcVar);
                return;
            default:
                walletEngine2.lambda$balance$17(qmcVar);
                return;
        }
    }
}

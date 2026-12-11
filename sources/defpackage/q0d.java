package defpackage;

import org.telegram.ui.Wallet.WalletEngine2;
public final class q0d implements Runnable {
    public final byte a;
    public final WalletEngine2 b;
    public final qkc c;

    public q0d(WalletEngine2 walletEngine2, qkc qkcVar, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = qkcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qkc qkcVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$emulateRotateKey$33(qkcVar);
                return;
            case 1:
                walletEngine2.lambda$prepareSendNFT$27(qkcVar);
                return;
            default:
                walletEngine2.lambda$balance$17(qkcVar);
                return;
        }
    }
}

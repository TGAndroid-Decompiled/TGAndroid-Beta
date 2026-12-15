package defpackage;

import org.telegram.ui.Wallet.WalletEngine2;
public final class u2d implements Runnable {
    public final byte a;
    public final WalletEngine2 b;
    public final smc c;

    public u2d(WalletEngine2 walletEngine2, smc smcVar, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = smcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        smc smcVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$emulateRotateKey$33(smcVar);
                return;
            case 1:
                walletEngine2.lambda$prepareSendNFT$27(smcVar);
                return;
            default:
                walletEngine2.lambda$balance$17(smcVar);
                return;
        }
    }
}

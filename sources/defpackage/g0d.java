package defpackage;

import org.telegram.ui.Wallet.WalletEngine2;
public final class g0d implements Runnable {
    public final byte a;
    public final WalletEngine2 b;
    public final fkc c;

    public g0d(WalletEngine2 walletEngine2, fkc fkcVar, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = fkcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fkc fkcVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$emulateRotateKey$33(fkcVar);
                return;
            case 1:
                walletEngine2.lambda$prepareSendNFT$27(fkcVar);
                return;
            default:
                walletEngine2.lambda$balance$17(fkcVar);
                return;
        }
    }
}

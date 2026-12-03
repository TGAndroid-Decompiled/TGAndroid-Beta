package defpackage;

import org.telegram.ui.Wallet.WalletEngine2;
public final class iyc implements Runnable {
    public final byte a;
    public final WalletEngine2 b;
    public final iic c;

    public iyc(WalletEngine2 walletEngine2, iic iicVar, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = iicVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        iic iicVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$emulateRotateKey$33(iicVar);
                return;
            case 1:
                walletEngine2.lambda$prepareSendNFT$27(iicVar);
                return;
            default:
                walletEngine2.lambda$balance$17(iicVar);
                return;
        }
    }
}

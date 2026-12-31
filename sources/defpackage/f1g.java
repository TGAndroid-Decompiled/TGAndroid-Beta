package defpackage;

import org.telegram.ui.Wallet.WalletEngine2;
public final class f1g implements Runnable {
    public final byte a;
    public final WalletEngine2 b;
    public final rjf c;

    public f1g(WalletEngine2 walletEngine2, rjf rjfVar, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = rjfVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rjf rjfVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$emulateRotateKey$33(rjfVar);
                return;
            case 1:
                walletEngine2.lambda$prepareSendNFT$27(rjfVar);
                return;
            default:
                walletEngine2.lambda$balance$17(rjfVar);
                return;
        }
    }
}

package defpackage;

import org.telegram.ui.Wallet.WalletEngine2;
public final class jyc implements Runnable {
    public final byte a;
    public final WalletEngine2 b;
    public final jic c;

    public jyc(WalletEngine2 walletEngine2, jic jicVar, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = jicVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jic jicVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$emulateRotateKey$33(jicVar);
                return;
            case 1:
                walletEngine2.lambda$prepareSendNFT$27(jicVar);
                return;
            default:
                walletEngine2.lambda$balance$17(jicVar);
                return;
        }
    }
}

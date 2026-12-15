package defpackage;

import org.telegram.ui.Wallet.WalletEngine2;
public final class j2d implements Runnable {
    public final byte a;
    public final WalletEngine2 b;
    public final jmc c;

    public j2d(WalletEngine2 walletEngine2, jmc jmcVar, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = jmcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jmc jmcVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$emulateRotateKey$33(jmcVar);
                return;
            case 1:
                walletEngine2.lambda$prepareSendNFT$27(jmcVar);
                return;
            default:
                walletEngine2.lambda$balance$17(jmcVar);
                return;
        }
    }
}

package defpackage;

import org.telegram.ui.Wallet.WalletEngine2;
public final class mxc implements Runnable {
    public final byte a;
    public final WalletEngine2 b;
    public final lhc c;

    public mxc(WalletEngine2 walletEngine2, lhc lhcVar, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = lhcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lhc lhcVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$emulateRotateKey$33(lhcVar);
                return;
            case 1:
                walletEngine2.lambda$prepareSendNFT$27(lhcVar);
                return;
            default:
                walletEngine2.lambda$balance$17(lhcVar);
                return;
        }
    }
}

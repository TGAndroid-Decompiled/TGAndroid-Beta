package defpackage;

import org.telegram.ui.Wallet.WalletEngine2;
public final class nxc implements Runnable {
    public final byte a;
    public final WalletEngine2 b;
    public final ohc c;

    public nxc(WalletEngine2 walletEngine2, ohc ohcVar, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = ohcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ohc ohcVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$emulateRotateKey$33(ohcVar);
                return;
            case 1:
                walletEngine2.lambda$prepareSendNFT$27(ohcVar);
                return;
            default:
                walletEngine2.lambda$balance$17(ohcVar);
                return;
        }
    }
}

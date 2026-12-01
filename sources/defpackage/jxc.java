package defpackage;

import org.telegram.ui.Wallet.WalletEngine2;
public final class jxc implements Runnable {
    public final byte a;
    public final WalletEngine2 b;
    public final ihc c;

    public jxc(WalletEngine2 walletEngine2, ihc ihcVar, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = ihcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ihc ihcVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$emulateRotateKey$33(ihcVar);
                return;
            case 1:
                walletEngine2.lambda$prepareSendNFT$27(ihcVar);
                return;
            default:
                walletEngine2.lambda$balance$17(ihcVar);
                return;
        }
    }
}

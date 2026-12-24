package defpackage;

import org.telegram.ui.Wallet.WalletEngine2;
public final class c6d implements Runnable {
    public final byte a;
    public final WalletEngine2 b;
    public final vpc c;

    public c6d(WalletEngine2 walletEngine2, vpc vpcVar, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = vpcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vpc vpcVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$emulateRotateKey$33(vpcVar);
                return;
            case 1:
                walletEngine2.lambda$prepareSendNFT$27(vpcVar);
                return;
            default:
                walletEngine2.lambda$balance$17(vpcVar);
                return;
        }
    }
}

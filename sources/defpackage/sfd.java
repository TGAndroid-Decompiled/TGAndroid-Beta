package defpackage;

import org.telegram.ui.Wallet.WalletEngine2;
public final class sfd implements Runnable {
    public final byte a;
    public final WalletEngine2 b;
    public final dyc c;

    public sfd(WalletEngine2 walletEngine2, dyc dycVar, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = dycVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dyc dycVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$emulateRotateKey$33(dycVar);
                return;
            case 1:
                walletEngine2.lambda$prepareSendNFT$27(dycVar);
                return;
            default:
                walletEngine2.lambda$balance$17(dycVar);
                return;
        }
    }
}

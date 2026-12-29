package defpackage;

import org.telegram.ui.Wallet.WalletEngine2;
public final class ctf implements Runnable {
    public final byte a;
    public final WalletEngine2 b;
    public final nbf c;
    public final bfe d;
    public final String e;

    public ctf(WalletEngine2 walletEngine2, nbf nbfVar, bfe bfeVar, String str, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = nbfVar;
        this.d = bfeVar;
        this.e = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.e;
        bfe bfeVar = this.d;
        nbf nbfVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$prepareTonConnectTransfer$4(nbfVar, bfeVar, str);
                return;
            case 1:
                walletEngine2.lambda$prepareTonConnectTransferPair$7(nbfVar, bfeVar, str);
                return;
            default:
                walletEngine2.lambda$prepareSendNFT$28(nbfVar, bfeVar, str);
                return;
        }
    }
}

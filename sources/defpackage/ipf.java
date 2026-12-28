package defpackage;

import org.telegram.ui.Wallet.WalletEngine2;
public final class ipf implements Runnable {
    public final byte a;
    public final WalletEngine2 b;
    public final w7f c;
    public final fce d;
    public final String e;

    public ipf(WalletEngine2 walletEngine2, w7f w7fVar, fce fceVar, String str, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = w7fVar;
        this.d = fceVar;
        this.e = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.e;
        fce fceVar = this.d;
        w7f w7fVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$prepareTonConnectTransfer$4(w7fVar, fceVar, str);
                return;
            case 1:
                walletEngine2.lambda$prepareTonConnectTransferPair$7(w7fVar, fceVar, str);
                return;
            default:
                walletEngine2.lambda$prepareSendNFT$28(w7fVar, fceVar, str);
                return;
        }
    }
}

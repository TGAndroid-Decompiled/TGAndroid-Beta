package defpackage;

import org.telegram.ui.Wallet.WalletEngine2;
public final class cze implements Runnable {
    public final byte a = 0;
    public final WalletEngine2 b;
    public final qhe c;
    public final String d;

    public cze(WalletEngine2 walletEngine2, qhe qheVar, String str) {
        this.b = walletEngine2;
        this.c = qheVar;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        qhe qheVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$getTransactionByHash$42(str, qheVar);
                return;
            default:
                walletEngine2.lambda$previewSignMessage$10(qheVar, str);
                return;
        }
    }

    public cze(WalletEngine2 walletEngine2, String str, qhe qheVar) {
        this.b = walletEngine2;
        this.d = str;
        this.c = qheVar;
    }
}

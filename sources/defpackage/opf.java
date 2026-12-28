package defpackage;

import org.telegram.ui.Wallet.WalletEngine2;
public final class opf implements Runnable {
    public final byte a = 1;
    public final WalletEngine2 b;
    public final d8f c;
    public final String d;

    public opf(WalletEngine2 walletEngine2, d8f d8fVar, String str) {
        this.b = walletEngine2;
        this.c = d8fVar;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        d8f d8fVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$getTransactionByHash$42(str, d8fVar);
                return;
            default:
                walletEngine2.lambda$previewSignMessage$10(d8fVar, str);
                return;
        }
    }

    public opf(WalletEngine2 walletEngine2, String str, d8f d8fVar) {
        this.b = walletEngine2;
        this.d = str;
        this.c = d8fVar;
    }
}

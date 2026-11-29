package defpackage;

import org.telegram.ui.Wallet.WalletEngine2;
public final class lvc implements Runnable {
    public final byte a = 0;
    public final WalletEngine2 b;
    public final rfc c;
    public final String d;

    public lvc(WalletEngine2 walletEngine2, rfc rfcVar, String str) {
        this.b = walletEngine2;
        this.c = rfcVar;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        rfc rfcVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$getTransactionByHash$42(str, rfcVar);
                return;
            default:
                walletEngine2.lambda$previewSignMessage$10(rfcVar, str);
                return;
        }
    }

    public lvc(WalletEngine2 walletEngine2, String str, rfc rfcVar) {
        this.b = walletEngine2;
        this.d = str;
        this.c = rfcVar;
    }
}

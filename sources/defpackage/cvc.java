package defpackage;

import org.telegram.ui.Wallet.WalletEngine2;
public final class cvc implements Runnable {
    public final byte a = 1;
    public final WalletEngine2 b;
    public final gfc c;
    public final String d;

    public cvc(WalletEngine2 walletEngine2, gfc gfcVar, String str) {
        this.b = walletEngine2;
        this.c = gfcVar;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        gfc gfcVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$getTransactionByHash$42(str, gfcVar);
                return;
            default:
                walletEngine2.lambda$previewSignMessage$10(gfcVar, str);
                return;
        }
    }

    public cvc(WalletEngine2 walletEngine2, String str, gfc gfcVar) {
        this.b = walletEngine2;
        this.d = str;
        this.c = gfcVar;
    }
}

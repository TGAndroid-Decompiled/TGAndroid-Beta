package defpackage;

import org.telegram.ui.Wallet.WalletEngine2;
public final class t0d implements Runnable {
    public final byte a = 0;
    public final WalletEngine2 b;
    public final xkc c;
    public final String d;

    public t0d(WalletEngine2 walletEngine2, xkc xkcVar, String str) {
        this.b = walletEngine2;
        this.c = xkcVar;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        xkc xkcVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$getTransactionByHash$42(str, xkcVar);
                return;
            default:
                walletEngine2.lambda$previewSignMessage$10(xkcVar, str);
                return;
        }
    }

    public t0d(WalletEngine2 walletEngine2, String str, xkc xkcVar) {
        this.b = walletEngine2;
        this.d = str;
        this.c = xkcVar;
    }
}

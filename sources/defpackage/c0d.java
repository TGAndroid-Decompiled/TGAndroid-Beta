package defpackage;

import org.telegram.ui.Wallet.WalletEngine2;
public final class c0d implements Runnable {
    public final byte a = 1;
    public final WalletEngine2 b;
    public final fkc c;
    public final String d;

    public c0d(WalletEngine2 walletEngine2, fkc fkcVar, String str) {
        this.b = walletEngine2;
        this.c = fkcVar;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        fkc fkcVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$getTransactionByHash$42(str, fkcVar);
                return;
            default:
                walletEngine2.lambda$previewSignMessage$10(fkcVar, str);
                return;
        }
    }

    public c0d(WalletEngine2 walletEngine2, String str, fkc fkcVar) {
        this.b = walletEngine2;
        this.d = str;
        this.c = fkcVar;
    }
}

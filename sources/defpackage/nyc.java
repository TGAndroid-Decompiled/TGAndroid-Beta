package defpackage;

import org.telegram.ui.Wallet.WalletEngine2;
public final class nyc implements Runnable {
    public final byte a = 0;
    public final WalletEngine2 b;
    public final qic c;
    public final String d;

    public nyc(WalletEngine2 walletEngine2, qic qicVar, String str) {
        this.b = walletEngine2;
        this.c = qicVar;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        qic qicVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$getTransactionByHash$42(str, qicVar);
                return;
            default:
                walletEngine2.lambda$previewSignMessage$10(qicVar, str);
                return;
        }
    }

    public nyc(WalletEngine2 walletEngine2, String str, qic qicVar) {
        this.b = walletEngine2;
        this.d = str;
        this.c = qicVar;
    }
}

package defpackage;

import org.telegram.ui.Wallet.WalletEngine2;
public final class hdd implements Runnable {
    public final byte a = 0;
    public final WalletEngine2 b;
    public final yvc c;
    public final String d;

    public hdd(WalletEngine2 walletEngine2, yvc yvcVar, String str) {
        this.b = walletEngine2;
        this.c = yvcVar;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        yvc yvcVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$getTransactionByHash$42(str, yvcVar);
                return;
            default:
                walletEngine2.lambda$previewSignMessage$10(yvcVar, str);
                return;
        }
    }

    public hdd(WalletEngine2 walletEngine2, String str, yvc yvcVar) {
        this.b = walletEngine2;
        this.d = str;
        this.c = yvcVar;
    }
}

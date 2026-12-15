package defpackage;

import org.telegram.ui.Wallet.WalletEngine2;
public final class m2d implements Runnable {
    public final byte a = 0;
    public final WalletEngine2 b;
    public final qmc c;
    public final String d;

    public m2d(WalletEngine2 walletEngine2, qmc qmcVar, String str) {
        this.b = walletEngine2;
        this.c = qmcVar;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        qmc qmcVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$getTransactionByHash$42(str, qmcVar);
                return;
            default:
                walletEngine2.lambda$previewSignMessage$10(qmcVar, str);
                return;
        }
    }

    public m2d(WalletEngine2 walletEngine2, String str, qmc qmcVar) {
        this.b = walletEngine2;
        this.d = str;
        this.c = qmcVar;
    }
}

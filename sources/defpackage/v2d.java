package defpackage;

import org.telegram.ui.Wallet.WalletEngine2;
public final class v2d implements Runnable {
    public final byte a = 0;
    public final WalletEngine2 b;
    public final xmc c;
    public final String d;

    public v2d(WalletEngine2 walletEngine2, xmc xmcVar, String str) {
        this.b = walletEngine2;
        this.c = xmcVar;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        xmc xmcVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$getTransactionByHash$42(str, xmcVar);
                return;
            default:
                walletEngine2.lambda$previewSignMessage$10(xmcVar, str);
                return;
        }
    }

    public v2d(WalletEngine2 walletEngine2, String str, xmc xmcVar) {
        this.b = walletEngine2;
        this.d = str;
        this.c = xmcVar;
    }
}

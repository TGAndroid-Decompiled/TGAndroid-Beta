package defpackage;

import org.telegram.ui.Wallet.WalletEngine2;
public final class mwc implements Runnable {
    public final byte a = 0;
    public final WalletEngine2 b;
    public final ngc c;
    public final String d;

    public mwc(WalletEngine2 walletEngine2, ngc ngcVar, String str) {
        this.b = walletEngine2;
        this.c = ngcVar;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        ngc ngcVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$getTransactionByHash$42(str, ngcVar);
                return;
            default:
                walletEngine2.lambda$previewSignMessage$10(ngcVar, str);
                return;
        }
    }

    public mwc(WalletEngine2 walletEngine2, String str, ngc ngcVar) {
        this.b = walletEngine2;
        this.d = str;
        this.c = ngcVar;
    }
}

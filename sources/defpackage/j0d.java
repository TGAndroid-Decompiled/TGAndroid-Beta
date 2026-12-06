package defpackage;

import org.telegram.ui.Wallet.WalletEngine2;
public final class j0d implements Runnable {
    public final byte a = 0;
    public final WalletEngine2 b;
    public final mkc c;
    public final String d;

    public j0d(WalletEngine2 walletEngine2, mkc mkcVar, String str) {
        this.b = walletEngine2;
        this.c = mkcVar;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        mkc mkcVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$getTransactionByHash$42(str, mkcVar);
                return;
            default:
                walletEngine2.lambda$previewSignMessage$10(mkcVar, str);
                return;
        }
    }

    public j0d(WalletEngine2 walletEngine2, String str, mkc mkcVar) {
        this.b = walletEngine2;
        this.d = str;
        this.c = mkcVar;
    }
}

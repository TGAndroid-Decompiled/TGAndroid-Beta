package defpackage;

import org.telegram.ui.Wallet.WalletEngine2;
public final class c1d implements Runnable {
    public final byte a = 1;
    public final WalletEngine2 b;
    public final glc c;
    public final String d;

    public c1d(WalletEngine2 walletEngine2, glc glcVar, String str) {
        this.b = walletEngine2;
        this.c = glcVar;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        glc glcVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$getTransactionByHash$42(str, glcVar);
                return;
            default:
                walletEngine2.lambda$previewSignMessage$10(glcVar, str);
                return;
        }
    }

    public c1d(WalletEngine2 walletEngine2, String str, glc glcVar) {
        this.b = walletEngine2;
        this.d = str;
        this.c = glcVar;
    }
}

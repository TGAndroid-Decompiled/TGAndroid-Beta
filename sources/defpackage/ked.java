package defpackage;

import org.telegram.ui.Wallet.WalletEngine2;
public final class ked implements Runnable {
    public final byte a = 1;
    public final WalletEngine2 b;
    public final cxc c;
    public final String d;

    public ked(WalletEngine2 walletEngine2, cxc cxcVar, String str) {
        this.b = walletEngine2;
        this.c = cxcVar;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        cxc cxcVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$getTransactionByHash$42(str, cxcVar);
                return;
            default:
                walletEngine2.lambda$previewSignMessage$10(cxcVar, str);
                return;
        }
    }

    public ked(WalletEngine2 walletEngine2, String str, cxc cxcVar) {
        this.b = walletEngine2;
        this.d = str;
        this.c = cxcVar;
    }
}

package defpackage;

import org.telegram.ui.Wallet.WalletEngine2;
public final class nxc implements Runnable {
    public final byte a = 0;
    public final WalletEngine2 b;
    public final phc c;
    public final String d;

    public nxc(WalletEngine2 walletEngine2, phc phcVar, String str) {
        this.b = walletEngine2;
        this.c = phcVar;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        phc phcVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$getTransactionByHash$42(str, phcVar);
                return;
            default:
                walletEngine2.lambda$previewSignMessage$10(phcVar, str);
                return;
        }
    }

    public nxc(WalletEngine2 walletEngine2, String str, phc phcVar) {
        this.b = walletEngine2;
        this.d = str;
        this.c = phcVar;
    }
}

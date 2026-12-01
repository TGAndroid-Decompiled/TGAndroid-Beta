package defpackage;

import org.telegram.ui.Wallet.WalletEngine2;
public final class qxc implements Runnable {
    public final byte a = 0;
    public final WalletEngine2 b;
    public final shc c;
    public final String d;

    public qxc(WalletEngine2 walletEngine2, shc shcVar, String str) {
        this.b = walletEngine2;
        this.c = shcVar;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        shc shcVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$getTransactionByHash$42(str, shcVar);
                return;
            default:
                walletEngine2.lambda$previewSignMessage$10(shcVar, str);
                return;
        }
    }

    public qxc(WalletEngine2 walletEngine2, String str, shc shcVar) {
        this.b = walletEngine2;
        this.d = str;
        this.c = shcVar;
    }
}

package defpackage;

import org.telegram.ui.Wallet.WalletEngine2;
public final class rxc implements Runnable {
    public final byte a = 0;
    public final WalletEngine2 b;
    public final vhc c;
    public final String d;

    public rxc(WalletEngine2 walletEngine2, vhc vhcVar, String str) {
        this.b = walletEngine2;
        this.c = vhcVar;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        vhc vhcVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$getTransactionByHash$42(str, vhcVar);
                return;
            default:
                walletEngine2.lambda$previewSignMessage$10(vhcVar, str);
                return;
        }
    }

    public rxc(WalletEngine2 walletEngine2, String str, vhc vhcVar) {
        this.b = walletEngine2;
        this.d = str;
        this.c = vhcVar;
    }
}

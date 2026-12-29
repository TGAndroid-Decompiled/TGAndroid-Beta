package defpackage;

import org.telegram.ui.Wallet.WalletEngine2;
public final class itf implements Runnable {
    public final byte a = 0;
    public final WalletEngine2 b;
    public final ubf c;
    public final String d;

    public itf(WalletEngine2 walletEngine2, ubf ubfVar, String str) {
        this.b = walletEngine2;
        this.c = ubfVar;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        ubf ubfVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$getTransactionByHash$42(str, ubfVar);
                return;
            default:
                walletEngine2.lambda$previewSignMessage$10(ubfVar, str);
                return;
        }
    }

    public itf(WalletEngine2 walletEngine2, String str, ubf ubfVar) {
        this.b = walletEngine2;
        this.d = str;
        this.c = ubfVar;
    }
}

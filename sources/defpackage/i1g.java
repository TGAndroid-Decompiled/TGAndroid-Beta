package defpackage;

import org.telegram.ui.Wallet.WalletEngine2;
public final class i1g implements Runnable {
    public final byte a = 0;
    public final WalletEngine2 b;
    public final yjf c;
    public final String d;

    public i1g(WalletEngine2 walletEngine2, yjf yjfVar, String str) {
        this.b = walletEngine2;
        this.c = yjfVar;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        yjf yjfVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$getTransactionByHash$42(str, yjfVar);
                return;
            default:
                walletEngine2.lambda$previewSignMessage$10(yjfVar, str);
                return;
        }
    }

    public i1g(WalletEngine2 walletEngine2, String str, yjf yjfVar) {
        this.b = walletEngine2;
        this.d = str;
        this.c = yjfVar;
    }
}

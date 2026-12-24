package defpackage;

import org.telegram.ui.Wallet.WalletEngine2;
public final class f6d implements Runnable {
    public final byte a = 1;
    public final WalletEngine2 b;
    public final cqc c;
    public final String d;

    public f6d(WalletEngine2 walletEngine2, cqc cqcVar, String str) {
        this.b = walletEngine2;
        this.c = cqcVar;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        cqc cqcVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$getTransactionByHash$42(str, cqcVar);
                return;
            default:
                walletEngine2.lambda$previewSignMessage$10(cqcVar, str);
                return;
        }
    }

    public f6d(WalletEngine2 walletEngine2, String str, cqc cqcVar) {
        this.b = walletEngine2;
        this.d = str;
        this.c = cqcVar;
    }
}

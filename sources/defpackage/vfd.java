package defpackage;

import org.telegram.ui.Wallet.WalletEngine2;
public final class vfd implements Runnable {
    public final byte a = 0;
    public final WalletEngine2 b;
    public final kyc c;
    public final String d;

    public vfd(WalletEngine2 walletEngine2, kyc kycVar, String str) {
        this.b = walletEngine2;
        this.c = kycVar;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        kyc kycVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$getTransactionByHash$42(str, kycVar);
                return;
            default:
                walletEngine2.lambda$previewSignMessage$10(kycVar, str);
                return;
        }
    }

    public vfd(WalletEngine2 walletEngine2, String str, kyc kycVar) {
        this.b = walletEngine2;
        this.d = str;
        this.c = kycVar;
    }
}

package defpackage;

import org.telegram.ui.Wallet.WalletEngine2;
public final class myc implements Runnable {
    public final byte a = 0;
    public final WalletEngine2 b;
    public final pic c;
    public final String d;

    public myc(WalletEngine2 walletEngine2, pic picVar, String str) {
        this.b = walletEngine2;
        this.c = picVar;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        pic picVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$getTransactionByHash$42(str, picVar);
                return;
            default:
                walletEngine2.lambda$previewSignMessage$10(picVar, str);
                return;
        }
    }

    public myc(WalletEngine2 walletEngine2, String str, pic picVar) {
        this.b = walletEngine2;
        this.d = str;
        this.c = picVar;
    }
}

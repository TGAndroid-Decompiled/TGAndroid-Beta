package defpackage;

import org.telegram.ui.Wallet.WalletEngine2;
public final class a3d implements Runnable {
    public final byte a = 1;
    public final WalletEngine2 b;
    public final cnc c;
    public final String d;

    public a3d(WalletEngine2 walletEngine2, cnc cncVar, String str) {
        this.b = walletEngine2;
        this.c = cncVar;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        cnc cncVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$getTransactionByHash$42(str, cncVar);
                return;
            default:
                walletEngine2.lambda$previewSignMessage$10(cncVar, str);
                return;
        }
    }

    public a3d(WalletEngine2 walletEngine2, String str, cnc cncVar) {
        this.b = walletEngine2;
        this.d = str;
        this.c = cncVar;
    }
}

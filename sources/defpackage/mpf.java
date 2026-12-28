package defpackage;

import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.WalletEngine2;
public final class mpf implements Runnable {
    public final byte a;
    public final WalletEngine2 b;
    public final w7f c;
    public final TL_wallet.walletTransaction d;
    public final String e;

    public mpf(WalletEngine2 walletEngine2, w7f w7fVar, TL_wallet.walletTransaction wallettransaction, String str, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = w7fVar;
        this.d = wallettransaction;
        this.e = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.e;
        TL_wallet.walletTransaction wallettransaction = this.d;
        w7f w7fVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$emulateRotateKey$32(w7fVar, wallettransaction, str);
                return;
            default:
                walletEngine2.lambda$previewTonConnect$1(w7fVar, wallettransaction, str);
                return;
        }
    }
}

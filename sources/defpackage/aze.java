package defpackage;

import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.WalletEngine2;
public final class aze implements Runnable {
    public final byte a;
    public final WalletEngine2 b;
    public final jhe c;
    public final TL_wallet.walletTransaction d;
    public final String e;

    public aze(WalletEngine2 walletEngine2, jhe jheVar, TL_wallet.walletTransaction wallettransaction, String str, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = jheVar;
        this.d = wallettransaction;
        this.e = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.e;
        TL_wallet.walletTransaction wallettransaction = this.d;
        jhe jheVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$emulateRotateKey$32(jheVar, wallettransaction, str);
                return;
            default:
                walletEngine2.lambda$previewTonConnect$1(jheVar, wallettransaction, str);
                return;
        }
    }
}

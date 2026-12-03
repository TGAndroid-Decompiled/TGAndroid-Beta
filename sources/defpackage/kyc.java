package defpackage;

import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.WalletEngine2;
public final class kyc implements Runnable {
    public final byte a;
    public final WalletEngine2 b;
    public final jic c;
    public final TL_wallet.walletTransaction d;
    public final String e;

    public kyc(WalletEngine2 walletEngine2, jic jicVar, TL_wallet.walletTransaction wallettransaction, String str, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = jicVar;
        this.d = wallettransaction;
        this.e = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.e;
        TL_wallet.walletTransaction wallettransaction = this.d;
        jic jicVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$emulateRotateKey$32(jicVar, wallettransaction, str);
                return;
            default:
                walletEngine2.lambda$previewTonConnect$1(jicVar, wallettransaction, str);
                return;
        }
    }
}

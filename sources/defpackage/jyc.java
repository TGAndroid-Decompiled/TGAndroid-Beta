package defpackage;

import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.WalletEngine2;
public final class jyc implements Runnable {
    public final byte a;
    public final WalletEngine2 b;
    public final iic c;
    public final TL_wallet.walletTransaction d;
    public final String e;

    public jyc(WalletEngine2 walletEngine2, iic iicVar, TL_wallet.walletTransaction wallettransaction, String str, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = iicVar;
        this.d = wallettransaction;
        this.e = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.e;
        TL_wallet.walletTransaction wallettransaction = this.d;
        iic iicVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$emulateRotateKey$32(iicVar, wallettransaction, str);
                return;
            default:
                walletEngine2.lambda$previewTonConnect$1(iicVar, wallettransaction, str);
                return;
        }
    }
}

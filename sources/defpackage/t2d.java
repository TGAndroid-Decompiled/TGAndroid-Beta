package defpackage;

import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.WalletEngine2;
public final class t2d implements Runnable {
    public final byte a;
    public final WalletEngine2 b;
    public final qmc c;
    public final TL_wallet.walletTransaction d;
    public final String e;

    public t2d(WalletEngine2 walletEngine2, qmc qmcVar, TL_wallet.walletTransaction wallettransaction, String str, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = qmcVar;
        this.d = wallettransaction;
        this.e = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.e;
        TL_wallet.walletTransaction wallettransaction = this.d;
        qmc qmcVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$emulateRotateKey$32(qmcVar, wallettransaction, str);
                return;
            default:
                walletEngine2.lambda$previewTonConnect$1(qmcVar, wallettransaction, str);
                return;
        }
    }
}

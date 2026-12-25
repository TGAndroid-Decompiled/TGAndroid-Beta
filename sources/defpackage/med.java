package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.Wallet.WalletEngine2;
public final class med implements Runnable {
    public final byte a;
    public final AtomicBoolean b;
    public final vwc c;

    public med(AtomicBoolean atomicBoolean, vwc vwcVar, byte b) {
        this.a = b;
        this.b = atomicBoolean;
        this.c = vwcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vwc vwcVar = this.c;
        AtomicBoolean atomicBoolean = this.b;
        switch (b) {
            case 0:
                WalletEngine2.lambda$emulateSend$20(atomicBoolean, vwcVar);
                return;
            case 1:
                WalletEngine2.lambda$emulateSendNFT$24(atomicBoolean, vwcVar);
                return;
            default:
                WalletEngine2.lambda$emulateSendNFT$25(atomicBoolean, vwcVar);
                return;
        }
    }
}

package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.Wallet.WalletEngine2;
public final class owc implements Runnable {
    public final byte a;
    public final AtomicBoolean b;
    public final ggc c;

    public owc(AtomicBoolean atomicBoolean, ggc ggcVar, byte b) {
        this.a = b;
        this.b = atomicBoolean;
        this.c = ggcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ggc ggcVar = this.c;
        AtomicBoolean atomicBoolean = this.b;
        switch (b) {
            case 0:
                WalletEngine2.lambda$emulateSend$20(atomicBoolean, ggcVar);
                return;
            case 1:
                WalletEngine2.lambda$emulateSendNFT$24(atomicBoolean, ggcVar);
                return;
            default:
                WalletEngine2.lambda$emulateSendNFT$25(atomicBoolean, ggcVar);
                return;
        }
    }
}

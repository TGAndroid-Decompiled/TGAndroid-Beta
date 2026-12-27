package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.Wallet.WalletEngine2;
public final class eze implements Runnable {
    public final byte a;
    public final AtomicBoolean b;
    public final jhe c;

    public eze(AtomicBoolean atomicBoolean, jhe jheVar, byte b) {
        this.a = b;
        this.b = atomicBoolean;
        this.c = jheVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jhe jheVar = this.c;
        AtomicBoolean atomicBoolean = this.b;
        switch (b) {
            case 0:
                WalletEngine2.lambda$emulateSend$20(atomicBoolean, jheVar);
                return;
            case 1:
                WalletEngine2.lambda$emulateSendNFT$24(atomicBoolean, jheVar);
                return;
            default:
                WalletEngine2.lambda$emulateSendNFT$25(atomicBoolean, jheVar);
                return;
        }
    }
}

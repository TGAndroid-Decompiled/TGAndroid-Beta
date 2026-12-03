package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.Wallet.WalletEngine2;
public final class pyc implements Runnable {
    public final byte a;
    public final AtomicBoolean b;
    public final jic c;

    public pyc(AtomicBoolean atomicBoolean, jic jicVar, byte b) {
        this.a = b;
        this.b = atomicBoolean;
        this.c = jicVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jic jicVar = this.c;
        AtomicBoolean atomicBoolean = this.b;
        switch (b) {
            case 0:
                WalletEngine2.lambda$emulateSend$20(atomicBoolean, jicVar);
                return;
            case 1:
                WalletEngine2.lambda$emulateSendNFT$24(atomicBoolean, jicVar);
                return;
            default:
                WalletEngine2.lambda$emulateSendNFT$25(atomicBoolean, jicVar);
                return;
        }
    }
}

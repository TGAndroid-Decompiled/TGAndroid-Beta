package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.Wallet.WalletEngine2;
public final class qpf implements Runnable {
    public final byte a;
    public final AtomicBoolean b;
    public final w7f c;

    public qpf(AtomicBoolean atomicBoolean, w7f w7fVar, byte b) {
        this.a = b;
        this.b = atomicBoolean;
        this.c = w7fVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        w7f w7fVar = this.c;
        AtomicBoolean atomicBoolean = this.b;
        switch (b) {
            case 0:
                WalletEngine2.lambda$emulateSend$20(atomicBoolean, w7fVar);
                return;
            case 1:
                WalletEngine2.lambda$emulateSendNFT$24(atomicBoolean, w7fVar);
                return;
            default:
                WalletEngine2.lambda$emulateSendNFT$25(atomicBoolean, w7fVar);
                return;
        }
    }
}

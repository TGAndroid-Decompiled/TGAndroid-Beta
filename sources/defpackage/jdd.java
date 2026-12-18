package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.Wallet.WalletEngine2;
public final class jdd implements Runnable {
    public final byte a;
    public final AtomicBoolean b;
    public final rvc c;

    public jdd(AtomicBoolean atomicBoolean, rvc rvcVar, byte b) {
        this.a = b;
        this.b = atomicBoolean;
        this.c = rvcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rvc rvcVar = this.c;
        AtomicBoolean atomicBoolean = this.b;
        switch (b) {
            case 0:
                WalletEngine2.lambda$emulateSend$20(atomicBoolean, rvcVar);
                return;
            case 1:
                WalletEngine2.lambda$emulateSendNFT$24(atomicBoolean, rvcVar);
                return;
            default:
                WalletEngine2.lambda$emulateSendNFT$25(atomicBoolean, rvcVar);
                return;
        }
    }
}

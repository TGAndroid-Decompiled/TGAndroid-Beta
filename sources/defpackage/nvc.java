package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.Wallet.WalletEngine2;
public final class nvc implements Runnable {
    public final byte a;
    public final AtomicBoolean b;
    public final kfc c;

    public nvc(AtomicBoolean atomicBoolean, kfc kfcVar, byte b) {
        this.a = b;
        this.b = atomicBoolean;
        this.c = kfcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kfc kfcVar = this.c;
        AtomicBoolean atomicBoolean = this.b;
        switch (b) {
            case 0:
                WalletEngine2.lambda$emulateSend$20(atomicBoolean, kfcVar);
                return;
            case 1:
                WalletEngine2.lambda$emulateSendNFT$24(atomicBoolean, kfcVar);
                return;
            default:
                WalletEngine2.lambda$emulateSendNFT$25(atomicBoolean, kfcVar);
                return;
        }
    }
}

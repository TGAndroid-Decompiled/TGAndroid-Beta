package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.Wallet.WalletEngine2;
public final class pxc implements Runnable {
    public final byte a;
    public final AtomicBoolean b;
    public final ihc c;

    public pxc(AtomicBoolean atomicBoolean, ihc ihcVar, byte b) {
        this.a = b;
        this.b = atomicBoolean;
        this.c = ihcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ihc ihcVar = this.c;
        AtomicBoolean atomicBoolean = this.b;
        switch (b) {
            case 0:
                WalletEngine2.lambda$emulateSend$20(atomicBoolean, ihcVar);
                return;
            case 1:
                WalletEngine2.lambda$emulateSendNFT$24(atomicBoolean, ihcVar);
                return;
            default:
                WalletEngine2.lambda$emulateSendNFT$25(atomicBoolean, ihcVar);
                return;
        }
    }
}

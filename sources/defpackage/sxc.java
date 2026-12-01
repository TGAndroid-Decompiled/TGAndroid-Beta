package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.Wallet.WalletEngine2;
public final class sxc implements Runnable {
    public final byte a;
    public final AtomicBoolean b;
    public final lhc c;

    public sxc(AtomicBoolean atomicBoolean, lhc lhcVar, byte b) {
        this.a = b;
        this.b = atomicBoolean;
        this.c = lhcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lhc lhcVar = this.c;
        AtomicBoolean atomicBoolean = this.b;
        switch (b) {
            case 0:
                WalletEngine2.lambda$emulateSend$20(atomicBoolean, lhcVar);
                return;
            case 1:
                WalletEngine2.lambda$emulateSendNFT$24(atomicBoolean, lhcVar);
                return;
            default:
                WalletEngine2.lambda$emulateSendNFT$25(atomicBoolean, lhcVar);
                return;
        }
    }
}

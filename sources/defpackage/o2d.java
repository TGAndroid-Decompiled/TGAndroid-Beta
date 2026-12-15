package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.Wallet.WalletEngine2;
public final class o2d implements Runnable {
    public final byte a;
    public final AtomicBoolean b;
    public final jmc c;

    public o2d(AtomicBoolean atomicBoolean, jmc jmcVar, byte b) {
        this.a = b;
        this.b = atomicBoolean;
        this.c = jmcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jmc jmcVar = this.c;
        AtomicBoolean atomicBoolean = this.b;
        switch (b) {
            case 0:
                WalletEngine2.lambda$emulateSend$20(atomicBoolean, jmcVar);
                return;
            case 1:
                WalletEngine2.lambda$emulateSendNFT$24(atomicBoolean, jmcVar);
                return;
            default:
                WalletEngine2.lambda$emulateSendNFT$25(atomicBoolean, jmcVar);
                return;
        }
    }
}

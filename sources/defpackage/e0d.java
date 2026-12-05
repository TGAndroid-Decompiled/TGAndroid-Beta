package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.Wallet.WalletEngine2;
public final class e0d implements Runnable {
    public final byte a;
    public final AtomicBoolean b;
    public final yjc c;

    public e0d(AtomicBoolean atomicBoolean, yjc yjcVar, byte b) {
        this.a = b;
        this.b = atomicBoolean;
        this.c = yjcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yjc yjcVar = this.c;
        AtomicBoolean atomicBoolean = this.b;
        switch (b) {
            case 0:
                WalletEngine2.lambda$emulateSend$20(atomicBoolean, yjcVar);
                return;
            case 1:
                WalletEngine2.lambda$emulateSendNFT$24(atomicBoolean, yjcVar);
                return;
            default:
                WalletEngine2.lambda$emulateSendNFT$25(atomicBoolean, yjcVar);
                return;
        }
    }
}

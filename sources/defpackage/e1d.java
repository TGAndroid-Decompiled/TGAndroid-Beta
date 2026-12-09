package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.Wallet.WalletEngine2;
public final class e1d implements Runnable {
    public final byte a;
    public final AtomicBoolean b;
    public final zkc c;

    public e1d(AtomicBoolean atomicBoolean, zkc zkcVar, byte b) {
        this.a = b;
        this.b = atomicBoolean;
        this.c = zkcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zkc zkcVar = this.c;
        AtomicBoolean atomicBoolean = this.b;
        switch (b) {
            case 0:
                WalletEngine2.lambda$emulateSend$20(atomicBoolean, zkcVar);
                return;
            case 1:
                WalletEngine2.lambda$emulateSendNFT$24(atomicBoolean, zkcVar);
                return;
            default:
                WalletEngine2.lambda$emulateSendNFT$25(atomicBoolean, zkcVar);
                return;
        }
    }
}

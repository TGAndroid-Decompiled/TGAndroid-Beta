package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.Wallet.WalletEngine2;
public final class oyc implements Runnable {
    public final byte a;
    public final AtomicBoolean b;
    public final iic c;

    public oyc(AtomicBoolean atomicBoolean, iic iicVar, byte b) {
        this.a = b;
        this.b = atomicBoolean;
        this.c = iicVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        iic iicVar = this.c;
        AtomicBoolean atomicBoolean = this.b;
        switch (b) {
            case 0:
                WalletEngine2.lambda$emulateSend$20(atomicBoolean, iicVar);
                return;
            case 1:
                WalletEngine2.lambda$emulateSendNFT$24(atomicBoolean, iicVar);
                return;
            default:
                WalletEngine2.lambda$emulateSendNFT$25(atomicBoolean, iicVar);
                return;
        }
    }
}

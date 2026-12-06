package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.Wallet.WalletEngine2;
public final class l0d implements Runnable {
    public final byte a;
    public final AtomicBoolean b;
    public final fkc c;

    public l0d(AtomicBoolean atomicBoolean, fkc fkcVar, byte b) {
        this.a = b;
        this.b = atomicBoolean;
        this.c = fkcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fkc fkcVar = this.c;
        AtomicBoolean atomicBoolean = this.b;
        switch (b) {
            case 0:
                WalletEngine2.lambda$emulateSend$20(atomicBoolean, fkcVar);
                return;
            case 1:
                WalletEngine2.lambda$emulateSendNFT$24(atomicBoolean, fkcVar);
                return;
            default:
                WalletEngine2.lambda$emulateSendNFT$25(atomicBoolean, fkcVar);
                return;
        }
    }
}

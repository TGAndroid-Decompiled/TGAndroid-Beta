package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.Wallet.WalletEngine2;
public final class k1g implements Runnable {
    public final byte a;
    public final AtomicBoolean b;
    public final rjf c;

    public k1g(AtomicBoolean atomicBoolean, rjf rjfVar, byte b) {
        this.a = b;
        this.b = atomicBoolean;
        this.c = rjfVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rjf rjfVar = this.c;
        AtomicBoolean atomicBoolean = this.b;
        switch (b) {
            case 0:
                WalletEngine2.lambda$emulateSend$20(atomicBoolean, rjfVar);
                return;
            case 1:
                WalletEngine2.lambda$emulateSendNFT$24(atomicBoolean, rjfVar);
                return;
            default:
                WalletEngine2.lambda$emulateSendNFT$25(atomicBoolean, rjfVar);
                return;
        }
    }
}

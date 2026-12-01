package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.Wallet.WalletEngine2;
public final class txc implements Runnable {
    public final byte a;
    public final AtomicBoolean b;
    public final ohc c;

    public txc(AtomicBoolean atomicBoolean, ohc ohcVar, byte b) {
        this.a = b;
        this.b = atomicBoolean;
        this.c = ohcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ohc ohcVar = this.c;
        AtomicBoolean atomicBoolean = this.b;
        switch (b) {
            case 0:
                WalletEngine2.lambda$emulateSend$20(atomicBoolean, ohcVar);
                return;
            case 1:
                WalletEngine2.lambda$emulateSendNFT$24(atomicBoolean, ohcVar);
                return;
            default:
                WalletEngine2.lambda$emulateSendNFT$25(atomicBoolean, ohcVar);
                return;
        }
    }
}

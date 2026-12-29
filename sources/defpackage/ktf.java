package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.Wallet.WalletEngine2;
public final class ktf implements Runnable {
    public final byte a;
    public final AtomicBoolean b;
    public final nbf c;

    public ktf(AtomicBoolean atomicBoolean, nbf nbfVar, byte b) {
        this.a = b;
        this.b = atomicBoolean;
        this.c = nbfVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nbf nbfVar = this.c;
        AtomicBoolean atomicBoolean = this.b;
        switch (b) {
            case 0:
                WalletEngine2.lambda$emulateSend$20(atomicBoolean, nbfVar);
                return;
            case 1:
                WalletEngine2.lambda$emulateSendNFT$24(atomicBoolean, nbfVar);
                return;
            default:
                WalletEngine2.lambda$emulateSendNFT$25(atomicBoolean, nbfVar);
                return;
        }
    }
}

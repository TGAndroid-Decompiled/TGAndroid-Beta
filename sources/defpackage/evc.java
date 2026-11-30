package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.Wallet.WalletEngine2;
public final class evc implements Runnable {
    public final byte a;
    public final AtomicBoolean b;
    public final zec c;

    public evc(AtomicBoolean atomicBoolean, zec zecVar, byte b) {
        this.a = b;
        this.b = atomicBoolean;
        this.c = zecVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zec zecVar = this.c;
        AtomicBoolean atomicBoolean = this.b;
        switch (b) {
            case 0:
                WalletEngine2.lambda$emulateSend$20(atomicBoolean, zecVar);
                return;
            case 1:
                WalletEngine2.lambda$emulateSendNFT$24(atomicBoolean, zecVar);
                return;
            default:
                WalletEngine2.lambda$emulateSendNFT$25(atomicBoolean, zecVar);
                return;
        }
    }
}

package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.Wallet.WalletEngine2;
public final class v0d implements Runnable {
    public final byte a;
    public final AtomicBoolean b;
    public final qkc c;

    public v0d(AtomicBoolean atomicBoolean, qkc qkcVar, byte b) {
        this.a = b;
        this.b = atomicBoolean;
        this.c = qkcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qkc qkcVar = this.c;
        AtomicBoolean atomicBoolean = this.b;
        switch (b) {
            case 0:
                WalletEngine2.lambda$emulateSend$20(atomicBoolean, qkcVar);
                return;
            case 1:
                WalletEngine2.lambda$emulateSendNFT$24(atomicBoolean, qkcVar);
                return;
            default:
                WalletEngine2.lambda$emulateSendNFT$25(atomicBoolean, qkcVar);
                return;
        }
    }
}

package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.Wallet.WalletEngine2;
public final class h6d implements Runnable {
    public final byte a;
    public final AtomicBoolean b;
    public final vpc c;

    public h6d(AtomicBoolean atomicBoolean, vpc vpcVar, byte b) {
        this.a = b;
        this.b = atomicBoolean;
        this.c = vpcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vpc vpcVar = this.c;
        AtomicBoolean atomicBoolean = this.b;
        switch (b) {
            case 0:
                WalletEngine2.lambda$emulateSend$20(atomicBoolean, vpcVar);
                return;
            case 1:
                WalletEngine2.lambda$emulateSendNFT$24(atomicBoolean, vpcVar);
                return;
            default:
                WalletEngine2.lambda$emulateSendNFT$25(atomicBoolean, vpcVar);
                return;
        }
    }
}

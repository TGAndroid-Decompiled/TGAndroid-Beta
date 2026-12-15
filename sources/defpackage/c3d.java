package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.Wallet.WalletEngine2;
public final class c3d implements Runnable {
    public final byte a;
    public final AtomicBoolean b;
    public final vmc c;

    public c3d(AtomicBoolean atomicBoolean, vmc vmcVar, byte b) {
        this.a = b;
        this.b = atomicBoolean;
        this.c = vmcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vmc vmcVar = this.c;
        AtomicBoolean atomicBoolean = this.b;
        switch (b) {
            case 0:
                WalletEngine2.lambda$emulateSend$20(atomicBoolean, vmcVar);
                return;
            case 1:
                WalletEngine2.lambda$emulateSendNFT$24(atomicBoolean, vmcVar);
                return;
            default:
                WalletEngine2.lambda$emulateSendNFT$25(atomicBoolean, vmcVar);
                return;
        }
    }
}

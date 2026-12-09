package defpackage;

import org.telegram.messenger.voip.OpusDred;
import org.telegram.tgnet.ConnectionsManager;
public final class jv2 implements Runnable {
    public final byte a;
    public final Runnable b;

    public jv2(Runnable runnable, byte b) {
        this.a = b;
        this.b = runnable;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Runnable runnable = this.b;
        switch (b) {
            case 0:
                ConnectionsManager.lambda$cancelRequest$9(runnable);
                return;
            case 1:
                runnable.run();
                return;
            case 2:
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 3:
                OpusDred.lambda$whenReadyForGroupCall$2(runnable);
                return;
            case 4:
                bm.r(runnable);
                bm.f3(runnable);
                return;
            case 5:
                bm.r(runnable);
                bm.f3(runnable);
                return;
            default:
                bm.r(runnable);
                bm.f3(runnable);
                return;
        }
    }
}

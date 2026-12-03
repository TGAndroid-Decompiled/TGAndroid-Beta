package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class ui3 implements Runnable {
    public final byte a;
    public final sl3 b;
    public final TLRPC.TL_attachMenuBot c;
    public final LaunchActivity d;

    public ui3(sl3 sl3Var, TLRPC.TL_attachMenuBot tL_attachMenuBot, LaunchActivity launchActivity, byte b) {
        this.a = b;
        this.b = sl3Var;
        this.c = tL_attachMenuBot;
        this.d = launchActivity;
    }

    @Override
    public final void run() {
        byte b = this.a;
        LaunchActivity launchActivity = this.d;
        TLRPC.TL_attachMenuBot tL_attachMenuBot = this.c;
        sl3 sl3Var = this.b;
        switch (b) {
            case 0:
                sl3Var.d4(tL_attachMenuBot, launchActivity);
                return;
            default:
                sl3Var.b4(tL_attachMenuBot, launchActivity);
                return;
        }
    }
}

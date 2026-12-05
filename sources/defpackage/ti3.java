package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class ti3 implements Runnable {
    public final byte a;
    public final rl3 b;
    public final TLRPC.TL_attachMenuBot c;
    public final LaunchActivity d;

    public ti3(rl3 rl3Var, TLRPC.TL_attachMenuBot tL_attachMenuBot, LaunchActivity launchActivity, byte b) {
        this.a = b;
        this.b = rl3Var;
        this.c = tL_attachMenuBot;
        this.d = launchActivity;
    }

    @Override
    public final void run() {
        byte b = this.a;
        LaunchActivity launchActivity = this.d;
        TLRPC.TL_attachMenuBot tL_attachMenuBot = this.c;
        rl3 rl3Var = this.b;
        switch (b) {
            case 0:
                rl3Var.d4(tL_attachMenuBot, launchActivity);
                return;
            default:
                rl3Var.b4(tL_attachMenuBot, launchActivity);
                return;
        }
    }
}

package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class ei3 implements Runnable {
    public final byte a;
    public final bl3 b;
    public final TLRPC.TL_attachMenuBot c;
    public final LaunchActivity d;

    public ei3(bl3 bl3Var, TLRPC.TL_attachMenuBot tL_attachMenuBot, LaunchActivity launchActivity, byte b) {
        this.a = b;
        this.b = bl3Var;
        this.c = tL_attachMenuBot;
        this.d = launchActivity;
    }

    @Override
    public final void run() {
        byte b = this.a;
        LaunchActivity launchActivity = this.d;
        TLRPC.TL_attachMenuBot tL_attachMenuBot = this.c;
        bl3 bl3Var = this.b;
        switch (b) {
            case 0:
                bl3Var.d4(tL_attachMenuBot, launchActivity);
                return;
            default:
                bl3Var.b4(tL_attachMenuBot, launchActivity);
                return;
        }
    }
}

package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class kn3 implements Runnable {
    public final byte a;
    public final gq3 b;
    public final TLRPC.TL_attachMenuBot c;
    public final LaunchActivity d;

    public kn3(gq3 gq3Var, TLRPC.TL_attachMenuBot tL_attachMenuBot, LaunchActivity launchActivity, byte b) {
        this.a = b;
        this.b = gq3Var;
        this.c = tL_attachMenuBot;
        this.d = launchActivity;
    }

    @Override
    public final void run() {
        byte b = this.a;
        LaunchActivity launchActivity = this.d;
        TLRPC.TL_attachMenuBot tL_attachMenuBot = this.c;
        gq3 gq3Var = this.b;
        switch (b) {
            case 0:
                gq3Var.l4(tL_attachMenuBot, launchActivity);
                return;
            default:
                gq3Var.j4(tL_attachMenuBot, launchActivity);
                return;
        }
    }
}

package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class hh3 implements Runnable {
    public final byte a;
    public final gk3 b;
    public final TLRPC.TL_attachMenuBot c;
    public final LaunchActivity d;

    public hh3(gk3 gk3Var, TLRPC.TL_attachMenuBot tL_attachMenuBot, LaunchActivity launchActivity, byte b) {
        this.a = b;
        this.b = gk3Var;
        this.c = tL_attachMenuBot;
        this.d = launchActivity;
    }

    @Override
    public final void run() {
        byte b = this.a;
        LaunchActivity launchActivity = this.d;
        TLRPC.TL_attachMenuBot tL_attachMenuBot = this.c;
        gk3 gk3Var = this.b;
        switch (b) {
            case 0:
                gk3Var.c4(tL_attachMenuBot, launchActivity);
                return;
            default:
                gk3Var.a4(tL_attachMenuBot, launchActivity);
                return;
        }
    }
}

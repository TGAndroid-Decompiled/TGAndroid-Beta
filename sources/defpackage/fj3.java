package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class fj3 implements Runnable {
    public final byte a;
    public final bm3 b;
    public final TLRPC.TL_attachMenuBot c;
    public final LaunchActivity d;

    public fj3(bm3 bm3Var, TLRPC.TL_attachMenuBot tL_attachMenuBot, LaunchActivity launchActivity, byte b) {
        this.a = b;
        this.b = bm3Var;
        this.c = tL_attachMenuBot;
        this.d = launchActivity;
    }

    @Override
    public final void run() {
        byte b = this.a;
        LaunchActivity launchActivity = this.d;
        TLRPC.TL_attachMenuBot tL_attachMenuBot = this.c;
        bm3 bm3Var = this.b;
        switch (b) {
            case 0:
                bm3Var.d4(tL_attachMenuBot, launchActivity);
                return;
            default:
                bm3Var.b4(tL_attachMenuBot, launchActivity);
                return;
        }
    }
}

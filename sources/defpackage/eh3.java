package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class eh3 implements Runnable {
    public final byte a;
    public final dk3 b;
    public final TLRPC.TL_attachMenuBot c;
    public final LaunchActivity d;

    public eh3(dk3 dk3Var, TLRPC.TL_attachMenuBot tL_attachMenuBot, LaunchActivity launchActivity, byte b) {
        this.a = b;
        this.b = dk3Var;
        this.c = tL_attachMenuBot;
        this.d = launchActivity;
    }

    @Override
    public final void run() {
        byte b = this.a;
        LaunchActivity launchActivity = this.d;
        TLRPC.TL_attachMenuBot tL_attachMenuBot = this.c;
        dk3 dk3Var = this.b;
        switch (b) {
            case 0:
                dk3Var.c4(tL_attachMenuBot, launchActivity);
                return;
            default:
                dk3Var.a4(tL_attachMenuBot, launchActivity);
                return;
        }
    }
}

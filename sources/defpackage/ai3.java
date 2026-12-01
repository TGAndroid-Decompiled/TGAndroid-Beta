package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class ai3 implements Runnable {
    public final byte a;
    public final yk3 b;
    public final TLRPC.TL_attachMenuBot c;
    public final LaunchActivity d;

    public ai3(yk3 yk3Var, TLRPC.TL_attachMenuBot tL_attachMenuBot, LaunchActivity launchActivity, byte b) {
        this.a = b;
        this.b = yk3Var;
        this.c = tL_attachMenuBot;
        this.d = launchActivity;
    }

    @Override
    public final void run() {
        byte b = this.a;
        LaunchActivity launchActivity = this.d;
        TLRPC.TL_attachMenuBot tL_attachMenuBot = this.c;
        yk3 yk3Var = this.b;
        switch (b) {
            case 0:
                yk3Var.c4(tL_attachMenuBot, launchActivity);
                return;
            default:
                yk3Var.a4(tL_attachMenuBot, launchActivity);
                return;
        }
    }
}

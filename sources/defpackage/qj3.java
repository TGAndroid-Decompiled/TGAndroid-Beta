package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class qj3 implements Runnable {
    public final byte a;
    public final om3 b;
    public final TLRPC.TL_attachMenuBot c;
    public final LaunchActivity d;

    public qj3(om3 om3Var, TLRPC.TL_attachMenuBot tL_attachMenuBot, LaunchActivity launchActivity, byte b) {
        this.a = b;
        this.b = om3Var;
        this.c = tL_attachMenuBot;
        this.d = launchActivity;
    }

    @Override
    public final void run() {
        byte b = this.a;
        LaunchActivity launchActivity = this.d;
        TLRPC.TL_attachMenuBot tL_attachMenuBot = this.c;
        om3 om3Var = this.b;
        switch (b) {
            case 0:
                om3Var.e4(tL_attachMenuBot, launchActivity);
                return;
            default:
                om3Var.c4(tL_attachMenuBot, launchActivity);
                return;
        }
    }
}

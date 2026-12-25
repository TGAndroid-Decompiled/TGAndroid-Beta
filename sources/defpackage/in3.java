package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class in3 implements Runnable {
    public final byte a;
    public final eq3 b;
    public final TLRPC.TL_attachMenuBot c;
    public final LaunchActivity d;

    public in3(eq3 eq3Var, TLRPC.TL_attachMenuBot tL_attachMenuBot, LaunchActivity launchActivity, byte b) {
        this.a = b;
        this.b = eq3Var;
        this.c = tL_attachMenuBot;
        this.d = launchActivity;
    }

    @Override
    public final void run() {
        byte b = this.a;
        LaunchActivity launchActivity = this.d;
        TLRPC.TL_attachMenuBot tL_attachMenuBot = this.c;
        eq3 eq3Var = this.b;
        switch (b) {
            case 0:
                eq3Var.l4(tL_attachMenuBot, launchActivity);
                return;
            default:
                eq3Var.j4(tL_attachMenuBot, launchActivity);
                return;
        }
    }
}

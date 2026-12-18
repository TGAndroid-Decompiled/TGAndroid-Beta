package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class fm3 implements Runnable {
    public final byte a;
    public final bp3 b;
    public final TLRPC.TL_attachMenuBot c;
    public final LaunchActivity d;

    public fm3(bp3 bp3Var, TLRPC.TL_attachMenuBot tL_attachMenuBot, LaunchActivity launchActivity, byte b) {
        this.a = b;
        this.b = bp3Var;
        this.c = tL_attachMenuBot;
        this.d = launchActivity;
    }

    @Override
    public final void run() {
        byte b = this.a;
        LaunchActivity launchActivity = this.d;
        TLRPC.TL_attachMenuBot tL_attachMenuBot = this.c;
        bp3 bp3Var = this.b;
        switch (b) {
            case 0:
                bp3Var.l4(tL_attachMenuBot, launchActivity);
                return;
            default:
                bp3Var.j4(tL_attachMenuBot, launchActivity);
                return;
        }
    }
}

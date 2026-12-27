package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class dn3 implements Runnable {
    public final byte a;
    public final zp3 b;
    public final TLRPC.TL_attachMenuBot c;
    public final LaunchActivity d;

    public dn3(zp3 zp3Var, TLRPC.TL_attachMenuBot tL_attachMenuBot, LaunchActivity launchActivity, byte b) {
        this.a = b;
        this.b = zp3Var;
        this.c = tL_attachMenuBot;
        this.d = launchActivity;
    }

    @Override
    public final void run() {
        byte b = this.a;
        LaunchActivity launchActivity = this.d;
        TLRPC.TL_attachMenuBot tL_attachMenuBot = this.c;
        zp3 zp3Var = this.b;
        switch (b) {
            case 0:
                zp3Var.l4(tL_attachMenuBot, launchActivity);
                return;
            default:
                zp3Var.j4(tL_attachMenuBot, launchActivity);
                return;
        }
    }
}

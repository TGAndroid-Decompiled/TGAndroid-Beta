package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class qj3 implements Runnable {
    public final byte a;
    public final nm3 b;
    public final TLRPC.TL_attachMenuBot c;
    public final LaunchActivity d;

    public qj3(nm3 nm3Var, TLRPC.TL_attachMenuBot tL_attachMenuBot, LaunchActivity launchActivity, byte b) {
        this.a = b;
        this.b = nm3Var;
        this.c = tL_attachMenuBot;
        this.d = launchActivity;
    }

    @Override
    public final void run() {
        byte b = this.a;
        LaunchActivity launchActivity = this.d;
        TLRPC.TL_attachMenuBot tL_attachMenuBot = this.c;
        nm3 nm3Var = this.b;
        switch (b) {
            case 0:
                nm3Var.e4(tL_attachMenuBot, launchActivity);
                return;
            default:
                nm3Var.c4(tL_attachMenuBot, launchActivity);
                return;
        }
    }
}

package defpackage;

import org.telegram.tgnet.TLRPC;
public final class fp1 implements Runnable {
    public final byte a = 1;
    public final ov1 b;
    public final TLRPC.TL_attachMenuBot c;
    public final TLRPC.TL_error d;
    public final TLRPC.User e;

    public fp1(ov1 ov1Var, TLRPC.TL_attachMenuBot tL_attachMenuBot, TLRPC.TL_error tL_error, TLRPC.User user) {
        this.b = ov1Var;
        this.c = tL_attachMenuBot;
        this.d = tL_error;
        this.e = user;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.User user = this.e;
        TLRPC.TL_error tL_error = this.d;
        TLRPC.TL_attachMenuBot tL_attachMenuBot = this.c;
        ov1 ov1Var = this.b;
        switch (b) {
            case 0:
                ov1Var.j9(tL_attachMenuBot, tL_error, user);
                return;
            default:
                ov1Var.h9(tL_attachMenuBot, tL_error, user);
                return;
        }
    }

    public fp1(ov1 ov1Var, TLRPC.TL_error tL_error, TLRPC.TL_attachMenuBot tL_attachMenuBot, TLRPC.User user) {
        this.b = ov1Var;
        this.d = tL_error;
        this.c = tL_attachMenuBot;
        this.e = user;
    }
}

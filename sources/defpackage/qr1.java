package defpackage;

import org.telegram.tgnet.TLRPC;
public final class qr1 implements Runnable {
    public final byte a = 1;
    public final wx1 b;
    public final TLRPC.TL_attachMenuBot c;
    public final TLRPC.TL_error d;
    public final TLRPC.User e;

    public qr1(wx1 wx1Var, TLRPC.TL_attachMenuBot tL_attachMenuBot, TLRPC.TL_error tL_error, TLRPC.User user) {
        this.b = wx1Var;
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
        wx1 wx1Var = this.b;
        switch (b) {
            case 0:
                wx1Var.s9(tL_attachMenuBot, tL_error, user);
                return;
            default:
                wx1Var.q9(tL_attachMenuBot, tL_error, user);
                return;
        }
    }

    public qr1(wx1 wx1Var, TLRPC.TL_error tL_error, TLRPC.TL_attachMenuBot tL_attachMenuBot, TLRPC.User user) {
        this.b = wx1Var;
        this.d = tL_error;
        this.c = tL_attachMenuBot;
        this.e = user;
    }
}

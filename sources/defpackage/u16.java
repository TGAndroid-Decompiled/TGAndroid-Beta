package defpackage;

import org.telegram.tgnet.TLRPC;
public final class u16 implements Runnable {
    public final byte a;
    public final z16 b;
    public final TLRPC.TL_chatInviteJoinResultWebView c;
    public final long d;

    public u16(z16 z16Var, TLRPC.TL_chatInviteJoinResultWebView tL_chatInviteJoinResultWebView, long j, byte b) {
        this.a = b;
        this.b = z16Var;
        this.c = tL_chatInviteJoinResultWebView;
        this.d = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_chatInviteJoinResultWebView tL_chatInviteJoinResultWebView = this.c;
        z16 z16Var = this.b;
        switch (b) {
            case 0:
                xi7.s1(z16Var.a).k4(tL_chatInviteJoinResultWebView.users, false);
                jr0.b(z16Var.a).c(this.d, tL_chatInviteJoinResultWebView.bot_id, tL_chatInviteJoinResultWebView.query_id, false);
                return;
            default:
                xi7.s1(z16Var.a).k4(tL_chatInviteJoinResultWebView.users, false);
                jr0.b(z16Var.a).c(this.d, tL_chatInviteJoinResultWebView.bot_id, tL_chatInviteJoinResultWebView.query_id, false);
                return;
        }
    }
}

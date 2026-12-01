package defpackage;

import org.telegram.tgnet.TLRPC;
public final class gz5 implements Runnable {
    public final byte a;
    public final lz5 b;
    public final TLRPC.TL_chatInviteJoinResultWebView c;
    public final long d;

    public gz5(lz5 lz5Var, TLRPC.TL_chatInviteJoinResultWebView tL_chatInviteJoinResultWebView, long j, byte b) {
        this.a = b;
        this.b = lz5Var;
        this.c = tL_chatInviteJoinResultWebView;
        this.d = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_chatInviteJoinResultWebView tL_chatInviteJoinResultWebView = this.c;
        lz5 lz5Var = this.b;
        switch (b) {
            case 0:
                fg7.s1(lz5Var.a).j4(tL_chatInviteJoinResultWebView.users, false);
                mq0.b(lz5Var.a).c(this.d, tL_chatInviteJoinResultWebView.bot_id, tL_chatInviteJoinResultWebView.query_id, false);
                return;
            default:
                fg7.s1(lz5Var.a).j4(tL_chatInviteJoinResultWebView.users, false);
                mq0.b(lz5Var.a).c(this.d, tL_chatInviteJoinResultWebView.bot_id, tL_chatInviteJoinResultWebView.query_id, false);
                return;
        }
    }
}

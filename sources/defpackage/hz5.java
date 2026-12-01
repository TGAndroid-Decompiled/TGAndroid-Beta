package defpackage;

import org.telegram.tgnet.TLRPC;
public final class hz5 implements Runnable {
    public final byte a;
    public final mz5 b;
    public final TLRPC.TL_chatInviteJoinResultWebView c;
    public final long d;

    public hz5(mz5 mz5Var, TLRPC.TL_chatInviteJoinResultWebView tL_chatInviteJoinResultWebView, long j, byte b) {
        this.a = b;
        this.b = mz5Var;
        this.c = tL_chatInviteJoinResultWebView;
        this.d = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_chatInviteJoinResultWebView tL_chatInviteJoinResultWebView = this.c;
        mz5 mz5Var = this.b;
        switch (b) {
            case 0:
                fg7.s1(mz5Var.a).j4(tL_chatInviteJoinResultWebView.users, false);
                mq0.b(mz5Var.a).c(this.d, tL_chatInviteJoinResultWebView.bot_id, tL_chatInviteJoinResultWebView.query_id, false);
                return;
            default:
                fg7.s1(mz5Var.a).j4(tL_chatInviteJoinResultWebView.users, false);
                mq0.b(mz5Var.a).c(this.d, tL_chatInviteJoinResultWebView.bot_id, tL_chatInviteJoinResultWebView.query_id, false);
                return;
        }
    }
}

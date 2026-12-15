package defpackage;

import org.telegram.tgnet.TLRPC;
public final class r26 implements Runnable {
    public final byte a;
    public final w26 b;
    public final TLRPC.TL_chatInviteJoinResultWebView c;
    public final long d;

    public r26(w26 w26Var, TLRPC.TL_chatInviteJoinResultWebView tL_chatInviteJoinResultWebView, long j, byte b) {
        this.a = b;
        this.b = w26Var;
        this.c = tL_chatInviteJoinResultWebView;
        this.d = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_chatInviteJoinResultWebView tL_chatInviteJoinResultWebView = this.c;
        w26 w26Var = this.b;
        switch (b) {
            case 0:
                mj7.s1(w26Var.a).k4(tL_chatInviteJoinResultWebView.users, false);
                kr0.b(w26Var.a).c(this.d, tL_chatInviteJoinResultWebView.bot_id, tL_chatInviteJoinResultWebView.query_id, false);
                return;
            default:
                mj7.s1(w26Var.a).k4(tL_chatInviteJoinResultWebView.users, false);
                kr0.b(w26Var.a).c(this.d, tL_chatInviteJoinResultWebView.bot_id, tL_chatInviteJoinResultWebView.query_id, false);
                return;
        }
    }
}

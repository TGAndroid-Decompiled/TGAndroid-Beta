package defpackage;

import org.telegram.tgnet.TLRPC;
public final class t26 implements Runnable {
    public final byte a;
    public final y26 b;
    public final TLRPC.TL_chatInviteJoinResultWebView c;
    public final long d;

    public t26(y26 y26Var, TLRPC.TL_chatInviteJoinResultWebView tL_chatInviteJoinResultWebView, long j, byte b) {
        this.a = b;
        this.b = y26Var;
        this.c = tL_chatInviteJoinResultWebView;
        this.d = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_chatInviteJoinResultWebView tL_chatInviteJoinResultWebView = this.c;
        y26 y26Var = this.b;
        switch (b) {
            case 0:
                oj7.s1(y26Var.a).k4(tL_chatInviteJoinResultWebView.users, false);
                kr0.b(y26Var.a).c(this.d, tL_chatInviteJoinResultWebView.bot_id, tL_chatInviteJoinResultWebView.query_id, false);
                return;
            default:
                oj7.s1(y26Var.a).k4(tL_chatInviteJoinResultWebView.users, false);
                kr0.b(y26Var.a).c(this.d, tL_chatInviteJoinResultWebView.bot_id, tL_chatInviteJoinResultWebView.query_id, false);
                return;
        }
    }
}

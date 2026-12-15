package defpackage;

import org.telegram.tgnet.TLRPC;
public final class q26 implements Runnable {
    public final byte a;
    public final v26 b;
    public final TLRPC.TL_chatInviteJoinResultWebView c;
    public final long d;

    public q26(v26 v26Var, TLRPC.TL_chatInviteJoinResultWebView tL_chatInviteJoinResultWebView, long j, byte b) {
        this.a = b;
        this.b = v26Var;
        this.c = tL_chatInviteJoinResultWebView;
        this.d = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_chatInviteJoinResultWebView tL_chatInviteJoinResultWebView = this.c;
        v26 v26Var = this.b;
        switch (b) {
            case 0:
                lj7.s1(v26Var.a).k4(tL_chatInviteJoinResultWebView.users, false);
                kr0.b(v26Var.a).c(this.d, tL_chatInviteJoinResultWebView.bot_id, tL_chatInviteJoinResultWebView.query_id, false);
                return;
            default:
                lj7.s1(v26Var.a).k4(tL_chatInviteJoinResultWebView.users, false);
                kr0.b(v26Var.a).c(this.d, tL_chatInviteJoinResultWebView.bot_id, tL_chatInviteJoinResultWebView.query_id, false);
                return;
        }
    }
}

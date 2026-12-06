package defpackage;

import org.telegram.tgnet.TLRPC;
public final class q06 implements Runnable {
    public final byte a;
    public final v06 b;
    public final TLRPC.TL_chatInviteJoinResultWebView c;
    public final long d;

    public q06(v06 v06Var, TLRPC.TL_chatInviteJoinResultWebView tL_chatInviteJoinResultWebView, long j, byte b) {
        this.a = b;
        this.b = v06Var;
        this.c = tL_chatInviteJoinResultWebView;
        this.d = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_chatInviteJoinResultWebView tL_chatInviteJoinResultWebView = this.c;
        v06 v06Var = this.b;
        switch (b) {
            case 0:
                qh7.s1(v06Var.a).k4(tL_chatInviteJoinResultWebView.users, false);
                er0.b(v06Var.a).c(this.d, tL_chatInviteJoinResultWebView.bot_id, tL_chatInviteJoinResultWebView.query_id, false);
                return;
            default:
                qh7.s1(v06Var.a).k4(tL_chatInviteJoinResultWebView.users, false);
                er0.b(v06Var.a).c(this.d, tL_chatInviteJoinResultWebView.bot_id, tL_chatInviteJoinResultWebView.query_id, false);
                return;
        }
    }
}

package defpackage;

import org.telegram.tgnet.TLRPC;
public final class l06 implements Runnable {
    public final byte a;
    public final q06 b;
    public final TLRPC.TL_chatInviteJoinResultWebView c;
    public final long d;

    public l06(q06 q06Var, TLRPC.TL_chatInviteJoinResultWebView tL_chatInviteJoinResultWebView, long j, byte b) {
        this.a = b;
        this.b = q06Var;
        this.c = tL_chatInviteJoinResultWebView;
        this.d = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_chatInviteJoinResultWebView tL_chatInviteJoinResultWebView = this.c;
        q06 q06Var = this.b;
        switch (b) {
            case 0:
                kh7.s1(q06Var.a).k4(tL_chatInviteJoinResultWebView.users, false);
                zq0.b(q06Var.a).c(this.d, tL_chatInviteJoinResultWebView.bot_id, tL_chatInviteJoinResultWebView.query_id, false);
                return;
            default:
                kh7.s1(q06Var.a).k4(tL_chatInviteJoinResultWebView.users, false);
                zq0.b(q06Var.a).c(this.d, tL_chatInviteJoinResultWebView.bot_id, tL_chatInviteJoinResultWebView.query_id, false);
                return;
        }
    }
}

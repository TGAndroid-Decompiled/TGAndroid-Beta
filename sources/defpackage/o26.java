package defpackage;

import org.telegram.tgnet.TLRPC;
public final class o26 implements Runnable {
    public final byte a;
    public final t26 b;
    public final TLRPC.TL_chatInviteJoinResultWebView c;
    public final long d;

    public o26(t26 t26Var, TLRPC.TL_chatInviteJoinResultWebView tL_chatInviteJoinResultWebView, long j, byte b) {
        this.a = b;
        this.b = t26Var;
        this.c = tL_chatInviteJoinResultWebView;
        this.d = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_chatInviteJoinResultWebView tL_chatInviteJoinResultWebView = this.c;
        t26 t26Var = this.b;
        switch (b) {
            case 0:
                ij7.s1(t26Var.a).k4(tL_chatInviteJoinResultWebView.users, false);
                kr0.b(t26Var.a).c(this.d, tL_chatInviteJoinResultWebView.bot_id, tL_chatInviteJoinResultWebView.query_id, false);
                return;
            default:
                ij7.s1(t26Var.a).k4(tL_chatInviteJoinResultWebView.users, false);
                kr0.b(t26Var.a).c(this.d, tL_chatInviteJoinResultWebView.bot_id, tL_chatInviteJoinResultWebView.query_id, false);
                return;
        }
    }
}

package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ay5 implements Runnable {
    public final byte a;
    public final fy5 b;
    public final TLRPC.TL_chatInviteJoinResultWebView c;
    public final long d;

    public ay5(fy5 fy5Var, TLRPC.TL_chatInviteJoinResultWebView tL_chatInviteJoinResultWebView, long j, byte b) {
        this.a = b;
        this.b = fy5Var;
        this.c = tL_chatInviteJoinResultWebView;
        this.d = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_chatInviteJoinResultWebView tL_chatInviteJoinResultWebView = this.c;
        fy5 fy5Var = this.b;
        switch (b) {
            case 0:
                ye7.t1(fy5Var.a).k4(tL_chatInviteJoinResultWebView.users, false);
                br0.b(fy5Var.a).c(this.d, tL_chatInviteJoinResultWebView.bot_id, tL_chatInviteJoinResultWebView.query_id, false);
                return;
            default:
                ye7.t1(fy5Var.a).k4(tL_chatInviteJoinResultWebView.users, false);
                br0.b(fy5Var.a).c(this.d, tL_chatInviteJoinResultWebView.bot_id, tL_chatInviteJoinResultWebView.query_id, false);
                return;
        }
    }
}

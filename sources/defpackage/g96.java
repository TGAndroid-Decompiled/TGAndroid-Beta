package defpackage;

import org.telegram.tgnet.TLRPC;
public final class g96 implements Runnable {
    public final byte a;
    public final l96 b;
    public final TLRPC.TL_chatInviteJoinResultWebView c;
    public final long d;

    public g96(l96 l96Var, TLRPC.TL_chatInviteJoinResultWebView tL_chatInviteJoinResultWebView, long j, byte b) {
        this.a = b;
        this.b = l96Var;
        this.c = tL_chatInviteJoinResultWebView;
        this.d = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_chatInviteJoinResultWebView tL_chatInviteJoinResultWebView = this.c;
        l96 l96Var = this.b;
        switch (b) {
            case 0:
                pq7.v1(l96Var.a).o4(tL_chatInviteJoinResultWebView.users, false);
                at0.b(l96Var.a).c(this.d, tL_chatInviteJoinResultWebView.bot_id, tL_chatInviteJoinResultWebView.query_id, false);
                return;
            default:
                pq7.v1(l96Var.a).o4(tL_chatInviteJoinResultWebView.users, false);
                at0.b(l96Var.a).c(this.d, tL_chatInviteJoinResultWebView.bot_id, tL_chatInviteJoinResultWebView.query_id, false);
                return;
        }
    }
}

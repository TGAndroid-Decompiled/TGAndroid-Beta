package defpackage;

import org.telegram.tgnet.TLRPC;
public final class d96 implements Runnable {
    public final byte a;
    public final i96 b;
    public final TLRPC.TL_chatInviteJoinResultWebView c;
    public final long d;

    public d96(i96 i96Var, TLRPC.TL_chatInviteJoinResultWebView tL_chatInviteJoinResultWebView, long j, byte b) {
        this.a = b;
        this.b = i96Var;
        this.c = tL_chatInviteJoinResultWebView;
        this.d = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_chatInviteJoinResultWebView tL_chatInviteJoinResultWebView = this.c;
        i96 i96Var = this.b;
        switch (b) {
            case 0:
                cq7.w1(i96Var.a).p4(tL_chatInviteJoinResultWebView.users, false);
                zs0.b(i96Var.a).c(this.d, tL_chatInviteJoinResultWebView.bot_id, tL_chatInviteJoinResultWebView.query_id, false);
                return;
            default:
                cq7.w1(i96Var.a).p4(tL_chatInviteJoinResultWebView.users, false);
                zs0.b(i96Var.a).c(this.d, tL_chatInviteJoinResultWebView.bot_id, tL_chatInviteJoinResultWebView.query_id, false);
                return;
        }
    }
}

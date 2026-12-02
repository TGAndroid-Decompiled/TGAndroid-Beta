package defpackage;

import org.telegram.tgnet.TLRPC;
public final class b06 implements Runnable {
    public final byte a;
    public final g06 b;
    public final TLRPC.TL_chatInviteJoinResultWebView c;
    public final long d;

    public b06(g06 g06Var, TLRPC.TL_chatInviteJoinResultWebView tL_chatInviteJoinResultWebView, long j, byte b) {
        this.a = b;
        this.b = g06Var;
        this.c = tL_chatInviteJoinResultWebView;
        this.d = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_chatInviteJoinResultWebView tL_chatInviteJoinResultWebView = this.c;
        g06 g06Var = this.b;
        switch (b) {
            case 0:
                zg7.s1(g06Var.a).i4(tL_chatInviteJoinResultWebView.users, false);
                yq0.b(g06Var.a).c(this.d, tL_chatInviteJoinResultWebView.bot_id, tL_chatInviteJoinResultWebView.query_id, false);
                return;
            default:
                zg7.s1(g06Var.a).i4(tL_chatInviteJoinResultWebView.users, false);
                yq0.b(g06Var.a).c(this.d, tL_chatInviteJoinResultWebView.bot_id, tL_chatInviteJoinResultWebView.query_id, false);
                return;
        }
    }
}

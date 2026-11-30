package defpackage;

import org.telegram.tgnet.TLRPC;
public final class iy5 implements Runnable {
    public final byte a;
    public final ny5 b;
    public final TLRPC.TL_chatInviteJoinResultWebView c;
    public final long d;

    public iy5(ny5 ny5Var, TLRPC.TL_chatInviteJoinResultWebView tL_chatInviteJoinResultWebView, long j, byte b) {
        this.a = b;
        this.b = ny5Var;
        this.c = tL_chatInviteJoinResultWebView;
        this.d = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_chatInviteJoinResultWebView tL_chatInviteJoinResultWebView = this.c;
        ny5 ny5Var = this.b;
        switch (b) {
            case 0:
                ef7.s1(ny5Var.a).j4(tL_chatInviteJoinResultWebView.users, false);
                bq0.b(ny5Var.a).c(this.d, tL_chatInviteJoinResultWebView.bot_id, tL_chatInviteJoinResultWebView.query_id, false);
                return;
            default:
                ef7.s1(ny5Var.a).j4(tL_chatInviteJoinResultWebView.users, false);
                bq0.b(ny5Var.a).c(this.d, tL_chatInviteJoinResultWebView.bot_id, tL_chatInviteJoinResultWebView.query_id, false);
                return;
        }
    }
}

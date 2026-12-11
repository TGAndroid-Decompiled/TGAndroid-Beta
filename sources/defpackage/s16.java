package defpackage;

import org.telegram.tgnet.TLRPC;
public final class s16 implements Runnable {
    public final byte a;
    public final x16 b;
    public final TLRPC.TL_chatInviteJoinResultWebView c;
    public final long d;

    public s16(x16 x16Var, TLRPC.TL_chatInviteJoinResultWebView tL_chatInviteJoinResultWebView, long j, byte b) {
        this.a = b;
        this.b = x16Var;
        this.c = tL_chatInviteJoinResultWebView;
        this.d = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_chatInviteJoinResultWebView tL_chatInviteJoinResultWebView = this.c;
        x16 x16Var = this.b;
        switch (b) {
            case 0:
                li7.s1(x16Var.a).k4(tL_chatInviteJoinResultWebView.users, false);
                kr0.b(x16Var.a).c(this.d, tL_chatInviteJoinResultWebView.bot_id, tL_chatInviteJoinResultWebView.query_id, false);
                return;
            default:
                li7.s1(x16Var.a).k4(tL_chatInviteJoinResultWebView.users, false);
                kr0.b(x16Var.a).c(this.d, tL_chatInviteJoinResultWebView.bot_id, tL_chatInviteJoinResultWebView.query_id, false);
                return;
        }
    }
}

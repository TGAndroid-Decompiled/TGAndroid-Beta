package defpackage;

import org.telegram.tgnet.TLRPC;
public final class e36 implements Runnable {
    public final byte a;
    public final j36 b;
    public final TLRPC.TL_chatInviteJoinResultWebView c;
    public final long d;

    public e36(j36 j36Var, TLRPC.TL_chatInviteJoinResultWebView tL_chatInviteJoinResultWebView, long j, byte b) {
        this.a = b;
        this.b = j36Var;
        this.c = tL_chatInviteJoinResultWebView;
        this.d = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_chatInviteJoinResultWebView tL_chatInviteJoinResultWebView = this.c;
        j36 j36Var = this.b;
        switch (b) {
            case 0:
                pk7.u1(j36Var.a).m4(tL_chatInviteJoinResultWebView.users, false);
                ir0.b(j36Var.a).c(this.d, tL_chatInviteJoinResultWebView.bot_id, tL_chatInviteJoinResultWebView.query_id, false);
                return;
            default:
                pk7.u1(j36Var.a).m4(tL_chatInviteJoinResultWebView.users, false);
                ir0.b(j36Var.a).c(this.d, tL_chatInviteJoinResultWebView.bot_id, tL_chatInviteJoinResultWebView.query_id, false);
                return;
        }
    }
}

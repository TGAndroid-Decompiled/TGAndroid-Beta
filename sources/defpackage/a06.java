package defpackage;

import org.telegram.tgnet.TLRPC;
public final class a06 implements Runnable {
    public final byte a;
    public final f06 b;
    public final TLRPC.TL_chatInviteJoinResultWebView c;
    public final long d;

    public a06(f06 f06Var, TLRPC.TL_chatInviteJoinResultWebView tL_chatInviteJoinResultWebView, long j, byte b) {
        this.a = b;
        this.b = f06Var;
        this.c = tL_chatInviteJoinResultWebView;
        this.d = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_chatInviteJoinResultWebView tL_chatInviteJoinResultWebView = this.c;
        f06 f06Var = this.b;
        switch (b) {
            case 0:
                yg7.s1(f06Var.a).i4(tL_chatInviteJoinResultWebView.users, false);
                yq0.b(f06Var.a).c(this.d, tL_chatInviteJoinResultWebView.bot_id, tL_chatInviteJoinResultWebView.query_id, false);
                return;
            default:
                yg7.s1(f06Var.a).i4(tL_chatInviteJoinResultWebView.users, false);
                yq0.b(f06Var.a).c(this.d, tL_chatInviteJoinResultWebView.bot_id, tL_chatInviteJoinResultWebView.query_id, false);
                return;
        }
    }
}

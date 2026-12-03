package defpackage;

import org.telegram.tgnet.TLRPC;
public final class c06 implements Runnable {
    public final byte a;
    public final h06 b;
    public final TLRPC.TL_chatInviteJoinResultWebView c;
    public final long d;

    public c06(h06 h06Var, TLRPC.TL_chatInviteJoinResultWebView tL_chatInviteJoinResultWebView, long j, byte b) {
        this.a = b;
        this.b = h06Var;
        this.c = tL_chatInviteJoinResultWebView;
        this.d = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_chatInviteJoinResultWebView tL_chatInviteJoinResultWebView = this.c;
        h06 h06Var = this.b;
        switch (b) {
            case 0:
                ah7.s1(h06Var.a).k4(tL_chatInviteJoinResultWebView.users, false);
                zq0.b(h06Var.a).c(this.d, tL_chatInviteJoinResultWebView.bot_id, tL_chatInviteJoinResultWebView.query_id, false);
                return;
            default:
                ah7.s1(h06Var.a).k4(tL_chatInviteJoinResultWebView.users, false);
                zq0.b(h06Var.a).c(this.d, tL_chatInviteJoinResultWebView.bot_id, tL_chatInviteJoinResultWebView.query_id, false);
                return;
        }
    }
}

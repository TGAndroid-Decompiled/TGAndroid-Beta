package defpackage;

import org.telegram.tgnet.TLRPC;
public final class fx5 implements Runnable {
    public final byte a;
    public final kx5 b;
    public final TLRPC.TL_chatInviteJoinResultWebView c;
    public final long d;

    public fx5(kx5 kx5Var, TLRPC.TL_chatInviteJoinResultWebView tL_chatInviteJoinResultWebView, long j, byte b) {
        this.a = b;
        this.b = kx5Var;
        this.c = tL_chatInviteJoinResultWebView;
        this.d = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_chatInviteJoinResultWebView tL_chatInviteJoinResultWebView = this.c;
        kx5 kx5Var = this.b;
        switch (b) {
            case 0:
                ce7.s1(kx5Var.a).j4(tL_chatInviteJoinResultWebView.users, false);
                bq0.b(kx5Var.a).c(this.d, tL_chatInviteJoinResultWebView.bot_id, tL_chatInviteJoinResultWebView.query_id, false);
                return;
            default:
                ce7.s1(kx5Var.a).j4(tL_chatInviteJoinResultWebView.users, false);
                bq0.b(kx5Var.a).c(this.d, tL_chatInviteJoinResultWebView.bot_id, tL_chatInviteJoinResultWebView.query_id, false);
                return;
        }
    }
}

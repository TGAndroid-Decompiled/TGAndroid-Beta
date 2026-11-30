package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class a26 implements Runnable {
    public final byte a;
    public final cv1 b;
    public final long c;
    public final TLRPC.Chat d;

    public a26(cv1 cv1Var, long j, TLRPC.Chat chat, byte b) {
        this.a = b;
        this.b = cv1Var;
        this.c = j;
        this.d = chat;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.d;
        long j = this.c;
        cv1 cv1Var = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.C1;
                e31.b0(cv1Var).I(2131624222, sc6.M0(2131744643, null), gl.T2(sc6.G((int) j, "StarsSubscriptionCompletedText", chat.title))).k(true);
                return;
            default:
                e31.b0(cv1Var).I(2131624222, sc6.M0(2131744643, null), gl.T2(sc6.G((int) j, "StarsSubscriptionCompletedText", chat.title))).k(true);
                return;
        }
    }
}

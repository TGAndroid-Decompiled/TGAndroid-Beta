package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class b55 implements Runnable {
    public final byte a;
    public final c55 b;
    public final xa7 c;
    public final TLRPC.TL_messageMediaGiveawayResults d;

    public b55(c55 c55Var, xa7 xa7Var, TLRPC.TL_messageMediaGiveawayResults tL_messageMediaGiveawayResults, byte b) {
        this.a = b;
        this.b = c55Var;
        this.c = xa7Var;
        this.d = tL_messageMediaGiveawayResults;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_messageMediaGiveawayResults tL_messageMediaGiveawayResults = this.d;
        xa7 xa7Var = this.c;
        c55 c55Var = this.b;
        switch (b) {
            case 0:
                nm.h3(new b55(c55Var, xa7Var, tL_messageMediaGiveawayResults, (byte) 1));
                return;
            default:
                od2 od2Var = c55Var.c;
                if (xa7.E0(xa7Var.k) == (-tL_messageMediaGiveawayResults.channel_id)) {
                    od2Var.getDelegate().H(od2Var, tL_messageMediaGiveawayResults.launch_msg_id, 0.0f, 0.0f, false);
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", tL_messageMediaGiveawayResults.channel_id);
                bundle.putInt("message_id", tL_messageMediaGiveawayResults.launch_msg_id);
                LaunchActivity.R().presentFragment(new yv1(bundle));
                return;
        }
    }
}

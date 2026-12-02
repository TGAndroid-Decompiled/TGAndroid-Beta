package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class n15 implements Runnable {
    public final byte a;
    public final o15 b;
    public final t87 c;
    public final TLRPC.TL_messageMediaGiveawayResults d;

    public n15(o15 o15Var, t87 t87Var, TLRPC.TL_messageMediaGiveawayResults tL_messageMediaGiveawayResults, byte b) {
        this.a = b;
        this.b = o15Var;
        this.c = t87Var;
        this.d = tL_messageMediaGiveawayResults;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_messageMediaGiveawayResults tL_messageMediaGiveawayResults = this.d;
        t87 t87Var = this.c;
        o15 o15Var = this.b;
        switch (b) {
            case 0:
                ol.d3(new n15(o15Var, t87Var, tL_messageMediaGiveawayResults, (byte) 1));
                return;
            default:
                ld2 ld2Var = o15Var.c;
                if (t87.B0(t87Var.k) == (-tL_messageMediaGiveawayResults.channel_id)) {
                    ld2Var.getDelegate().H(ld2Var, tL_messageMediaGiveawayResults.launch_msg_id, 0.0f, 0.0f, false);
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", tL_messageMediaGiveawayResults.channel_id);
                bundle.putInt("message_id", tL_messageMediaGiveawayResults.launch_msg_id);
                LaunchActivity.Q().presentFragment(new bw1(bundle));
                return;
        }
    }
}

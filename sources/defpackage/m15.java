package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class m15 implements Runnable {
    public final byte a;
    public final n15 b;
    public final s87 c;
    public final TLRPC.TL_messageMediaGiveawayResults d;

    public m15(n15 n15Var, s87 s87Var, TLRPC.TL_messageMediaGiveawayResults tL_messageMediaGiveawayResults, byte b) {
        this.a = b;
        this.b = n15Var;
        this.c = s87Var;
        this.d = tL_messageMediaGiveawayResults;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_messageMediaGiveawayResults tL_messageMediaGiveawayResults = this.d;
        s87 s87Var = this.c;
        n15 n15Var = this.b;
        switch (b) {
            case 0:
                ol.d3(new m15(n15Var, s87Var, tL_messageMediaGiveawayResults, (byte) 1));
                return;
            default:
                ld2 ld2Var = n15Var.c;
                if (s87.B0(s87Var.k) == (-tL_messageMediaGiveawayResults.channel_id)) {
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

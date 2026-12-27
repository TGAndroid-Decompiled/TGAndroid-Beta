package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class d95 implements Runnable {
    public final byte a;
    public final e95 b;
    public final vh7 c;
    public final TLRPC.TL_messageMediaGiveawayResults d;

    public d95(e95 e95Var, vh7 vh7Var, TLRPC.TL_messageMediaGiveawayResults tL_messageMediaGiveawayResults, byte b) {
        this.a = b;
        this.b = e95Var;
        this.c = vh7Var;
        this.d = tL_messageMediaGiveawayResults;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_messageMediaGiveawayResults tL_messageMediaGiveawayResults = this.d;
        vh7 vh7Var = this.c;
        e95 e95Var = this.b;
        switch (b) {
            case 0:
                an.h3(new d95(e95Var, vh7Var, tL_messageMediaGiveawayResults, (byte) 1));
                return;
            default:
                wf2 wf2Var = e95Var.c;
                if (vh7.E0(vh7Var.k) == (-tL_messageMediaGiveawayResults.channel_id)) {
                    wf2Var.getDelegate().H(wf2Var, tL_messageMediaGiveawayResults.launch_msg_id, 0.0f, 0.0f, false);
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", tL_messageMediaGiveawayResults.channel_id);
                bundle.putInt("message_id", tL_messageMediaGiveawayResults.launch_msg_id);
                LaunchActivity.R().presentFragment(new rx1(bundle));
                return;
        }
    }
}

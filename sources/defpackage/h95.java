package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class h95 implements Runnable {
    public final byte a;
    public final i95 b;
    public final qh7 c;
    public final TLRPC.TL_messageMediaGiveawayResults d;

    public h95(i95 i95Var, qh7 qh7Var, TLRPC.TL_messageMediaGiveawayResults tL_messageMediaGiveawayResults, byte b) {
        this.a = b;
        this.b = i95Var;
        this.c = qh7Var;
        this.d = tL_messageMediaGiveawayResults;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_messageMediaGiveawayResults tL_messageMediaGiveawayResults = this.d;
        qh7 qh7Var = this.c;
        i95 i95Var = this.b;
        switch (b) {
            case 0:
                cn.g3(new h95(i95Var, qh7Var, tL_messageMediaGiveawayResults, (byte) 1));
                return;
            default:
                dg2 dg2Var = i95Var.c;
                if (qh7.E0(qh7Var.k) == (-tL_messageMediaGiveawayResults.channel_id)) {
                    dg2Var.getDelegate().F(dg2Var, tL_messageMediaGiveawayResults.launch_msg_id, 0.0f, 0.0f, false);
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", tL_messageMediaGiveawayResults.channel_id);
                bundle.putInt("message_id", tL_messageMediaGiveawayResults.launch_msg_id);
                LaunchActivity.R().presentFragment(new wx1(bundle));
                return;
        }
    }
}

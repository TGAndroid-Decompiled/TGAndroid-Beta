package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class h45 implements Runnable {
    public final byte a;
    public final i45 b;
    public final fc7 c;
    public final TLRPC.TL_messageMediaGiveawayResults d;

    public h45(i45 i45Var, fc7 fc7Var, TLRPC.TL_messageMediaGiveawayResults tL_messageMediaGiveawayResults, byte b) {
        this.a = b;
        this.b = i45Var;
        this.c = fc7Var;
        this.d = tL_messageMediaGiveawayResults;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_messageMediaGiveawayResults tL_messageMediaGiveawayResults = this.d;
        fc7 fc7Var = this.c;
        i45 i45Var = this.b;
        switch (b) {
            case 0:
                bm.g3(new h45(i45Var, fc7Var, tL_messageMediaGiveawayResults, (byte) 1));
                return;
            default:
                yd2 yd2Var = i45Var.c;
                if (fc7.E0(fc7Var.k) == (-tL_messageMediaGiveawayResults.channel_id)) {
                    yd2Var.getDelegate().L(yd2Var, tL_messageMediaGiveawayResults.launch_msg_id, 0.0f, 0.0f, false);
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", tL_messageMediaGiveawayResults.channel_id);
                bundle.putInt("message_id", tL_messageMediaGiveawayResults.launch_msg_id);
                LaunchActivity.R().presentFragment(new zv1(bundle));
                return;
        }
    }
}

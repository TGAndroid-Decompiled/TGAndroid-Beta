package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class a85 implements Runnable {
    public final byte a;
    public final b85 b;
    public final ug7 c;
    public final TLRPC.TL_messageMediaGiveawayResults d;

    public a85(b85 b85Var, ug7 ug7Var, TLRPC.TL_messageMediaGiveawayResults tL_messageMediaGiveawayResults, byte b) {
        this.a = b;
        this.b = b85Var;
        this.c = ug7Var;
        this.d = tL_messageMediaGiveawayResults;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_messageMediaGiveawayResults tL_messageMediaGiveawayResults = this.d;
        ug7 ug7Var = this.c;
        b85 b85Var = this.b;
        switch (b) {
            case 0:
                cm.f3(new a85(b85Var, ug7Var, tL_messageMediaGiveawayResults, (byte) 1));
                return;
            default:
                bf2 bf2Var = b85Var.c;
                if (ug7.B0(ug7Var.k) == (-tL_messageMediaGiveawayResults.channel_id)) {
                    bf2Var.getDelegate().H(bf2Var, tL_messageMediaGiveawayResults.launch_msg_id, 0.0f, 0.0f, false);
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", tL_messageMediaGiveawayResults.channel_id);
                bundle.putInt("message_id", tL_messageMediaGiveawayResults.launch_msg_id);
                LaunchActivity.Q().presentFragment(new zw1(bundle));
                return;
        }
    }
}

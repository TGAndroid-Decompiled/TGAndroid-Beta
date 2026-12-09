package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class vn1 implements ub9, vd {
    public final byte a;
    public final kw1 b;
    public final pa7 c;

    public vn1(kw1 kw1Var, pa7 pa7Var, byte b) {
        this.a = b;
        this.b = kw1Var;
        this.c = pa7Var;
    }

    @Override
    public final void i(long j, TLRPC.MessagePeerReaction messagePeerReaction) {
        byte b = this.a;
        pa7 pa7Var = this.c;
        kw1 kw1Var = this.b;
        switch (b) {
            case 0:
                kw1Var.getClass();
                Bundle bundle = new Bundle();
                if (j > 0) {
                    bundle.putLong("user_id", j);
                } else {
                    bundle.putLong("chat_id", -j);
                }
                if (messagePeerReaction != null && messagePeerReaction.reaction != null) {
                    bundle.putInt("report_reaction_message_id", pa7Var.f1());
                    bundle.putLong("report_reaction_from_dialog_id", kw1Var.l6);
                }
                kw1Var.presentFragment(new ProfileActivity(bundle, null));
                kw1Var.M5(true);
                return;
            default:
                Bundle bundle2 = new Bundle();
                if (j > 0) {
                    bundle2.putLong("user_id", j);
                } else {
                    bundle2.putLong("chat_id", -j);
                }
                if (messagePeerReaction != null && messagePeerReaction.reaction != null) {
                    bundle2.putInt("report_reaction_message_id", pa7Var.f1());
                    bundle2.putLong("report_reaction_from_dialog_id", kw1Var.l6);
                }
                kw1Var.presentFragment(new ProfileActivity(bundle2, null));
                kw1Var.M5(true);
                return;
        }
    }

    @Override
    public final void m(de deVar, int i) {
        kw1 kw1Var = this.b;
        de[] deVarArr = {new de(3, kw1Var.Da, kw1Var.getParentActivity())};
        TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
        pa7 pa7Var = this.c;
        TLRPC.TL_inputMediaPoll tL_inputMediaPoll = new TLRPC.TL_inputMediaPoll();
        TLRPC.TL_poll tL_poll = new TLRPC.TL_poll();
        tL_inputMediaPoll.poll = tL_poll;
        TLRPC.Poll poll = ((TLRPC.TL_messageMediaPoll) pa7Var.k.media).poll;
        tL_poll.id = poll.id;
        tL_poll.question = poll.question;
        tL_poll.answers = poll.answers;
        tL_poll.closed = true;
        tL_messages_editMessage.media = tL_inputMediaPoll;
        tL_messages_editMessage.peer = kw1Var.getMessagesController().j1(kw1Var.l6);
        tL_messages_editMessage.id = pa7Var.f1();
        tL_messages_editMessage.flags |= 16384;
        bm.g3(new ko1(kw1Var, deVarArr, kw1Var.getConnectionsManager().sendRequest(tL_messages_editMessage, new no0(kw1Var, deVarArr, tL_messages_editMessage, (byte) 16)), (byte) 2), 500L);
    }
}

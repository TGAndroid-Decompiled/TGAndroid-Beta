package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class ln1 implements x89, nd {
    public final byte a;
    public final cw1 b;
    public final u87 c;

    public ln1(cw1 cw1Var, u87 u87Var, byte b) {
        this.a = b;
        this.b = cw1Var;
        this.c = u87Var;
    }

    @Override
    public final void k(long j, TLRPC.MessagePeerReaction messagePeerReaction) {
        byte b = this.a;
        u87 u87Var = this.c;
        cw1 cw1Var = this.b;
        switch (b) {
            case 0:
                cw1Var.getClass();
                Bundle bundle = new Bundle();
                if (j > 0) {
                    bundle.putLong("user_id", j);
                } else {
                    bundle.putLong("chat_id", -j);
                }
                if (messagePeerReaction != null && messagePeerReaction.reaction != null) {
                    bundle.putInt("report_reaction_message_id", u87Var.f1());
                    bundle.putLong("report_reaction_from_dialog_id", cw1Var.l6);
                }
                cw1Var.presentFragment(new ProfileActivity(bundle, null));
                cw1Var.M5(true);
                return;
            default:
                Bundle bundle2 = new Bundle();
                if (j > 0) {
                    bundle2.putLong("user_id", j);
                } else {
                    bundle2.putLong("chat_id", -j);
                }
                if (messagePeerReaction != null && messagePeerReaction.reaction != null) {
                    bundle2.putInt("report_reaction_message_id", u87Var.f1());
                    bundle2.putLong("report_reaction_from_dialog_id", cw1Var.l6);
                }
                cw1Var.presentFragment(new ProfileActivity(bundle2, null));
                cw1Var.M5(true);
                return;
        }
    }

    @Override
    public final void n(qd qdVar, int i) {
        cw1 cw1Var = this.b;
        qd[] qdVarArr = {new qd(3, cw1Var.Da, cw1Var.getParentActivity())};
        TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
        u87 u87Var = this.c;
        TLRPC.TL_inputMediaPoll tL_inputMediaPoll = new TLRPC.TL_inputMediaPoll();
        TLRPC.TL_poll tL_poll = new TLRPC.TL_poll();
        tL_inputMediaPoll.poll = tL_poll;
        TLRPC.Poll poll = ((TLRPC.TL_messageMediaPoll) u87Var.k.media).poll;
        tL_poll.id = poll.id;
        tL_poll.question = poll.question;
        tL_poll.answers = poll.answers;
        tL_poll.closed = true;
        tL_messages_editMessage.media = tL_inputMediaPoll;
        tL_messages_editMessage.peer = cw1Var.getMessagesController().j1(cw1Var.l6);
        tL_messages_editMessage.id = u87Var.f1();
        tL_messages_editMessage.flags |= 16384;
        pl.f3(new bo1(cw1Var, qdVarArr, cw1Var.getConnectionsManager().sendRequest(tL_messages_editMessage, new do0(cw1Var, qdVarArr, tL_messages_editMessage, (byte) 16)), (byte) 2), 500L);
    }
}

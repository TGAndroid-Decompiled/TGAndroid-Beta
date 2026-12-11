package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class sn1 implements lb9, ud {
    public final byte a;
    public final hw1 b;
    public final ca7 c;

    public sn1(hw1 hw1Var, ca7 ca7Var, byte b) {
        this.a = b;
        this.b = hw1Var;
        this.c = ca7Var;
    }

    @Override
    public final void i(long j, TLRPC.MessagePeerReaction messagePeerReaction) {
        byte b = this.a;
        ca7 ca7Var = this.c;
        hw1 hw1Var = this.b;
        switch (b) {
            case 0:
                hw1Var.getClass();
                Bundle bundle = new Bundle();
                if (j > 0) {
                    bundle.putLong("user_id", j);
                } else {
                    bundle.putLong("chat_id", -j);
                }
                if (messagePeerReaction != null && messagePeerReaction.reaction != null) {
                    bundle.putInt("report_reaction_message_id", ca7Var.f1());
                    bundle.putLong("report_reaction_from_dialog_id", hw1Var.l6);
                }
                hw1Var.presentFragment(new ProfileActivity(bundle, null));
                hw1Var.N5(true);
                return;
            default:
                Bundle bundle2 = new Bundle();
                if (j > 0) {
                    bundle2.putLong("user_id", j);
                } else {
                    bundle2.putLong("chat_id", -j);
                }
                if (messagePeerReaction != null && messagePeerReaction.reaction != null) {
                    bundle2.putInt("report_reaction_message_id", ca7Var.f1());
                    bundle2.putLong("report_reaction_from_dialog_id", hw1Var.l6);
                }
                hw1Var.presentFragment(new ProfileActivity(bundle2, null));
                hw1Var.N5(true);
                return;
        }
    }

    @Override
    public final void p(ce ceVar, int i) {
        hw1 hw1Var = this.b;
        ce[] ceVarArr = {new ce(3, hw1Var.Ha, hw1Var.getParentActivity())};
        TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
        ca7 ca7Var = this.c;
        TLRPC.TL_inputMediaPoll tL_inputMediaPoll = new TLRPC.TL_inputMediaPoll();
        TLRPC.TL_poll tL_poll = new TLRPC.TL_poll();
        tL_inputMediaPoll.poll = tL_poll;
        TLRPC.Poll poll = ((TLRPC.TL_messageMediaPoll) ca7Var.k.media).poll;
        tL_poll.id = poll.id;
        tL_poll.question = poll.question;
        tL_poll.answers = poll.answers;
        tL_poll.closed = true;
        tL_messages_editMessage.media = tL_inputMediaPoll;
        tL_messages_editMessage.peer = hw1Var.getMessagesController().j1(hw1Var.l6);
        tL_messages_editMessage.id = ca7Var.f1();
        tL_messages_editMessage.flags |= 16384;
        am.g3(new ho1(hw1Var, ceVarArr, hw1Var.getConnectionsManager().sendRequest(tL_messages_editMessage, new oo0(hw1Var, ceVarArr, tL_messages_editMessage, (byte) 16)), (byte) 2), 500L);
    }
}

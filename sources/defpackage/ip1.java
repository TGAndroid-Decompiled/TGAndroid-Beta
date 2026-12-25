package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_editMessage;
import org.telegram.ui.ProfileActivity;
public final class ip1 implements ik9, we {
    public final byte a;
    public final wx1 b;
    public final qh7 c;

    public ip1(wx1 wx1Var, qh7 qh7Var, byte b) {
        this.a = b;
        this.b = wx1Var;
        this.c = qh7Var;
    }

    @Override
    public final void h(long j, TLRPC.MessagePeerReaction messagePeerReaction) {
        byte b = this.a;
        qh7 qh7Var = this.c;
        wx1 wx1Var = this.b;
        switch (b) {
            case 0:
                wx1Var.getClass();
                Bundle bundle = new Bundle();
                if (j > 0) {
                    bundle.putLong("user_id", j);
                } else {
                    bundle.putLong("chat_id", -j);
                }
                if (messagePeerReaction != null && messagePeerReaction.reaction != null) {
                    bundle.putInt("report_reaction_message_id", qh7Var.i1());
                    bundle.putLong("report_reaction_from_dialog_id", wx1Var.p6);
                }
                wx1Var.presentFragment(new ProfileActivity(bundle, null));
                wx1Var.S5(true);
                return;
            default:
                Bundle bundle2 = new Bundle();
                if (j > 0) {
                    bundle2.putLong("user_id", j);
                } else {
                    bundle2.putLong("chat_id", -j);
                }
                if (messagePeerReaction != null && messagePeerReaction.reaction != null) {
                    bundle2.putInt("report_reaction_message_id", qh7Var.i1());
                    bundle2.putLong("report_reaction_from_dialog_id", wx1Var.p6);
                }
                wx1Var.presentFragment(new ProfileActivity(bundle2, null));
                wx1Var.S5(true);
                return;
        }
    }

    @Override
    public final void y(ef efVar, int i) {
        wx1 wx1Var = this.b;
        ef[] efVarArr = {new ef(3, wx1Var.Ma, wx1Var.getParentActivity())};
        TLMethod_messages_editMessage tLMethod_messages_editMessage = new TLMethod_messages_editMessage();
        qh7 qh7Var = this.c;
        TLRPC.TL_inputMediaPoll tL_inputMediaPoll = new TLRPC.TL_inputMediaPoll();
        TLRPC.TL_poll tL_poll = new TLRPC.TL_poll();
        tL_inputMediaPoll.poll = tL_poll;
        TLRPC.Poll poll = ((TLRPC.TL_messageMediaPoll) qh7Var.k.media).poll;
        tL_poll.id = poll.id;
        tL_poll.question = poll.question;
        tL_poll.answers = poll.answers;
        tL_poll.closed = true;
        tLMethod_messages_editMessage.media = tL_inputMediaPoll;
        tLMethod_messages_editMessage.peer = wx1Var.getMessagesController().n1(wx1Var.p6);
        tLMethod_messages_editMessage.id = qh7Var.i1();
        cn.h3(new xp1(wx1Var, efVarArr, wx1Var.getConnectionsManager().sendRequest(tLMethod_messages_editMessage, new dq0(wx1Var, efVarArr, tLMethod_messages_editMessage, (byte) 16)), (byte) 2), 500L);
    }
}

package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class lm1 implements v59, ed {
    public final byte a;
    public final cv1 b;
    public final y57 c;

    public lm1(cv1 cv1Var, y57 y57Var, byte b) {
        this.a = b;
        this.b = cv1Var;
        this.c = y57Var;
    }

    @Override
    public final void h(long j, TLRPC.MessagePeerReaction messagePeerReaction) {
        byte b = this.a;
        y57 y57Var = this.c;
        cv1 cv1Var = this.b;
        switch (b) {
            case 0:
                cv1Var.getClass();
                Bundle bundle = new Bundle();
                if (j > 0) {
                    bundle.putLong("user_id", j);
                } else {
                    bundle.putLong("chat_id", -j);
                }
                if (messagePeerReaction != null && messagePeerReaction.reaction != null) {
                    bundle.putInt("report_reaction_message_id", y57Var.e1());
                    bundle.putLong("report_reaction_from_dialog_id", cv1Var.l6);
                }
                cv1Var.presentFragment(new ProfileActivity(bundle, null));
                cv1Var.L5(true);
                return;
            default:
                Bundle bundle2 = new Bundle();
                if (j > 0) {
                    bundle2.putLong("user_id", j);
                } else {
                    bundle2.putLong("chat_id", -j);
                }
                if (messagePeerReaction != null && messagePeerReaction.reaction != null) {
                    bundle2.putInt("report_reaction_message_id", y57Var.e1());
                    bundle2.putLong("report_reaction_from_dialog_id", cv1Var.l6);
                }
                cv1Var.presentFragment(new ProfileActivity(bundle2, null));
                cv1Var.L5(true);
                return;
        }
    }

    @Override
    public final void w(hd hdVar, int i) {
        cv1 cv1Var = this.b;
        hd[] hdVarArr = {new hd(3, cv1Var.Ca, cv1Var.getParentActivity())};
        TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
        y57 y57Var = this.c;
        TLRPC.TL_inputMediaPoll tL_inputMediaPoll = new TLRPC.TL_inputMediaPoll();
        TLRPC.TL_poll tL_poll = new TLRPC.TL_poll();
        tL_inputMediaPoll.poll = tL_poll;
        TLRPC.Poll poll = ((TLRPC.TL_messageMediaPoll) y57Var.k.media).poll;
        tL_poll.id = poll.id;
        tL_poll.question = poll.question;
        tL_poll.answers = poll.answers;
        tL_poll.closed = true;
        tL_messages_editMessage.media = tL_inputMediaPoll;
        tL_messages_editMessage.peer = cv1Var.getMessagesController().j1(cv1Var.l6);
        tL_messages_editMessage.id = y57Var.e1();
        tL_messages_editMessage.flags |= 16384;
        gl.e3(new bn1(cv1Var, hdVarArr, cv1Var.getConnectionsManager().sendRequest(tL_messages_editMessage, new fn0(cv1Var, hdVarArr, tL_messages_editMessage, (byte) 16)), (byte) 2), 500L);
    }
}

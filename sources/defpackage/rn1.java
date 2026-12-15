package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class rn1 implements mc9, vd {
    public final byte a;
    public final gw1 b;
    public final xa7 c;

    public rn1(gw1 gw1Var, xa7 xa7Var, byte b) {
        this.a = b;
        this.b = gw1Var;
        this.c = xa7Var;
    }

    @Override
    public final void j(long j, TLRPC.MessagePeerReaction messagePeerReaction) {
        byte b = this.a;
        xa7 xa7Var = this.c;
        gw1 gw1Var = this.b;
        switch (b) {
            case 0:
                gw1Var.getClass();
                Bundle bundle = new Bundle();
                if (j > 0) {
                    bundle.putLong("user_id", j);
                } else {
                    bundle.putLong("chat_id", -j);
                }
                if (messagePeerReaction != null && messagePeerReaction.reaction != null) {
                    bundle.putInt("report_reaction_message_id", xa7Var.f1());
                    bundle.putLong("report_reaction_from_dialog_id", gw1Var.l6);
                }
                gw1Var.presentFragment(new ProfileActivity(bundle, null));
                gw1Var.L5(true);
                return;
            default:
                Bundle bundle2 = new Bundle();
                if (j > 0) {
                    bundle2.putLong("user_id", j);
                } else {
                    bundle2.putLong("chat_id", -j);
                }
                if (messagePeerReaction != null && messagePeerReaction.reaction != null) {
                    bundle2.putInt("report_reaction_message_id", xa7Var.f1());
                    bundle2.putLong("report_reaction_from_dialog_id", gw1Var.l6);
                }
                gw1Var.presentFragment(new ProfileActivity(bundle2, null));
                gw1Var.L5(true);
                return;
        }
    }

    @Override
    public final void o(de deVar, int i) {
        gw1 gw1Var = this.b;
        de[] deVarArr = {new de(3, gw1Var.Ga, gw1Var.getParentActivity())};
        TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
        xa7 xa7Var = this.c;
        TLRPC.TL_inputMediaPoll tL_inputMediaPoll = new TLRPC.TL_inputMediaPoll();
        TLRPC.TL_poll tL_poll = new TLRPC.TL_poll();
        tL_inputMediaPoll.poll = tL_poll;
        TLRPC.Poll poll = ((TLRPC.TL_messageMediaPoll) xa7Var.k.media).poll;
        tL_poll.id = poll.id;
        tL_poll.question = poll.question;
        tL_poll.answers = poll.answers;
        tL_poll.closed = true;
        tL_messages_editMessage.media = tL_inputMediaPoll;
        tL_messages_editMessage.peer = gw1Var.getMessagesController().j1(gw1Var.l6);
        tL_messages_editMessage.id = xa7Var.f1();
        tL_messages_editMessage.flags |= 16384;
        bm.g3(new go1(gw1Var, deVarArr, gw1Var.getConnectionsManager().sendRequest(tL_messages_editMessage, new oo0(gw1Var, deVarArr, tL_messages_editMessage, (byte) 16)), (byte) 2), 500L);
    }
}

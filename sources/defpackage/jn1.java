package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class jn1 implements d69, fe {
    public final byte a;
    public final zv1 b;
    public final s67 c;

    public jn1(zv1 zv1Var, s67 s67Var, byte b) {
        this.a = b;
        this.b = zv1Var;
        this.c = s67Var;
    }

    @Override
    public final void i(long j, TLRPC.MessagePeerReaction messagePeerReaction) {
        byte b = this.a;
        s67 s67Var = this.c;
        zv1 zv1Var = this.b;
        switch (b) {
            case 0:
                zv1Var.getClass();
                Bundle bundle = new Bundle();
                if (j > 0) {
                    bundle.putLong("user_id", j);
                } else {
                    bundle.putLong("chat_id", -j);
                }
                if (messagePeerReaction != null && messagePeerReaction.reaction != null) {
                    bundle.putInt("report_reaction_message_id", s67Var.e1());
                    bundle.putLong("report_reaction_from_dialog_id", zv1Var.l6);
                }
                zv1Var.presentFragment(new ProfileActivity(bundle, null));
                zv1Var.M5(true);
                return;
            default:
                Bundle bundle2 = new Bundle();
                if (j > 0) {
                    bundle2.putLong("user_id", j);
                } else {
                    bundle2.putLong("chat_id", -j);
                }
                if (messagePeerReaction != null && messagePeerReaction.reaction != null) {
                    bundle2.putInt("report_reaction_message_id", s67Var.e1());
                    bundle2.putLong("report_reaction_from_dialog_id", zv1Var.l6);
                }
                zv1Var.presentFragment(new ProfileActivity(bundle2, null));
                zv1Var.M5(true);
                return;
        }
    }

    @Override
    public final void v(ie ieVar, int i) {
        zv1 zv1Var = this.b;
        ie[] ieVarArr = {new ie(3, zv1Var.Ca, zv1Var.getParentActivity())};
        TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
        s67 s67Var = this.c;
        TLRPC.TL_inputMediaPoll tL_inputMediaPoll = new TLRPC.TL_inputMediaPoll();
        TLRPC.TL_poll tL_poll = new TLRPC.TL_poll();
        tL_inputMediaPoll.poll = tL_poll;
        TLRPC.Poll poll = ((TLRPC.TL_messageMediaPoll) s67Var.k.media).poll;
        tL_poll.id = poll.id;
        tL_poll.question = poll.question;
        tL_poll.answers = poll.answers;
        tL_poll.closed = true;
        tL_messages_editMessage.media = tL_inputMediaPoll;
        tL_messages_editMessage.peer = zv1Var.getMessagesController().k1(zv1Var.l6);
        tL_messages_editMessage.id = s67Var.e1();
        tL_messages_editMessage.flags |= 16384;
        hm.d3(new zn1(zv1Var, ieVarArr, zv1Var.getConnectionsManager().sendRequest(tL_messages_editMessage, new fo0(zv1Var, ieVarArr, tL_messages_editMessage, (byte) 16)), (byte) 2), 500L);
    }
}

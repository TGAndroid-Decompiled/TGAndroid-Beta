package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_editMessage;
import org.telegram.ui.ProfileActivity;
public final class kp1 implements il9, we {
    public final byte a;
    public final yx1 b;
    public final fi7 c;

    public kp1(yx1 yx1Var, fi7 fi7Var, byte b) {
        this.a = b;
        this.b = yx1Var;
        this.c = fi7Var;
    }

    @Override
    public final void h(long j, TLRPC.MessagePeerReaction messagePeerReaction) {
        byte b = this.a;
        fi7 fi7Var = this.c;
        yx1 yx1Var = this.b;
        switch (b) {
            case 0:
                yx1Var.getClass();
                Bundle bundle = new Bundle();
                if (j > 0) {
                    bundle.putLong("user_id", j);
                } else {
                    bundle.putLong("chat_id", -j);
                }
                if (messagePeerReaction != null && messagePeerReaction.reaction != null) {
                    bundle.putInt("report_reaction_message_id", fi7Var.i1());
                    bundle.putLong("report_reaction_from_dialog_id", yx1Var.p6);
                }
                yx1Var.presentFragment(new ProfileActivity(bundle, null));
                yx1Var.S5(true);
                return;
            default:
                Bundle bundle2 = new Bundle();
                if (j > 0) {
                    bundle2.putLong("user_id", j);
                } else {
                    bundle2.putLong("chat_id", -j);
                }
                if (messagePeerReaction != null && messagePeerReaction.reaction != null) {
                    bundle2.putInt("report_reaction_message_id", fi7Var.i1());
                    bundle2.putLong("report_reaction_from_dialog_id", yx1Var.p6);
                }
                yx1Var.presentFragment(new ProfileActivity(bundle2, null));
                yx1Var.S5(true);
                return;
        }
    }

    @Override
    public final void y(ef efVar, int i) {
        yx1 yx1Var = this.b;
        ef[] efVarArr = {new ef(3, yx1Var.Ma, yx1Var.getParentActivity())};
        TLMethod_messages_editMessage tLMethod_messages_editMessage = new TLMethod_messages_editMessage();
        fi7 fi7Var = this.c;
        TLRPC.TL_inputMediaPoll tL_inputMediaPoll = new TLRPC.TL_inputMediaPoll();
        TLRPC.TL_poll tL_poll = new TLRPC.TL_poll();
        tL_inputMediaPoll.poll = tL_poll;
        TLRPC.Poll poll = ((TLRPC.TL_messageMediaPoll) fi7Var.k.media).poll;
        tL_poll.id = poll.id;
        tL_poll.question = poll.question;
        tL_poll.answers = poll.answers;
        tL_poll.closed = true;
        tLMethod_messages_editMessage.media = tL_inputMediaPoll;
        tLMethod_messages_editMessage.peer = yx1Var.getMessagesController().m1(yx1Var.p6);
        tLMethod_messages_editMessage.id = fi7Var.i1();
        cn.h3(new zp1(yx1Var, efVarArr, yx1Var.getConnectionsManager().sendRequest(tLMethod_messages_editMessage, new eq0(yx1Var, efVarArr, tLMethod_messages_editMessage, (byte) 16)), (byte) 2), 500L);
    }
}

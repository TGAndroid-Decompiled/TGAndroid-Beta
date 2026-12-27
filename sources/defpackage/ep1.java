package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class ep1 implements cl9, ve {
    public final byte a;
    public final rx1 b;
    public final vh7 c;

    public ep1(rx1 rx1Var, vh7 vh7Var, byte b) {
        this.a = b;
        this.b = rx1Var;
        this.c = vh7Var;
    }

    @Override
    public final void i(long j, TLRPC.MessagePeerReaction messagePeerReaction) {
        byte b = this.a;
        vh7 vh7Var = this.c;
        rx1 rx1Var = this.b;
        switch (b) {
            case 0:
                rx1Var.getClass();
                Bundle bundle = new Bundle();
                if (j > 0) {
                    bundle.putLong("user_id", j);
                } else {
                    bundle.putLong("chat_id", -j);
                }
                if (messagePeerReaction != null && messagePeerReaction.reaction != null) {
                    bundle.putInt("report_reaction_message_id", vh7Var.i1());
                    bundle.putLong("report_reaction_from_dialog_id", rx1Var.q6);
                }
                rx1Var.presentFragment(new ProfileActivity(bundle, null));
                rx1Var.T5(true);
                return;
            default:
                Bundle bundle2 = new Bundle();
                if (j > 0) {
                    bundle2.putLong("user_id", j);
                } else {
                    bundle2.putLong("chat_id", -j);
                }
                if (messagePeerReaction != null && messagePeerReaction.reaction != null) {
                    bundle2.putInt("report_reaction_message_id", vh7Var.i1());
                    bundle2.putLong("report_reaction_from_dialog_id", rx1Var.q6);
                }
                rx1Var.presentFragment(new ProfileActivity(bundle2, null));
                rx1Var.T5(true);
                return;
        }
    }

    @Override
    public final void o(df dfVar, int i) {
        rx1 rx1Var = this.b;
        df[] dfVarArr = {new df(3, rx1Var.Na, rx1Var.getParentActivity())};
        a5d a5dVar = new a5d();
        vh7 vh7Var = this.c;
        TLRPC.TL_inputMediaPoll tL_inputMediaPoll = new TLRPC.TL_inputMediaPoll();
        TLRPC.TL_poll tL_poll = new TLRPC.TL_poll();
        tL_inputMediaPoll.poll = tL_poll;
        TLRPC.Poll poll = ((TLRPC.TL_messageMediaPoll) vh7Var.k.media).poll;
        tL_poll.id = poll.id;
        tL_poll.question = poll.question;
        tL_poll.answers = poll.answers;
        tL_poll.closed = true;
        a5dVar.media = tL_inputMediaPoll;
        a5dVar.peer = rx1Var.getMessagesController().n1(rx1Var.q6);
        a5dVar.id = vh7Var.i1();
        an.i3(new tp1(rx1Var, dfVarArr, rx1Var.getConnectionsManager().sendRequest(a5dVar, new aq0(rx1Var, dfVarArr, a5dVar, (byte) 16)), (byte) 2), 500L);
    }
}

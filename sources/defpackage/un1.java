package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class un1 implements ud9, re {
    public final byte a;
    public final yv1 b;
    public final dc7 c;

    public un1(yv1 yv1Var, dc7 dc7Var, byte b) {
        this.a = b;
        this.b = yv1Var;
        this.c = dc7Var;
    }

    @Override
    public final void e(long j, cic cicVar) {
        byte b = this.a;
        dc7 dc7Var = this.c;
        yv1 yv1Var = this.b;
        switch (b) {
            case 0:
                yv1Var.getClass();
                Bundle bundle = new Bundle();
                if (j > 0) {
                    bundle.putLong("user_id", j);
                } else {
                    bundle.putLong("chat_id", -j);
                }
                if (cicVar != null && cicVar.reaction != null) {
                    bundle.putInt("report_reaction_message_id", dc7Var.j1());
                    bundle.putLong("report_reaction_from_dialog_id", yv1Var.q6);
                }
                yv1Var.presentFragment(new ProfileActivity(bundle, null));
                yv1Var.T5(true);
                return;
            default:
                Bundle bundle2 = new Bundle();
                if (j > 0) {
                    bundle2.putLong("user_id", j);
                } else {
                    bundle2.putLong("chat_id", -j);
                }
                if (cicVar != null && cicVar.reaction != null) {
                    bundle2.putInt("report_reaction_message_id", dc7Var.j1());
                    bundle2.putLong("report_reaction_from_dialog_id", yv1Var.q6);
                }
                yv1Var.presentFragment(new ProfileActivity(bundle2, null));
                yv1Var.T5(true);
                return;
        }
    }

    @Override
    public final void u(ze zeVar, int i) {
        yv1 yv1Var = this.b;
        ze[] zeVarArr = {new ze(3, yv1Var.Na, yv1Var.getParentActivity())};
        xzd xzdVar = new xzd();
        dc7 dc7Var = this.c;
        TLRPC.TL_inputMediaPoll tL_inputMediaPoll = new TLRPC.TL_inputMediaPoll();
        gmc gmcVar = new gmc();
        tL_inputMediaPoll.poll = gmcVar;
        gmc gmcVar2 = ((TLRPC.TL_messageMediaPoll) dc7Var.k.media).poll;
        gmcVar.id = gmcVar2.id;
        gmcVar.question = gmcVar2.question;
        gmcVar.answers = gmcVar2.answers;
        gmcVar.closed = true;
        xzdVar.media = tL_inputMediaPoll;
        xzdVar.peer = yv1Var.getMessagesController().n1(yv1Var.q6);
        xzdVar.id = dc7Var.j1();
        nm.i3(new jo1(yv1Var, zeVarArr, yv1Var.getConnectionsManager().sendRequest(xzdVar, new dp0(yv1Var, zeVarArr, xzdVar, (byte) 16)), (byte) 2), 500L);
    }
}

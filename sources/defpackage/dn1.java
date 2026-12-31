package defpackage;

import android.os.Bundle;
import org.telegram.ui.ProfileActivity;
public final class dn1 implements j89, te {
    public final byte a;
    public final wu1 b;
    public final z77 c;

    public dn1(wu1 wu1Var, z77 z77Var, byte b) {
        this.a = b;
        this.b = wu1Var;
        this.c = z77Var;
    }

    @Override
    public final void c(long j, rgc rgcVar) {
        byte b = this.a;
        z77 z77Var = this.c;
        wu1 wu1Var = this.b;
        switch (b) {
            case 0:
                wu1Var.getClass();
                Bundle bundle = new Bundle();
                if (j > 0) {
                    bundle.putLong("user_id", j);
                } else {
                    bundle.putLong("chat_id", -j);
                }
                if (rgcVar != null && rgcVar.reaction != null) {
                    bundle.putInt("report_reaction_message_id", z77Var.j1());
                    bundle.putLong("report_reaction_from_dialog_id", wu1Var.q6);
                }
                wu1Var.presentFragment(new ProfileActivity(bundle, null));
                wu1Var.T5(true);
                return;
            default:
                Bundle bundle2 = new Bundle();
                if (j > 0) {
                    bundle2.putLong("user_id", j);
                } else {
                    bundle2.putLong("chat_id", -j);
                }
                if (rgcVar != null && rgcVar.reaction != null) {
                    bundle2.putInt("report_reaction_message_id", z77Var.j1());
                    bundle2.putLong("report_reaction_from_dialog_id", wu1Var.q6);
                }
                wu1Var.presentFragment(new ProfileActivity(bundle2, null));
                wu1Var.T5(true);
                return;
        }
    }

    @Override
    public final void q(bf bfVar, int i) {
        wu1 wu1Var = this.b;
        bf[] bfVarArr = {new bf(3, wu1Var.Na, wu1Var.getParentActivity())};
        y8e y8eVar = new y8e();
        z77 z77Var = this.c;
        i3c i3cVar = new i3c();
        soc socVar = new soc();
        i3cVar.poll = socVar;
        soc socVar2 = ((hgc) z77Var.k.media).poll;
        socVar.id = socVar2.id;
        socVar.question = socVar2.question;
        socVar.answers = socVar2.answers;
        socVar.closed = true;
        y8eVar.media = i3cVar;
        y8eVar.peer = wu1Var.getMessagesController().n1(wu1Var.q6);
        y8eVar.id = z77Var.j1();
        pm.i3(new on1(wu1Var, bfVarArr, wu1Var.getConnectionsManager().sendRequest(y8eVar, new wo0(wu1Var, bfVarArr, y8eVar, (byte) 16)), (byte) 2), 500L);
    }
}

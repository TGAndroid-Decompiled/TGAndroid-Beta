package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class iz5 implements bc6 {
    public final jz5 a;

    public iz5(jz5 jz5Var) {
        this.a = jz5Var;
    }

    @Override
    public final void a() {
        oz5 oz5Var = this.a.c;
        e eVar = oz5Var.K1;
        if (eVar instanceof yq6) {
            yq6 yq6Var = (yq6) eVar;
            TLRPC.TL_chatInviteExported tL_chatInviteExported = oz5Var.h1;
            pc6 pc6Var = new pc6(1, yq6Var.n);
            pc6Var.T = yq6Var.t0;
            pc6Var.e0(tL_chatInviteExported);
            yq6Var.presentFragment(pc6Var);
        } else {
            pc6 pc6Var2 = new pc6(1, oz5Var.W1);
            pc6Var2.e0(oz5Var.h1);
            pc6Var2.T = new hz5(this);
            oz5Var.K1.presentFragment(pc6Var2);
        }
        oz5Var.dismiss();
    }

    @Override
    public final void e() {
        oz5 oz5Var = this.a.c;
        e eVar = oz5Var.K1;
        if (eVar instanceof yq6) {
            ((yq6) eVar).k0(oz5Var.h1);
        } else {
            TLRPC.TL_messages_editExportedChatInvite tL_messages_editExportedChatInvite = new TLRPC.TL_messages_editExportedChatInvite();
            tL_messages_editExportedChatInvite.link = oz5Var.h1.link;
            tL_messages_editExportedChatInvite.revoked = true;
            tL_messages_editExportedChatInvite.peer = oj7.s1(oz5Var.a).j1(-oz5Var.W1);
            ConnectionsManager.getInstance(oz5Var.a).sendRequest(tL_messages_editExportedChatInvite, new gz5(this, (byte) 0));
        }
        oz5Var.dismiss();
    }

    @Override
    public final void h() {
        oz5 oz5Var = this.a.c;
        e eVar = oz5Var.K1;
        if (eVar instanceof yq6) {
            ((yq6) eVar).f0(oz5Var.h1);
        } else {
            TLRPC.TL_messages_deleteExportedChatInvite tL_messages_deleteExportedChatInvite = new TLRPC.TL_messages_deleteExportedChatInvite();
            tL_messages_deleteExportedChatInvite.link = oz5Var.h1.link;
            tL_messages_deleteExportedChatInvite.peer = oj7.s1(oz5Var.a).j1(-oz5Var.W1);
            ConnectionsManager.getInstance(oz5Var.a).sendRequest(tL_messages_deleteExportedChatInvite, new gz5(this, (byte) 1));
        }
        oz5Var.dismiss();
    }

    @Override
    public final void g() {
    }
}

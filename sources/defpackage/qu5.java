package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class qu5 implements f76 {
    public final ru5 a;

    public qu5(ru5 ru5Var) {
        this.a = ru5Var;
    }

    @Override
    public final void b() {
        wu5 wu5Var = this.a.c;
        e eVar = wu5Var.O1;
        if (eVar instanceof cm6) {
            cm6 cm6Var = (cm6) eVar;
            TLRPC.TL_chatInviteExported tL_chatInviteExported = wu5Var.l1;
            t76 t76Var = new t76(1, cm6Var.n);
            t76Var.T = cm6Var.t0;
            t76Var.d0(tL_chatInviteExported);
            cm6Var.presentFragment(t76Var);
        } else {
            t76 t76Var2 = new t76(1, wu5Var.a2);
            t76Var2.d0(wu5Var.l1);
            t76Var2.T = new pu5(this);
            wu5Var.O1.presentFragment(t76Var2);
        }
        wu5Var.dismiss();
    }

    @Override
    public final void e() {
        wu5 wu5Var = this.a.c;
        e eVar = wu5Var.O1;
        if (eVar instanceof cm6) {
            ((cm6) eVar).j0(wu5Var.l1);
        } else {
            TLRPC.TL_messages_editExportedChatInvite tL_messages_editExportedChatInvite = new TLRPC.TL_messages_editExportedChatInvite();
            tL_messages_editExportedChatInvite.link = wu5Var.l1.link;
            tL_messages_editExportedChatInvite.revoked = true;
            tL_messages_editExportedChatInvite.peer = ye7.t1(wu5Var.a).k1(-wu5Var.a2);
            ConnectionsManager.getInstance(wu5Var.a).sendRequest(tL_messages_editExportedChatInvite, new ou5(this, (byte) 0));
        }
        wu5Var.dismiss();
    }

    @Override
    public final void g() {
        wu5 wu5Var = this.a.c;
        e eVar = wu5Var.O1;
        if (eVar instanceof cm6) {
            ((cm6) eVar).e0(wu5Var.l1);
        } else {
            TLRPC.TL_messages_deleteExportedChatInvite tL_messages_deleteExportedChatInvite = new TLRPC.TL_messages_deleteExportedChatInvite();
            tL_messages_deleteExportedChatInvite.link = wu5Var.l1.link;
            tL_messages_deleteExportedChatInvite.peer = ye7.t1(wu5Var.a).k1(-wu5Var.a2);
            ConnectionsManager.getInstance(wu5Var.a).sendRequest(tL_messages_deleteExportedChatInvite, new ou5(this, (byte) 1));
        }
        wu5Var.dismiss();
    }

    @Override
    public final void f() {
    }
}

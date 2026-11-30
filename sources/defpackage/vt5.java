package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class vt5 implements k66 {
    public final wt5 a;

    public vt5(wt5 wt5Var) {
        this.a = wt5Var;
    }

    @Override
    public final void b() {
        bu5 bu5Var = this.a.c;
        e eVar = bu5Var.O1;
        if (eVar instanceof hl6) {
            hl6 hl6Var = (hl6) eVar;
            TLRPC.TL_chatInviteExported tL_chatInviteExported = bu5Var.l1;
            y66 y66Var = new y66(1, hl6Var.n);
            y66Var.T = hl6Var.t0;
            y66Var.b0(tL_chatInviteExported);
            hl6Var.presentFragment(y66Var);
        } else {
            y66 y66Var2 = new y66(1, bu5Var.a2);
            y66Var2.b0(bu5Var.l1);
            y66Var2.T = new ut5(this);
            bu5Var.O1.presentFragment(y66Var2);
        }
        bu5Var.dismiss();
    }

    @Override
    public final void d() {
        bu5 bu5Var = this.a.c;
        e eVar = bu5Var.O1;
        if (eVar instanceof hl6) {
            ((hl6) eVar).h0(bu5Var.l1);
        } else {
            TLRPC.TL_messages_editExportedChatInvite tL_messages_editExportedChatInvite = new TLRPC.TL_messages_editExportedChatInvite();
            tL_messages_editExportedChatInvite.link = bu5Var.l1.link;
            tL_messages_editExportedChatInvite.revoked = true;
            tL_messages_editExportedChatInvite.peer = ce7.s1(bu5Var.a).j1(-bu5Var.a2);
            ConnectionsManager.getInstance(bu5Var.a).sendRequest(tL_messages_editExportedChatInvite, new tt5(this, (byte) 0));
        }
        bu5Var.dismiss();
    }

    @Override
    public final void g() {
        bu5 bu5Var = this.a.c;
        e eVar = bu5Var.O1;
        if (eVar instanceof hl6) {
            ((hl6) eVar).c0(bu5Var.l1);
        } else {
            TLRPC.TL_messages_deleteExportedChatInvite tL_messages_deleteExportedChatInvite = new TLRPC.TL_messages_deleteExportedChatInvite();
            tL_messages_deleteExportedChatInvite.link = bu5Var.l1.link;
            tL_messages_deleteExportedChatInvite.peer = ce7.s1(bu5Var.a).j1(-bu5Var.a2);
            ConnectionsManager.getInstance(bu5Var.a).sendRequest(tL_messages_deleteExportedChatInvite, new tt5(this, (byte) 1));
        }
        bu5Var.dismiss();
    }

    @Override
    public final void f() {
    }
}

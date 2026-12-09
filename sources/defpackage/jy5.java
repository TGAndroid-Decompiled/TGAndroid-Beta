package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class jy5 implements bb6 {
    public final ky5 a;

    public jy5(ky5 ky5Var) {
        this.a = ky5Var;
    }

    @Override
    public final void a() {
        py5 py5Var = this.a.c;
        e eVar = py5Var.K1;
        if (eVar instanceof aq6) {
            aq6 aq6Var = (aq6) eVar;
            TLRPC.TL_chatInviteExported tL_chatInviteExported = py5Var.h1;
            pb6 pb6Var = new pb6(1, aq6Var.n);
            pb6Var.T = aq6Var.t0;
            pb6Var.d0(tL_chatInviteExported);
            aq6Var.presentFragment(pb6Var);
        } else {
            pb6 pb6Var2 = new pb6(1, py5Var.W1);
            pb6Var2.d0(py5Var.h1);
            pb6Var2.T = new iy5(this);
            py5Var.K1.presentFragment(pb6Var2);
        }
        py5Var.dismiss();
    }

    @Override
    public final void e() {
        py5 py5Var = this.a.c;
        e eVar = py5Var.K1;
        if (eVar instanceof aq6) {
            ((aq6) eVar).j0(py5Var.h1);
        } else {
            TLRPC.TL_messages_editExportedChatInvite tL_messages_editExportedChatInvite = new TLRPC.TL_messages_editExportedChatInvite();
            tL_messages_editExportedChatInvite.link = py5Var.h1.link;
            tL_messages_editExportedChatInvite.revoked = true;
            tL_messages_editExportedChatInvite.peer = xi7.s1(py5Var.a).j1(-py5Var.W1);
            ConnectionsManager.getInstance(py5Var.a).sendRequest(tL_messages_editExportedChatInvite, new hy5(this, (byte) 0));
        }
        py5Var.dismiss();
    }

    @Override
    public final void j() {
        py5 py5Var = this.a.c;
        e eVar = py5Var.K1;
        if (eVar instanceof aq6) {
            ((aq6) eVar).e0(py5Var.h1);
        } else {
            TLRPC.TL_messages_deleteExportedChatInvite tL_messages_deleteExportedChatInvite = new TLRPC.TL_messages_deleteExportedChatInvite();
            tL_messages_deleteExportedChatInvite.link = py5Var.h1.link;
            tL_messages_deleteExportedChatInvite.peer = xi7.s1(py5Var.a).j1(-py5Var.W1);
            ConnectionsManager.getInstance(py5Var.a).sendRequest(tL_messages_deleteExportedChatInvite, new hy5(this, (byte) 1));
        }
        py5Var.dismiss();
    }

    @Override
    public final void f() {
    }
}

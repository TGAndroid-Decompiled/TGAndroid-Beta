package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class rw5 implements f96 {
    public final sw5 a;

    public rw5(sw5 sw5Var) {
        this.a = sw5Var;
    }

    @Override
    public final void b() {
        xw5 xw5Var = this.a.c;
        e eVar = xw5Var.K1;
        if (eVar instanceof co6) {
            co6 co6Var = (co6) eVar;
            TLRPC.TL_chatInviteExported tL_chatInviteExported = xw5Var.h1;
            t96 t96Var = new t96(1, co6Var.n);
            t96Var.T = co6Var.t0;
            t96Var.d0(tL_chatInviteExported);
            co6Var.presentFragment(t96Var);
        } else {
            t96 t96Var2 = new t96(1, xw5Var.W1);
            t96Var2.d0(xw5Var.h1);
            t96Var2.T = new qw5(this);
            xw5Var.K1.presentFragment(t96Var2);
        }
        xw5Var.dismiss();
    }

    @Override
    public final void e() {
        xw5 xw5Var = this.a.c;
        e eVar = xw5Var.K1;
        if (eVar instanceof co6) {
            ((co6) eVar).j0(xw5Var.h1);
        } else {
            TLRPC.TL_messages_editExportedChatInvite tL_messages_editExportedChatInvite = new TLRPC.TL_messages_editExportedChatInvite();
            tL_messages_editExportedChatInvite.link = xw5Var.h1.link;
            tL_messages_editExportedChatInvite.revoked = true;
            tL_messages_editExportedChatInvite.peer = zg7.s1(xw5Var.a).j1(-xw5Var.W1);
            ConnectionsManager.getInstance(xw5Var.a).sendRequest(tL_messages_editExportedChatInvite, new ow5(this, (byte) 0));
        }
        xw5Var.dismiss();
    }

    @Override
    public final void i() {
        xw5 xw5Var = this.a.c;
        e eVar = xw5Var.K1;
        if (eVar instanceof co6) {
            ((co6) eVar).e0(xw5Var.h1);
        } else {
            TLRPC.TL_messages_deleteExportedChatInvite tL_messages_deleteExportedChatInvite = new TLRPC.TL_messages_deleteExportedChatInvite();
            tL_messages_deleteExportedChatInvite.link = xw5Var.h1.link;
            tL_messages_deleteExportedChatInvite.peer = zg7.s1(xw5Var.a).j1(-xw5Var.W1);
            ConnectionsManager.getInstance(xw5Var.a).sendRequest(tL_messages_deleteExportedChatInvite, new ow5(this, (byte) 1));
        }
        xw5Var.dismiss();
    }

    @Override
    public final void h() {
    }
}

package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class sw5 implements g96 {
    public final tw5 a;

    public sw5(tw5 tw5Var) {
        this.a = tw5Var;
    }

    @Override
    public final void b() {
        yw5 yw5Var = this.a.c;
        e eVar = yw5Var.K1;
        if (eVar instanceof do6) {
            do6 do6Var = (do6) eVar;
            TLRPC.TL_chatInviteExported tL_chatInviteExported = yw5Var.h1;
            u96 u96Var = new u96(1, do6Var.n);
            u96Var.T = do6Var.t0;
            u96Var.d0(tL_chatInviteExported);
            do6Var.presentFragment(u96Var);
        } else {
            u96 u96Var2 = new u96(1, yw5Var.W1);
            u96Var2.d0(yw5Var.h1);
            u96Var2.T = new rw5(this);
            yw5Var.K1.presentFragment(u96Var2);
        }
        yw5Var.dismiss();
    }

    @Override
    public final void e() {
        yw5 yw5Var = this.a.c;
        e eVar = yw5Var.K1;
        if (eVar instanceof do6) {
            ((do6) eVar).j0(yw5Var.h1);
        } else {
            TLRPC.TL_messages_editExportedChatInvite tL_messages_editExportedChatInvite = new TLRPC.TL_messages_editExportedChatInvite();
            tL_messages_editExportedChatInvite.link = yw5Var.h1.link;
            tL_messages_editExportedChatInvite.revoked = true;
            tL_messages_editExportedChatInvite.peer = ah7.s1(yw5Var.a).j1(-yw5Var.W1);
            ConnectionsManager.getInstance(yw5Var.a).sendRequest(tL_messages_editExportedChatInvite, new pw5(this, (byte) 0));
        }
        yw5Var.dismiss();
    }

    @Override
    public final void i() {
        yw5 yw5Var = this.a.c;
        e eVar = yw5Var.K1;
        if (eVar instanceof do6) {
            ((do6) eVar).e0(yw5Var.h1);
        } else {
            TLRPC.TL_messages_deleteExportedChatInvite tL_messages_deleteExportedChatInvite = new TLRPC.TL_messages_deleteExportedChatInvite();
            tL_messages_deleteExportedChatInvite.link = yw5Var.h1.link;
            tL_messages_deleteExportedChatInvite.peer = ah7.s1(yw5Var.a).j1(-yw5Var.W1);
            ConnectionsManager.getInstance(yw5Var.a).sendRequest(tL_messages_deleteExportedChatInvite, new pw5(this, (byte) 1));
        }
        yw5Var.dismiss();
    }

    @Override
    public final void h() {
    }
}

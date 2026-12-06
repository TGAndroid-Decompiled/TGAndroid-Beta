package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class fx5 implements v96 {
    public final gx5 a;

    public fx5(gx5 gx5Var) {
        this.a = gx5Var;
    }

    @Override
    public final void a() {
        lx5 lx5Var = this.a.c;
        e eVar = lx5Var.K1;
        if (eVar instanceof to6) {
            to6 to6Var = (to6) eVar;
            TLRPC.TL_chatInviteExported tL_chatInviteExported = lx5Var.h1;
            ja6 ja6Var = new ja6(1, to6Var.n);
            ja6Var.T = to6Var.t0;
            ja6Var.d0(tL_chatInviteExported);
            to6Var.presentFragment(ja6Var);
        } else {
            ja6 ja6Var2 = new ja6(1, lx5Var.W1);
            ja6Var2.d0(lx5Var.h1);
            ja6Var2.T = new ex5(this);
            lx5Var.K1.presentFragment(ja6Var2);
        }
        lx5Var.dismiss();
    }

    @Override
    public final void e() {
        lx5 lx5Var = this.a.c;
        e eVar = lx5Var.K1;
        if (eVar instanceof to6) {
            ((to6) eVar).j0(lx5Var.h1);
        } else {
            TLRPC.TL_messages_editExportedChatInvite tL_messages_editExportedChatInvite = new TLRPC.TL_messages_editExportedChatInvite();
            tL_messages_editExportedChatInvite.link = lx5Var.h1.link;
            tL_messages_editExportedChatInvite.revoked = true;
            tL_messages_editExportedChatInvite.peer = qh7.s1(lx5Var.a).j1(-lx5Var.W1);
            ConnectionsManager.getInstance(lx5Var.a).sendRequest(tL_messages_editExportedChatInvite, new cx5(this, (byte) 0));
        }
        lx5Var.dismiss();
    }

    @Override
    public final void h() {
        lx5 lx5Var = this.a.c;
        e eVar = lx5Var.K1;
        if (eVar instanceof to6) {
            ((to6) eVar).e0(lx5Var.h1);
        } else {
            TLRPC.TL_messages_deleteExportedChatInvite tL_messages_deleteExportedChatInvite = new TLRPC.TL_messages_deleteExportedChatInvite();
            tL_messages_deleteExportedChatInvite.link = lx5Var.h1.link;
            tL_messages_deleteExportedChatInvite.peer = qh7.s1(lx5Var.a).j1(-lx5Var.W1);
            ConnectionsManager.getInstance(lx5Var.a).sendRequest(tL_messages_deleteExportedChatInvite, new cx5(this, (byte) 1));
        }
        lx5Var.dismiss();
    }

    @Override
    public final void g() {
    }
}

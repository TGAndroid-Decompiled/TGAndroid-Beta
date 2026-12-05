package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ax5 implements q96 {
    public final bx5 a;

    public ax5(bx5 bx5Var) {
        this.a = bx5Var;
    }

    @Override
    public final void a() {
        gx5 gx5Var = this.a.c;
        e eVar = gx5Var.K1;
        if (eVar instanceof no6) {
            no6 no6Var = (no6) eVar;
            TLRPC.TL_chatInviteExported tL_chatInviteExported = gx5Var.h1;
            ea6 ea6Var = new ea6(1, no6Var.n);
            ea6Var.T = no6Var.t0;
            ea6Var.d0(tL_chatInviteExported);
            no6Var.presentFragment(ea6Var);
        } else {
            ea6 ea6Var2 = new ea6(1, gx5Var.W1);
            ea6Var2.d0(gx5Var.h1);
            ea6Var2.T = new zw5(this);
            gx5Var.K1.presentFragment(ea6Var2);
        }
        gx5Var.dismiss();
    }

    @Override
    public final void e() {
        gx5 gx5Var = this.a.c;
        e eVar = gx5Var.K1;
        if (eVar instanceof no6) {
            ((no6) eVar).j0(gx5Var.h1);
        } else {
            TLRPC.TL_messages_editExportedChatInvite tL_messages_editExportedChatInvite = new TLRPC.TL_messages_editExportedChatInvite();
            tL_messages_editExportedChatInvite.link = gx5Var.h1.link;
            tL_messages_editExportedChatInvite.revoked = true;
            tL_messages_editExportedChatInvite.peer = kh7.s1(gx5Var.a).j1(-gx5Var.W1);
            ConnectionsManager.getInstance(gx5Var.a).sendRequest(tL_messages_editExportedChatInvite, new xw5(this, (byte) 0));
        }
        gx5Var.dismiss();
    }

    @Override
    public final void h() {
        gx5 gx5Var = this.a.c;
        e eVar = gx5Var.K1;
        if (eVar instanceof no6) {
            ((no6) eVar).e0(gx5Var.h1);
        } else {
            TLRPC.TL_messages_deleteExportedChatInvite tL_messages_deleteExportedChatInvite = new TLRPC.TL_messages_deleteExportedChatInvite();
            tL_messages_deleteExportedChatInvite.link = gx5Var.h1.link;
            tL_messages_deleteExportedChatInvite.peer = kh7.s1(gx5Var.a).j1(-gx5Var.W1);
            ConnectionsManager.getInstance(gx5Var.a).sendRequest(tL_messages_deleteExportedChatInvite, new xw5(this, (byte) 1));
        }
        gx5Var.dismiss();
    }

    @Override
    public final void f() {
    }
}

package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class qw5 implements e96 {
    public final rw5 a;

    public qw5(rw5 rw5Var) {
        this.a = rw5Var;
    }

    @Override
    public final void b() {
        ww5 ww5Var = this.a.c;
        e eVar = ww5Var.K1;
        if (eVar instanceof bo6) {
            bo6 bo6Var = (bo6) eVar;
            TLRPC.TL_chatInviteExported tL_chatInviteExported = ww5Var.h1;
            s96 s96Var = new s96(1, bo6Var.n);
            s96Var.T = bo6Var.t0;
            s96Var.d0(tL_chatInviteExported);
            bo6Var.presentFragment(s96Var);
        } else {
            s96 s96Var2 = new s96(1, ww5Var.W1);
            s96Var2.d0(ww5Var.h1);
            s96Var2.T = new pw5(this);
            ww5Var.K1.presentFragment(s96Var2);
        }
        ww5Var.dismiss();
    }

    @Override
    public final void e() {
        ww5 ww5Var = this.a.c;
        e eVar = ww5Var.K1;
        if (eVar instanceof bo6) {
            ((bo6) eVar).j0(ww5Var.h1);
        } else {
            TLRPC.TL_messages_editExportedChatInvite tL_messages_editExportedChatInvite = new TLRPC.TL_messages_editExportedChatInvite();
            tL_messages_editExportedChatInvite.link = ww5Var.h1.link;
            tL_messages_editExportedChatInvite.revoked = true;
            tL_messages_editExportedChatInvite.peer = yg7.s1(ww5Var.a).j1(-ww5Var.W1);
            ConnectionsManager.getInstance(ww5Var.a).sendRequest(tL_messages_editExportedChatInvite, new nw5(this, (byte) 0));
        }
        ww5Var.dismiss();
    }

    @Override
    public final void i() {
        ww5 ww5Var = this.a.c;
        e eVar = ww5Var.K1;
        if (eVar instanceof bo6) {
            ((bo6) eVar).e0(ww5Var.h1);
        } else {
            TLRPC.TL_messages_deleteExportedChatInvite tL_messages_deleteExportedChatInvite = new TLRPC.TL_messages_deleteExportedChatInvite();
            tL_messages_deleteExportedChatInvite.link = ww5Var.h1.link;
            tL_messages_deleteExportedChatInvite.peer = yg7.s1(ww5Var.a).j1(-ww5Var.W1);
            ConnectionsManager.getInstance(ww5Var.a).sendRequest(tL_messages_deleteExportedChatInvite, new nw5(this, (byte) 1));
        }
        ww5Var.dismiss();
    }

    @Override
    public final void h() {
    }
}

package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class dz5 implements wb6 {
    public final ez5 a;

    public dz5(ez5 ez5Var) {
        this.a = ez5Var;
    }

    @Override
    public final void a() {
        jz5 jz5Var = this.a.c;
        e eVar = jz5Var.K1;
        if (eVar instanceof tq6) {
            tq6 tq6Var = (tq6) eVar;
            TLRPC.TL_chatInviteExported tL_chatInviteExported = jz5Var.h1;
            kc6 kc6Var = new kc6(1, tq6Var.n);
            kc6Var.T = tq6Var.t0;
            kc6Var.e0(tL_chatInviteExported);
            tq6Var.presentFragment(kc6Var);
        } else {
            kc6 kc6Var2 = new kc6(1, jz5Var.W1);
            kc6Var2.e0(jz5Var.h1);
            kc6Var2.T = new cz5(this);
            jz5Var.K1.presentFragment(kc6Var2);
        }
        jz5Var.dismiss();
    }

    @Override
    public final void e() {
        jz5 jz5Var = this.a.c;
        e eVar = jz5Var.K1;
        if (eVar instanceof tq6) {
            ((tq6) eVar).k0(jz5Var.h1);
        } else {
            TLRPC.TL_messages_editExportedChatInvite tL_messages_editExportedChatInvite = new TLRPC.TL_messages_editExportedChatInvite();
            tL_messages_editExportedChatInvite.link = jz5Var.h1.link;
            tL_messages_editExportedChatInvite.revoked = true;
            tL_messages_editExportedChatInvite.peer = ij7.s1(jz5Var.a).j1(-jz5Var.W1);
            ConnectionsManager.getInstance(jz5Var.a).sendRequest(tL_messages_editExportedChatInvite, new bz5(this, (byte) 0));
        }
        jz5Var.dismiss();
    }

    @Override
    public final void h() {
        jz5 jz5Var = this.a.c;
        e eVar = jz5Var.K1;
        if (eVar instanceof tq6) {
            ((tq6) eVar).f0(jz5Var.h1);
        } else {
            TLRPC.TL_messages_deleteExportedChatInvite tL_messages_deleteExportedChatInvite = new TLRPC.TL_messages_deleteExportedChatInvite();
            tL_messages_deleteExportedChatInvite.link = jz5Var.h1.link;
            tL_messages_deleteExportedChatInvite.peer = ij7.s1(jz5Var.a).j1(-jz5Var.W1);
            ConnectionsManager.getInstance(jz5Var.a).sendRequest(tL_messages_deleteExportedChatInvite, new bz5(this, (byte) 1));
        }
        jz5Var.dismiss();
    }

    @Override
    public final void g() {
    }
}

package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class l46 implements fh6 {
    public final m46 a;

    public l46(m46 m46Var) {
        this.a = m46Var;
    }

    @Override
    public final void a() {
        r46 r46Var = this.a.c;
        e eVar = r46Var.N1;
        if (eVar instanceof fw6) {
            fw6 fw6Var = (fw6) eVar;
            TLRPC.TL_chatInviteExported tL_chatInviteExported = r46Var.k1;
            th6 th6Var = new th6(1, fw6Var.n);
            th6Var.W = fw6Var.w0;
            th6Var.k0(tL_chatInviteExported);
            fw6Var.presentFragment(th6Var);
        } else {
            th6 th6Var2 = new th6(1, r46Var.Z1);
            th6Var2.k0(r46Var.k1);
            th6Var2.W = new k46(this);
            r46Var.N1.presentFragment(th6Var2);
        }
        r46Var.dismiss();
    }

    @Override
    public final void e() {
        r46 r46Var = this.a.c;
        e eVar = r46Var.N1;
        if (eVar instanceof fw6) {
            ((fw6) eVar).q0(r46Var.k1);
        } else {
            TLRPC.TL_messages_editExportedChatInvite tL_messages_editExportedChatInvite = new TLRPC.TL_messages_editExportedChatInvite();
            tL_messages_editExportedChatInvite.link = r46Var.k1.link;
            tL_messages_editExportedChatInvite.revoked = true;
            tL_messages_editExportedChatInvite.peer = ep7.s1(r46Var.a).j1(-r46Var.Z1);
            ConnectionsManager.getInstance(r46Var.a).sendRequest(tL_messages_editExportedChatInvite, new j46(this, (byte) 0));
        }
        r46Var.dismiss();
    }

    @Override
    public final void g() {
        r46 r46Var = this.a.c;
        e eVar = r46Var.N1;
        if (eVar instanceof fw6) {
            ((fw6) eVar).l0(r46Var.k1);
        } else {
            TLRPC.TL_messages_deleteExportedChatInvite tL_messages_deleteExportedChatInvite = new TLRPC.TL_messages_deleteExportedChatInvite();
            tL_messages_deleteExportedChatInvite.link = r46Var.k1.link;
            tL_messages_deleteExportedChatInvite.peer = ep7.s1(r46Var.a).j1(-r46Var.Z1);
            ConnectionsManager.getInstance(r46Var.a).sendRequest(tL_messages_deleteExportedChatInvite, new j46(this, (byte) 1));
        }
        r46Var.dismiss();
    }

    @Override
    public final void f() {
    }
}

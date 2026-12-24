package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_deleteExportedChatInvite;
import org.telegram.tlgen.TLMethod_messages_editExportedChatInvite;
import org.telegram.ui.ActionBar.e;
public final class uz5 implements nc6 {
    public final vz5 a;

    public uz5(vz5 vz5Var) {
        this.a = vz5Var;
    }

    @Override
    public final void a() {
        a06 a06Var = this.a.c;
        e eVar = a06Var.K1;
        if (eVar instanceof or6) {
            or6 or6Var = (or6) eVar;
            TLRPC.TL_chatInviteExported tL_chatInviteExported = a06Var.h1;
            bd6 bd6Var = new bd6(1, or6Var.n);
            bd6Var.T = or6Var.t0;
            bd6Var.d0(tL_chatInviteExported);
            or6Var.presentFragment(bd6Var);
        } else {
            bd6 bd6Var2 = new bd6(1, a06Var.W1);
            bd6Var2.d0(a06Var.h1);
            bd6Var2.T = new tz5(this);
            a06Var.K1.presentFragment(bd6Var2);
        }
        a06Var.dismiss();
    }

    @Override
    public final void d() {
        a06 a06Var = this.a.c;
        e eVar = a06Var.K1;
        if (eVar instanceof or6) {
            ((or6) eVar).j0(a06Var.h1);
        } else {
            TLMethod_messages_editExportedChatInvite tLMethod_messages_editExportedChatInvite = new TLMethod_messages_editExportedChatInvite();
            tLMethod_messages_editExportedChatInvite.link = a06Var.h1.link;
            tLMethod_messages_editExportedChatInvite.revoked = true;
            tLMethod_messages_editExportedChatInvite.peer = pk7.u1(a06Var.a).l1(-a06Var.W1);
            ConnectionsManager.getInstance(a06Var.a).sendRequest(tLMethod_messages_editExportedChatInvite, new rz5(this, (byte) 0));
        }
        a06Var.dismiss();
    }

    @Override
    public final void g() {
        a06 a06Var = this.a.c;
        e eVar = a06Var.K1;
        if (eVar instanceof or6) {
            ((or6) eVar).e0(a06Var.h1);
        } else {
            TLMethod_messages_deleteExportedChatInvite tLMethod_messages_deleteExportedChatInvite = new TLMethod_messages_deleteExportedChatInvite();
            tLMethod_messages_deleteExportedChatInvite.link = a06Var.h1.link;
            tLMethod_messages_deleteExportedChatInvite.peer = pk7.u1(a06Var.a).l1(-a06Var.W1);
            ConnectionsManager.getInstance(a06Var.a).sendRequest(tLMethod_messages_deleteExportedChatInvite, new rz5(this, (byte) 1));
        }
        a06Var.dismiss();
    }

    @Override
    public final void f() {
    }
}

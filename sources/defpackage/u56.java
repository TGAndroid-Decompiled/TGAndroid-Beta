package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_deleteExportedChatInvite;
import org.telegram.tlgen.TLMethod_messages_editExportedChatInvite;
import org.telegram.ui.ActionBar.e;
public final class u56 implements oi6 {
    public final v56 a;

    public u56(v56 v56Var) {
        this.a = v56Var;
    }

    @Override
    public final void a() {
        a66 a66Var = this.a.c;
        e eVar = a66Var.N1;
        if (eVar instanceof qx6) {
            qx6 qx6Var = (qx6) eVar;
            TLRPC.TL_chatInviteExported tL_chatInviteExported = a66Var.k1;
            cj6 cj6Var = new cj6(1, qx6Var.n);
            cj6Var.W = qx6Var.w0;
            cj6Var.k0(tL_chatInviteExported);
            qx6Var.presentFragment(cj6Var);
        } else {
            cj6 cj6Var2 = new cj6(1, a66Var.Z1);
            cj6Var2.k0(a66Var.k1);
            cj6Var2.W = new t56(this);
            a66Var.N1.presentFragment(cj6Var2);
        }
        a66Var.dismiss();
    }

    @Override
    public final void d() {
        a66 a66Var = this.a.c;
        e eVar = a66Var.N1;
        if (eVar instanceof qx6) {
            ((qx6) eVar).q0(a66Var.k1);
        } else {
            TLMethod_messages_editExportedChatInvite tLMethod_messages_editExportedChatInvite = new TLMethod_messages_editExportedChatInvite();
            tLMethod_messages_editExportedChatInvite.link = a66Var.k1.link;
            tLMethod_messages_editExportedChatInvite.revoked = true;
            tLMethod_messages_editExportedChatInvite.peer = pq7.v1(a66Var.a).m1(-a66Var.Z1);
            ConnectionsManager.getInstance(a66Var.a).sendRequest(tLMethod_messages_editExportedChatInvite, new s56(this, (byte) 0));
        }
        a66Var.dismiss();
    }

    @Override
    public final void f() {
        a66 a66Var = this.a.c;
        e eVar = a66Var.N1;
        if (eVar instanceof qx6) {
            ((qx6) eVar).l0(a66Var.k1);
        } else {
            TLMethod_messages_deleteExportedChatInvite tLMethod_messages_deleteExportedChatInvite = new TLMethod_messages_deleteExportedChatInvite();
            tLMethod_messages_deleteExportedChatInvite.link = a66Var.k1.link;
            tLMethod_messages_deleteExportedChatInvite.peer = pq7.v1(a66Var.a).m1(-a66Var.Z1);
            ConnectionsManager.getInstance(a66Var.a).sendRequest(tLMethod_messages_deleteExportedChatInvite, new s56(this, (byte) 1));
        }
        a66Var.dismiss();
    }

    @Override
    public final void e() {
    }
}

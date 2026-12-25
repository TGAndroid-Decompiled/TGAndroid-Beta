package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_deleteExportedChatInvite;
import org.telegram.tlgen.TLMethod_messages_editExportedChatInvite;
import org.telegram.ui.ActionBar.e;
public final class r56 implements mi6 {
    public final s56 a;

    public r56(s56 s56Var) {
        this.a = s56Var;
    }

    @Override
    public final void a() {
        x56 x56Var = this.a.c;
        e eVar = x56Var.N1;
        if (eVar instanceof nx6) {
            nx6 nx6Var = (nx6) eVar;
            TLRPC.TL_chatInviteExported tL_chatInviteExported = x56Var.k1;
            aj6 aj6Var = new aj6(1, nx6Var.n);
            aj6Var.W = nx6Var.w0;
            aj6Var.k0(tL_chatInviteExported);
            nx6Var.presentFragment(aj6Var);
        } else {
            aj6 aj6Var2 = new aj6(1, x56Var.Z1);
            aj6Var2.k0(x56Var.k1);
            aj6Var2.W = new q56(this);
            x56Var.N1.presentFragment(aj6Var2);
        }
        x56Var.dismiss();
    }

    @Override
    public final void d() {
        x56 x56Var = this.a.c;
        e eVar = x56Var.N1;
        if (eVar instanceof nx6) {
            ((nx6) eVar).q0(x56Var.k1);
        } else {
            TLMethod_messages_editExportedChatInvite tLMethod_messages_editExportedChatInvite = new TLMethod_messages_editExportedChatInvite();
            tLMethod_messages_editExportedChatInvite.link = x56Var.k1.link;
            tLMethod_messages_editExportedChatInvite.revoked = true;
            tLMethod_messages_editExportedChatInvite.peer = cq7.w1(x56Var.a).n1(-x56Var.Z1);
            ConnectionsManager.getInstance(x56Var.a).sendRequest(tLMethod_messages_editExportedChatInvite, new p56(this, (byte) 0));
        }
        x56Var.dismiss();
    }

    @Override
    public final void f() {
        x56 x56Var = this.a.c;
        e eVar = x56Var.N1;
        if (eVar instanceof nx6) {
            ((nx6) eVar).l0(x56Var.k1);
        } else {
            TLMethod_messages_deleteExportedChatInvite tLMethod_messages_deleteExportedChatInvite = new TLMethod_messages_deleteExportedChatInvite();
            tLMethod_messages_deleteExportedChatInvite.link = x56Var.k1.link;
            tLMethod_messages_deleteExportedChatInvite.peer = cq7.w1(x56Var.a).n1(-x56Var.Z1);
            ConnectionsManager.getInstance(x56Var.a).sendRequest(tLMethod_messages_deleteExportedChatInvite, new p56(this, (byte) 1));
        }
        x56Var.dismiss();
    }

    @Override
    public final void e() {
    }
}

package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class fz5 implements yb6 {
    public final gz5 a;

    public fz5(gz5 gz5Var) {
        this.a = gz5Var;
    }

    @Override
    public final void a() {
        lz5 lz5Var = this.a.c;
        e eVar = lz5Var.K1;
        if (eVar instanceof vq6) {
            vq6 vq6Var = (vq6) eVar;
            TLRPC.TL_chatInviteExported tL_chatInviteExported = lz5Var.h1;
            mc6 mc6Var = new mc6(1, vq6Var.n);
            mc6Var.T = vq6Var.t0;
            mc6Var.e0(tL_chatInviteExported);
            vq6Var.presentFragment(mc6Var);
        } else {
            mc6 mc6Var2 = new mc6(1, lz5Var.W1);
            mc6Var2.e0(lz5Var.h1);
            mc6Var2.T = new ez5(this);
            lz5Var.K1.presentFragment(mc6Var2);
        }
        lz5Var.dismiss();
    }

    @Override
    public final void e() {
        lz5 lz5Var = this.a.c;
        e eVar = lz5Var.K1;
        if (eVar instanceof vq6) {
            ((vq6) eVar).k0(lz5Var.h1);
        } else {
            TLRPC.TL_messages_editExportedChatInvite tL_messages_editExportedChatInvite = new TLRPC.TL_messages_editExportedChatInvite();
            tL_messages_editExportedChatInvite.link = lz5Var.h1.link;
            tL_messages_editExportedChatInvite.revoked = true;
            tL_messages_editExportedChatInvite.peer = lj7.s1(lz5Var.a).j1(-lz5Var.W1);
            ConnectionsManager.getInstance(lz5Var.a).sendRequest(tL_messages_editExportedChatInvite, new dz5(this, (byte) 0));
        }
        lz5Var.dismiss();
    }

    @Override
    public final void h() {
        lz5 lz5Var = this.a.c;
        e eVar = lz5Var.K1;
        if (eVar instanceof vq6) {
            ((vq6) eVar).f0(lz5Var.h1);
        } else {
            TLRPC.TL_messages_deleteExportedChatInvite tL_messages_deleteExportedChatInvite = new TLRPC.TL_messages_deleteExportedChatInvite();
            tL_messages_deleteExportedChatInvite.link = lz5Var.h1.link;
            tL_messages_deleteExportedChatInvite.peer = lj7.s1(lz5Var.a).j1(-lz5Var.W1);
            ConnectionsManager.getInstance(lz5Var.a).sendRequest(tL_messages_deleteExportedChatInvite, new dz5(this, (byte) 1));
        }
        lz5Var.dismiss();
    }

    @Override
    public final void g() {
    }
}

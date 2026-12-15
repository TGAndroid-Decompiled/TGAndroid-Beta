package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class gz5 implements zb6 {
    public final hz5 a;

    public gz5(hz5 hz5Var) {
        this.a = hz5Var;
    }

    @Override
    public final void a() {
        mz5 mz5Var = this.a.c;
        e eVar = mz5Var.K1;
        if (eVar instanceof wq6) {
            wq6 wq6Var = (wq6) eVar;
            TLRPC.TL_chatInviteExported tL_chatInviteExported = mz5Var.h1;
            nc6 nc6Var = new nc6(1, wq6Var.n);
            nc6Var.T = wq6Var.t0;
            nc6Var.e0(tL_chatInviteExported);
            wq6Var.presentFragment(nc6Var);
        } else {
            nc6 nc6Var2 = new nc6(1, mz5Var.W1);
            nc6Var2.e0(mz5Var.h1);
            nc6Var2.T = new fz5(this);
            mz5Var.K1.presentFragment(nc6Var2);
        }
        mz5Var.dismiss();
    }

    @Override
    public final void e() {
        mz5 mz5Var = this.a.c;
        e eVar = mz5Var.K1;
        if (eVar instanceof wq6) {
            ((wq6) eVar).k0(mz5Var.h1);
        } else {
            TLRPC.TL_messages_editExportedChatInvite tL_messages_editExportedChatInvite = new TLRPC.TL_messages_editExportedChatInvite();
            tL_messages_editExportedChatInvite.link = mz5Var.h1.link;
            tL_messages_editExportedChatInvite.revoked = true;
            tL_messages_editExportedChatInvite.peer = mj7.s1(mz5Var.a).j1(-mz5Var.W1);
            ConnectionsManager.getInstance(mz5Var.a).sendRequest(tL_messages_editExportedChatInvite, new ez5(this, (byte) 0));
        }
        mz5Var.dismiss();
    }

    @Override
    public final void h() {
        mz5 mz5Var = this.a.c;
        e eVar = mz5Var.K1;
        if (eVar instanceof wq6) {
            ((wq6) eVar).f0(mz5Var.h1);
        } else {
            TLRPC.TL_messages_deleteExportedChatInvite tL_messages_deleteExportedChatInvite = new TLRPC.TL_messages_deleteExportedChatInvite();
            tL_messages_deleteExportedChatInvite.link = mz5Var.h1.link;
            tL_messages_deleteExportedChatInvite.peer = mj7.s1(mz5Var.a).j1(-mz5Var.W1);
            ConnectionsManager.getInstance(mz5Var.a).sendRequest(tL_messages_deleteExportedChatInvite, new ez5(this, (byte) 1));
        }
        mz5Var.dismiss();
    }

    @Override
    public final void g() {
    }
}

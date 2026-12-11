package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class hy5 implements ab6 {
    public final iy5 a;

    public hy5(iy5 iy5Var) {
        this.a = iy5Var;
    }

    @Override
    public final void a() {
        ny5 ny5Var = this.a.c;
        e eVar = ny5Var.K1;
        if (eVar instanceof zp6) {
            zp6 zp6Var = (zp6) eVar;
            TLRPC.TL_chatInviteExported tL_chatInviteExported = ny5Var.h1;
            ob6 ob6Var = new ob6(1, zp6Var.n);
            ob6Var.T = zp6Var.t0;
            ob6Var.e0(tL_chatInviteExported);
            zp6Var.presentFragment(ob6Var);
        } else {
            ob6 ob6Var2 = new ob6(1, ny5Var.W1);
            ob6Var2.e0(ny5Var.h1);
            ob6Var2.T = new gy5(this);
            ny5Var.K1.presentFragment(ob6Var2);
        }
        ny5Var.dismiss();
    }

    @Override
    public final void e() {
        ny5 ny5Var = this.a.c;
        e eVar = ny5Var.K1;
        if (eVar instanceof zp6) {
            ((zp6) eVar).k0(ny5Var.h1);
        } else {
            TLRPC.TL_messages_editExportedChatInvite tL_messages_editExportedChatInvite = new TLRPC.TL_messages_editExportedChatInvite();
            tL_messages_editExportedChatInvite.link = ny5Var.h1.link;
            tL_messages_editExportedChatInvite.revoked = true;
            tL_messages_editExportedChatInvite.peer = li7.s1(ny5Var.a).j1(-ny5Var.W1);
            ConnectionsManager.getInstance(ny5Var.a).sendRequest(tL_messages_editExportedChatInvite, new fy5(this, (byte) 0));
        }
        ny5Var.dismiss();
    }

    @Override
    public final void h() {
        ny5 ny5Var = this.a.c;
        e eVar = ny5Var.K1;
        if (eVar instanceof zp6) {
            ((zp6) eVar).f0(ny5Var.h1);
        } else {
            TLRPC.TL_messages_deleteExportedChatInvite tL_messages_deleteExportedChatInvite = new TLRPC.TL_messages_deleteExportedChatInvite();
            tL_messages_deleteExportedChatInvite.link = ny5Var.h1.link;
            tL_messages_deleteExportedChatInvite.peer = li7.s1(ny5Var.a).j1(-ny5Var.W1);
            ConnectionsManager.getInstance(ny5Var.a).sendRequest(tL_messages_deleteExportedChatInvite, new fy5(this, (byte) 1));
        }
        ny5Var.dismiss();
    }

    @Override
    public final void f() {
    }
}

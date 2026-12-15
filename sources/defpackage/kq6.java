package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class kq6 implements uf9, vd {
    public final wq6 a;

    public kq6(wq6 wq6Var) {
        this.a = wq6Var;
    }

    @Override
    public final boolean c(int i, View view) {
        wq6 wq6Var = this.a;
        if ((i < wq6Var.E || i >= wq6Var.F) && (i < wq6Var.I || i >= wq6Var.J)) {
            return false;
        }
        ((tq6) view).y.callOnClick();
        try {
            view.performHapticFeedback(0, 2);
            return true;
        } catch (Exception unused) {
            return true;
        }
    }

    @Override
    public final void o(de deVar, int i) {
        TLRPC.TL_messages_deleteRevokedExportedChatInvites tL_messages_deleteRevokedExportedChatInvites = new TLRPC.TL_messages_deleteRevokedExportedChatInvites();
        wq6 wq6Var = this.a;
        tL_messages_deleteRevokedExportedChatInvites.peer = wq6Var.getMessagesController().j1(-wq6Var.n);
        long j = wq6Var.f;
        if (j == wq6Var.getUserConfig().e()) {
            tL_messages_deleteRevokedExportedChatInvites.admin_id = wq6Var.getMessagesController().q1(wq6Var.getUserConfig().f());
        } else {
            tL_messages_deleteRevokedExportedChatInvites.admin_id = wq6Var.getMessagesController().o1(j);
        }
        wq6Var.d0 = true;
        wq6Var.getConnectionsManager().sendRequest(tL_messages_deleteRevokedExportedChatInvites, new hq6(wq6Var, (byte) 0));
    }
}

package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class hq6 implements qf9, vd {
    public final tq6 a;

    public hq6(tq6 tq6Var) {
        this.a = tq6Var;
    }

    @Override
    public final boolean c(int i, View view) {
        tq6 tq6Var = this.a;
        if ((i < tq6Var.E || i >= tq6Var.F) && (i < tq6Var.I || i >= tq6Var.J)) {
            return false;
        }
        ((qq6) view).y.callOnClick();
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
        tq6 tq6Var = this.a;
        tL_messages_deleteRevokedExportedChatInvites.peer = tq6Var.getMessagesController().j1(-tq6Var.n);
        long j = tq6Var.f;
        if (j == tq6Var.getUserConfig().e()) {
            tL_messages_deleteRevokedExportedChatInvites.admin_id = tq6Var.getMessagesController().q1(tq6Var.getUserConfig().f());
        } else {
            tL_messages_deleteRevokedExportedChatInvites.admin_id = tq6Var.getMessagesController().o1(j);
        }
        tq6Var.d0 = true;
        tq6Var.getConnectionsManager().sendRequest(tL_messages_deleteRevokedExportedChatInvites, new eq6(tq6Var, (byte) 0));
    }
}

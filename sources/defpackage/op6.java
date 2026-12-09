package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class op6 implements xe9, vd {
    public final aq6 a;

    public op6(aq6 aq6Var) {
        this.a = aq6Var;
    }

    @Override
    public final boolean d(int i, View view) {
        aq6 aq6Var = this.a;
        if ((i < aq6Var.E || i >= aq6Var.F) && (i < aq6Var.I || i >= aq6Var.J)) {
            return false;
        }
        ((xp6) view).y.callOnClick();
        try {
            view.performHapticFeedback(0, 2);
            return true;
        } catch (Exception unused) {
            return true;
        }
    }

    @Override
    public final void m(de deVar, int i) {
        TLRPC.TL_messages_deleteRevokedExportedChatInvites tL_messages_deleteRevokedExportedChatInvites = new TLRPC.TL_messages_deleteRevokedExportedChatInvites();
        aq6 aq6Var = this.a;
        tL_messages_deleteRevokedExportedChatInvites.peer = aq6Var.getMessagesController().j1(-aq6Var.n);
        long j = aq6Var.f;
        if (j == aq6Var.getUserConfig().e()) {
            tL_messages_deleteRevokedExportedChatInvites.admin_id = aq6Var.getMessagesController().q1(aq6Var.getUserConfig().f());
        } else {
            tL_messages_deleteRevokedExportedChatInvites.admin_id = aq6Var.getMessagesController().o1(j);
        }
        aq6Var.d0 = true;
        aq6Var.getConnectionsManager().sendRequest(tL_messages_deleteRevokedExportedChatInvites, new lp6(aq6Var, (byte) 0));
    }
}

package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class vk6 implements b99, ed {
    public final hl6 a;

    public vk6(hl6 hl6Var) {
        this.a = hl6Var;
    }

    @Override
    public final boolean e(int i, View view) {
        hl6 hl6Var = this.a;
        if ((i < hl6Var.E || i >= hl6Var.F) && (i < hl6Var.I || i >= hl6Var.J)) {
            return false;
        }
        ((el6) view).y.callOnClick();
        try {
            view.performHapticFeedback(0, 2);
            return true;
        } catch (Exception unused) {
            return true;
        }
    }

    @Override
    public final void w(hd hdVar, int i) {
        TLRPC.TL_messages_deleteRevokedExportedChatInvites tL_messages_deleteRevokedExportedChatInvites = new TLRPC.TL_messages_deleteRevokedExportedChatInvites();
        hl6 hl6Var = this.a;
        tL_messages_deleteRevokedExportedChatInvites.peer = hl6Var.getMessagesController().j1(-hl6Var.n);
        long j = hl6Var.f;
        if (j == hl6Var.getUserConfig().e()) {
            tL_messages_deleteRevokedExportedChatInvites.admin_id = hl6Var.getMessagesController().q1(hl6Var.getUserConfig().f());
        } else {
            tL_messages_deleteRevokedExportedChatInvites.admin_id = hl6Var.getMessagesController().o1(j);
        }
        hl6Var.d0 = true;
        hl6Var.getConnectionsManager().sendRequest(tL_messages_deleteRevokedExportedChatInvites, new sk6(hl6Var, (byte) 0));
    }
}

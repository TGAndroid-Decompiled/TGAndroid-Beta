package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class mq6 implements wf9, vd {
    public final yq6 a;

    public mq6(yq6 yq6Var) {
        this.a = yq6Var;
    }

    @Override
    public final boolean c(int i, View view) {
        yq6 yq6Var = this.a;
        if ((i < yq6Var.E || i >= yq6Var.F) && (i < yq6Var.I || i >= yq6Var.J)) {
            return false;
        }
        ((vq6) view).y.callOnClick();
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
        yq6 yq6Var = this.a;
        tL_messages_deleteRevokedExportedChatInvites.peer = yq6Var.getMessagesController().j1(-yq6Var.n);
        long j = yq6Var.f;
        if (j == yq6Var.getUserConfig().e()) {
            tL_messages_deleteRevokedExportedChatInvites.admin_id = yq6Var.getMessagesController().q1(yq6Var.getUserConfig().f());
        } else {
            tL_messages_deleteRevokedExportedChatInvites.admin_id = yq6Var.getMessagesController().o1(j);
        }
        yq6Var.d0 = true;
        yq6Var.getConnectionsManager().sendRequest(tL_messages_deleteRevokedExportedChatInvites, new jq6(yq6Var, (byte) 0));
    }
}

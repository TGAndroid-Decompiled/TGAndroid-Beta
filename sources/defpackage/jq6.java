package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class jq6 implements tf9, vd {
    public final vq6 a;

    public jq6(vq6 vq6Var) {
        this.a = vq6Var;
    }

    @Override
    public final boolean c(int i, View view) {
        vq6 vq6Var = this.a;
        if ((i < vq6Var.E || i >= vq6Var.F) && (i < vq6Var.I || i >= vq6Var.J)) {
            return false;
        }
        ((sq6) view).y.callOnClick();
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
        vq6 vq6Var = this.a;
        tL_messages_deleteRevokedExportedChatInvites.peer = vq6Var.getMessagesController().j1(-vq6Var.n);
        long j = vq6Var.f;
        if (j == vq6Var.getUserConfig().e()) {
            tL_messages_deleteRevokedExportedChatInvites.admin_id = vq6Var.getMessagesController().q1(vq6Var.getUserConfig().f());
        } else {
            tL_messages_deleteRevokedExportedChatInvites.admin_id = vq6Var.getMessagesController().o1(j);
        }
        vq6Var.d0 = true;
        vq6Var.getConnectionsManager().sendRequest(tL_messages_deleteRevokedExportedChatInvites, new gq6(vq6Var, (byte) 0));
    }
}

package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class ql6 implements k99, fe {
    public final cm6 a;

    public ql6(cm6 cm6Var) {
        this.a = cm6Var;
    }

    @Override
    public final boolean d(int i, View view) {
        cm6 cm6Var = this.a;
        if ((i < cm6Var.E || i >= cm6Var.F) && (i < cm6Var.I || i >= cm6Var.J)) {
            return false;
        }
        ((zl6) view).y.callOnClick();
        try {
            view.performHapticFeedback(0, 2);
            return true;
        } catch (Exception unused) {
            return true;
        }
    }

    @Override
    public final void v(ie ieVar, int i) {
        TLRPC.TL_messages_deleteRevokedExportedChatInvites tL_messages_deleteRevokedExportedChatInvites = new TLRPC.TL_messages_deleteRevokedExportedChatInvites();
        cm6 cm6Var = this.a;
        tL_messages_deleteRevokedExportedChatInvites.peer = cm6Var.getMessagesController().k1(-cm6Var.n);
        long j = cm6Var.f;
        if (j == cm6Var.getUserConfig().e()) {
            tL_messages_deleteRevokedExportedChatInvites.admin_id = cm6Var.getMessagesController().r1(cm6Var.getUserConfig().f());
        } else {
            tL_messages_deleteRevokedExportedChatInvites.admin_id = cm6Var.getMessagesController().p1(j);
        }
        cm6Var.d0 = true;
        cm6Var.getConnectionsManager().sendRequest(tL_messages_deleteRevokedExportedChatInvites, new nl6(cm6Var, (byte) 0));
    }
}

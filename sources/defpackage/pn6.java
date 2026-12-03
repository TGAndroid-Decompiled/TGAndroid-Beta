package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class pn6 implements bc9, md {
    public final bo6 a;

    public pn6(bo6 bo6Var) {
        this.a = bo6Var;
    }

    @Override
    public final boolean c(int i, View view) {
        bo6 bo6Var = this.a;
        if ((i < bo6Var.E || i >= bo6Var.F) && (i < bo6Var.I || i >= bo6Var.J)) {
            return false;
        }
        ((yn6) view).y.callOnClick();
        try {
            view.performHapticFeedback(0, 2);
            return true;
        } catch (Exception unused) {
            return true;
        }
    }

    @Override
    public final void n(pd pdVar, int i) {
        TLRPC.TL_messages_deleteRevokedExportedChatInvites tL_messages_deleteRevokedExportedChatInvites = new TLRPC.TL_messages_deleteRevokedExportedChatInvites();
        bo6 bo6Var = this.a;
        tL_messages_deleteRevokedExportedChatInvites.peer = bo6Var.getMessagesController().j1(-bo6Var.n);
        long j = bo6Var.f;
        if (j == bo6Var.getUserConfig().e()) {
            tL_messages_deleteRevokedExportedChatInvites.admin_id = bo6Var.getMessagesController().q1(bo6Var.getUserConfig().f());
        } else {
            tL_messages_deleteRevokedExportedChatInvites.admin_id = bo6Var.getMessagesController().o1(j);
        }
        bo6Var.d0 = true;
        bo6Var.getConnectionsManager().sendRequest(tL_messages_deleteRevokedExportedChatInvites, new mn6(bo6Var, (byte) 0));
    }
}

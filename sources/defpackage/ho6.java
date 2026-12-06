package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class ho6 implements sd9, td {
    public final to6 a;

    public ho6(to6 to6Var) {
        this.a = to6Var;
    }

    @Override
    public final boolean d(int i, View view) {
        to6 to6Var = this.a;
        if ((i < to6Var.E || i >= to6Var.F) && (i < to6Var.I || i >= to6Var.J)) {
            return false;
        }
        ((qo6) view).y.callOnClick();
        try {
            view.performHapticFeedback(0, 2);
            return true;
        } catch (Exception unused) {
            return true;
        }
    }

    @Override
    public final void r(wd wdVar, int i) {
        TLRPC.TL_messages_deleteRevokedExportedChatInvites tL_messages_deleteRevokedExportedChatInvites = new TLRPC.TL_messages_deleteRevokedExportedChatInvites();
        to6 to6Var = this.a;
        tL_messages_deleteRevokedExportedChatInvites.peer = to6Var.getMessagesController().j1(-to6Var.n);
        long j = to6Var.f;
        if (j == to6Var.getUserConfig().e()) {
            tL_messages_deleteRevokedExportedChatInvites.admin_id = to6Var.getMessagesController().q1(to6Var.getUserConfig().f());
        } else {
            tL_messages_deleteRevokedExportedChatInvites.admin_id = to6Var.getMessagesController().o1(j);
        }
        to6Var.d0 = true;
        to6Var.getConnectionsManager().sendRequest(tL_messages_deleteRevokedExportedChatInvites, new eo6(to6Var, (byte) 0));
    }
}

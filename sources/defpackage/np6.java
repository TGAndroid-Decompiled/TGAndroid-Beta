package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class np6 implements oe9, ud {
    public final zp6 a;

    public np6(zp6 zp6Var) {
        this.a = zp6Var;
    }

    @Override
    public final boolean d(int i, View view) {
        zp6 zp6Var = this.a;
        if ((i < zp6Var.E || i >= zp6Var.F) && (i < zp6Var.I || i >= zp6Var.J)) {
            return false;
        }
        ((wp6) view).y.callOnClick();
        try {
            view.performHapticFeedback(0, 2);
            return true;
        } catch (Exception unused) {
            return true;
        }
    }

    @Override
    public final void p(ce ceVar, int i) {
        TLRPC.TL_messages_deleteRevokedExportedChatInvites tL_messages_deleteRevokedExportedChatInvites = new TLRPC.TL_messages_deleteRevokedExportedChatInvites();
        zp6 zp6Var = this.a;
        tL_messages_deleteRevokedExportedChatInvites.peer = zp6Var.getMessagesController().j1(-zp6Var.n);
        long j = zp6Var.f;
        if (j == zp6Var.getUserConfig().e()) {
            tL_messages_deleteRevokedExportedChatInvites.admin_id = zp6Var.getMessagesController().q1(zp6Var.getUserConfig().f());
        } else {
            tL_messages_deleteRevokedExportedChatInvites.admin_id = zp6Var.getMessagesController().o1(j);
        }
        zp6Var.d0 = true;
        zp6Var.getConnectionsManager().sendRequest(tL_messages_deleteRevokedExportedChatInvites, new kp6(zp6Var, (byte) 0));
    }
}

package defpackage;

import android.view.View;
import org.telegram.tlgen.TLMethod_messages_deleteRevokedExportedChatInvites;
public final class bx6 implements kn9, we {
    public final nx6 a;

    public bx6(nx6 nx6Var) {
        this.a = nx6Var;
    }

    @Override
    public final boolean d(int i, View view) {
        nx6 nx6Var = this.a;
        if ((i < nx6Var.H || i >= nx6Var.I) && (i < nx6Var.L || i >= nx6Var.M)) {
            return false;
        }
        ((kx6) view).y.callOnClick();
        try {
            view.performHapticFeedback(0, 2);
            return true;
        } catch (Exception unused) {
            return true;
        }
    }

    @Override
    public final void y(ef efVar, int i) {
        TLMethod_messages_deleteRevokedExportedChatInvites tLMethod_messages_deleteRevokedExportedChatInvites = new TLMethod_messages_deleteRevokedExportedChatInvites();
        nx6 nx6Var = this.a;
        tLMethod_messages_deleteRevokedExportedChatInvites.peer = nx6Var.getMessagesController().n1(-nx6Var.n);
        long j = nx6Var.f;
        if (j == nx6Var.getUserConfig().e()) {
            tLMethod_messages_deleteRevokedExportedChatInvites.admin_id = nx6Var.getMessagesController().u1(nx6Var.getUserConfig().f());
        } else {
            tLMethod_messages_deleteRevokedExportedChatInvites.admin_id = nx6Var.getMessagesController().s1(j);
        }
        nx6Var.g0 = true;
        nx6Var.getConnectionsManager().sendRequest(tLMethod_messages_deleteRevokedExportedChatInvites, new yw6(nx6Var, (byte) 0));
    }
}

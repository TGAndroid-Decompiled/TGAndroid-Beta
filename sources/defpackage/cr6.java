package defpackage;

import android.view.View;
import org.telegram.tlgen.TLMethod_messages_deleteRevokedExportedChatInvites;
public final class cr6 implements rh9, vd {
    public final or6 a;

    public cr6(or6 or6Var) {
        this.a = or6Var;
    }

    @Override
    public final boolean e(int i, View view) {
        or6 or6Var = this.a;
        if ((i < or6Var.E || i >= or6Var.F) && (i < or6Var.I || i >= or6Var.J)) {
            return false;
        }
        ((lr6) view).y.callOnClick();
        try {
            view.performHapticFeedback(0, 2);
            return true;
        } catch (Exception unused) {
            return true;
        }
    }

    @Override
    public final void u(de deVar, int i) {
        TLMethod_messages_deleteRevokedExportedChatInvites tLMethod_messages_deleteRevokedExportedChatInvites = new TLMethod_messages_deleteRevokedExportedChatInvites();
        or6 or6Var = this.a;
        tLMethod_messages_deleteRevokedExportedChatInvites.peer = or6Var.getMessagesController().l1(-or6Var.n);
        long j = or6Var.f;
        if (j == or6Var.getUserConfig().e()) {
            tLMethod_messages_deleteRevokedExportedChatInvites.admin_id = or6Var.getMessagesController().s1(or6Var.getUserConfig().f());
        } else {
            tLMethod_messages_deleteRevokedExportedChatInvites.admin_id = or6Var.getMessagesController().q1(j);
        }
        or6Var.d0 = true;
        or6Var.getConnectionsManager().sendRequest(tLMethod_messages_deleteRevokedExportedChatInvites, new zq6(or6Var, (byte) 0));
    }
}

package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class bg2 implements eg2 {
    public final lg2 a;

    public bg2(lg2 lg2Var) {
        this.a = lg2Var;
    }

    @Override
    public final void a(TLRPC.User user) {
        this.a.v0(user);
    }

    @Override
    public final void b(long j) {
        lg2 lg2Var = this.a;
        ef7 messagesController = lg2Var.getMessagesController();
        ArrayList arrayList = lg2Var.F;
        ik6 ik6Var = lg2Var.K;
        TLRPC.User X1 = messagesController.X1(Long.valueOf(j));
        if (X1 != null) {
            hl.e3(new ma2(this, X1, (byte) 16), 200L);
        }
        if (ik6Var.f(j) == null) {
            fg2 z0 = lg2Var.z0();
            TLRPC.TL_channelParticipantAdmin tL_channelParticipantAdmin = new TLRPC.TL_channelParticipantAdmin();
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            tL_channelParticipantAdmin.peer = tL_peerUser;
            tL_peerUser.user_id = X1.id;
            tL_channelParticipantAdmin.date = lg2Var.getConnectionsManager().getCurrentTime();
            tL_channelParticipantAdmin.promoted_by = wec.h(lg2Var.getAccountInstance().a).n;
            arrayList.add(tL_channelParticipantAdmin);
            ik6Var.k(X1.id, tL_channelParticipantAdmin);
            Collections.sort(arrayList, new ta((byte) 26));
            lg2Var.C0(z0);
        }
    }

    @Override
    public final void c(long j, TLObject tLObject) {
        if (tLObject != null) {
            lg2 lg2Var = this.a;
            ik6 ik6Var = lg2Var.K;
            ArrayList arrayList = lg2Var.F;
            if (ik6Var.f(j) == null) {
                fg2 z0 = lg2Var.z0();
                arrayList.add(tLObject);
                lg2Var.K.k(j, tLObject);
                Collections.sort(arrayList, new ta((byte) 26));
                lg2Var.C0(z0);
            }
        }
    }

    @Override
    public final void d(long j) {
    }
}

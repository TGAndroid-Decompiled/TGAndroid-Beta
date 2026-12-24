package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class gk2 implements jk2 {
    public final qk2 a;

    public gk2(qk2 qk2Var) {
        this.a = qk2Var;
    }

    @Override
    public final void a(TLRPC.User user) {
        this.a.E0(user);
    }

    @Override
    public final void b(long j) {
        qk2 qk2Var = this.a;
        pq7 messagesController = qk2Var.getMessagesController();
        ArrayList arrayList = qk2Var.I;
        mv6 mv6Var = qk2Var.N;
        TLRPC.User a2 = messagesController.a2(Long.valueOf(j));
        if (a2 != null) {
            cn.h3(new ke2(this, a2, (byte) 16), 200L);
        }
        if (mv6Var.f(j) == null) {
            kk2 I0 = qk2Var.I0();
            TLRPC.TL_channelParticipantAdmin tL_channelParticipantAdmin = new TLRPC.TL_channelParticipantAdmin();
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            tL_channelParticipantAdmin.peer = tL_peerUser;
            tL_peerUser.user_id = a2.id;
            tL_channelParticipantAdmin.date = qk2Var.getConnectionsManager().getCurrentTime();
            tL_channelParticipantAdmin.promoted_by = hwc.h(qk2Var.getAccountInstance().a).n;
            arrayList.add(tL_channelParticipantAdmin);
            mv6Var.k(a2.id, tL_channelParticipantAdmin);
            Collections.sort(arrayList, new wa((byte) 26));
            qk2Var.L0(I0);
        }
    }

    @Override
    public final void c(long j, TLObject tLObject) {
        if (tLObject != null) {
            qk2 qk2Var = this.a;
            mv6 mv6Var = qk2Var.N;
            ArrayList arrayList = qk2Var.I;
            if (mv6Var.f(j) == null) {
                kk2 I0 = qk2Var.I0();
                arrayList.add(tLObject);
                qk2Var.N.k(j, tLObject);
                Collections.sort(arrayList, new wa((byte) 26));
                qk2Var.L0(I0);
            }
        }
    }

    @Override
    public final void d(long j) {
    }
}

package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class mh2 implements ph2 {
    public final wh2 a;

    public mh2(wh2 wh2Var) {
        this.a = wh2Var;
    }

    @Override
    public final void a(TLRPC.User user) {
        this.a.w0(user);
    }

    @Override
    public final void b(long j) {
        wh2 wh2Var = this.a;
        qh7 messagesController = wh2Var.getMessagesController();
        ArrayList arrayList = wh2Var.F;
        qm6 qm6Var = wh2Var.K;
        TLRPC.User X1 = messagesController.X1(Long.valueOf(j));
        if (X1 != null) {
            ul.f3(new cc2(this, X1, (byte) 15), 200L);
        }
        if (qm6Var.f(j) == null) {
            qh2 A0 = wh2Var.A0();
            TLRPC.TL_channelParticipantAdmin tL_channelParticipantAdmin = new TLRPC.TL_channelParticipantAdmin();
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            tL_channelParticipantAdmin.peer = tL_peerUser;
            tL_peerUser.user_id = X1.id;
            tL_channelParticipantAdmin.date = wh2Var.getConnectionsManager().getCurrentTime();
            tL_channelParticipantAdmin.promoted_by = uic.h(wh2Var.getAccountInstance().a).n;
            arrayList.add(tL_channelParticipantAdmin);
            qm6Var.k(X1.id, tL_channelParticipantAdmin);
            Collections.sort(arrayList, new va((byte) 26));
            wh2Var.D0(A0);
        }
    }

    @Override
    public final void c(long j, TLObject tLObject) {
        if (tLObject != null) {
            wh2 wh2Var = this.a;
            qm6 qm6Var = wh2Var.K;
            ArrayList arrayList = wh2Var.F;
            if (qm6Var.f(j) == null) {
                qh2 A0 = wh2Var.A0();
                arrayList.add(tLObject);
                wh2Var.K.k(j, tLObject);
                Collections.sort(arrayList, new va((byte) 26));
                wh2Var.D0(A0);
            }
        }
    }

    @Override
    public final void d(long j) {
    }
}

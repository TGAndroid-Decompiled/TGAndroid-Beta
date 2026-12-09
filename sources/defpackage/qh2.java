package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class qh2 implements th2 {
    public final ai2 a;

    public qh2(ai2 ai2Var) {
        this.a = ai2Var;
    }

    @Override
    public final void a(TLRPC.User user) {
        this.a.w0(user);
    }

    @Override
    public final void b(long j) {
        ai2 ai2Var = this.a;
        xi7 messagesController = ai2Var.getMessagesController();
        ArrayList arrayList = ai2Var.F;
        wn6 wn6Var = ai2Var.K;
        TLRPC.User X1 = messagesController.X1(Long.valueOf(j));
        if (X1 != null) {
            bm.g3(new dc2(this, X1, (byte) 16), 200L);
        }
        if (wn6Var.f(j) == null) {
            uh2 A0 = ai2Var.A0();
            TLRPC.TL_channelParticipantAdmin tL_channelParticipantAdmin = new TLRPC.TL_channelParticipantAdmin();
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            tL_channelParticipantAdmin.peer = tL_peerUser;
            tL_peerUser.user_id = X1.id;
            tL_channelParticipantAdmin.date = ai2Var.getConnectionsManager().getCurrentTime();
            tL_channelParticipantAdmin.promoted_by = njc.h(ai2Var.getAccountInstance().a).n;
            arrayList.add(tL_channelParticipantAdmin);
            wn6Var.k(X1.id, tL_channelParticipantAdmin);
            Collections.sort(arrayList, new wa((byte) 26));
            ai2Var.D0(A0);
        }
    }

    @Override
    public final void c(long j, TLObject tLObject) {
        if (tLObject != null) {
            ai2 ai2Var = this.a;
            wn6 wn6Var = ai2Var.K;
            ArrayList arrayList = ai2Var.F;
            if (wn6Var.f(j) == null) {
                uh2 A0 = ai2Var.A0();
                arrayList.add(tLObject);
                ai2Var.K.k(j, tLObject);
                Collections.sort(arrayList, new wa((byte) 26));
                ai2Var.D0(A0);
            }
        }
    }

    @Override
    public final void d(long j) {
    }
}

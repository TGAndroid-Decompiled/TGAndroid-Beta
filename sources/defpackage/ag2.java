package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ag2 implements dg2 {
    public final kg2 a;

    public ag2(kg2 kg2Var) {
        this.a = kg2Var;
    }

    @Override
    public final void a(TLRPC.User user) {
        this.a.u0(user);
    }

    @Override
    public final void b(long j) {
        kg2 kg2Var = this.a;
        ce7 messagesController = kg2Var.getMessagesController();
        ArrayList arrayList = kg2Var.F;
        ej6 ej6Var = kg2Var.K;
        TLRPC.User X1 = messagesController.X1(Long.valueOf(j));
        if (X1 != null) {
            gl.e3(new la2(this, X1, (byte) 16), 200L);
        }
        if (ej6Var.f(j) == null) {
            eg2 z0 = kg2Var.z0();
            TLRPC.TL_channelParticipantAdmin tL_channelParticipantAdmin = new TLRPC.TL_channelParticipantAdmin();
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            tL_channelParticipantAdmin.peer = tL_peerUser;
            tL_peerUser.user_id = X1.id;
            tL_channelParticipantAdmin.date = kg2Var.getConnectionsManager().getCurrentTime();
            tL_channelParticipantAdmin.promoted_by = pdc.h(kg2Var.getAccountInstance().a).n;
            arrayList.add(tL_channelParticipantAdmin);
            ej6Var.k(X1.id, tL_channelParticipantAdmin);
            Collections.sort(arrayList, new sa((byte) 26));
            kg2Var.C0(z0);
        }
    }

    @Override
    public final void c(long j, TLObject tLObject) {
        if (tLObject != null) {
            kg2 kg2Var = this.a;
            ej6 ej6Var = kg2Var.K;
            ArrayList arrayList = kg2Var.F;
            if (ej6Var.f(j) == null) {
                eg2 z0 = kg2Var.z0();
                arrayList.add(tLObject);
                kg2Var.K.k(j, tLObject);
                Collections.sort(arrayList, new sa((byte) 26));
                kg2Var.C0(z0);
            }
        }
    }

    @Override
    public final void d(long j) {
    }
}

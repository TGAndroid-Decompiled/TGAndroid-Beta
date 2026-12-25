package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ek2 implements hk2 {
    public final ok2 a;

    public ek2(ok2 ok2Var) {
        this.a = ok2Var;
    }

    @Override
    public final void a(TLRPC.User user) {
        this.a.E0(user);
    }

    @Override
    public final void b(long j) {
        ok2 ok2Var = this.a;
        cq7 messagesController = ok2Var.getMessagesController();
        ArrayList arrayList = ok2Var.I;
        jv6 jv6Var = ok2Var.N;
        TLRPC.User b2 = messagesController.b2(Long.valueOf(j));
        if (b2 != null) {
            cn.h3(new je2(this, b2, (byte) 16), 200L);
        }
        if (jv6Var.f(j) == null) {
            ik2 I0 = ok2Var.I0();
            TLRPC.TL_channelParticipantAdmin tL_channelParticipantAdmin = new TLRPC.TL_channelParticipantAdmin();
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            tL_channelParticipantAdmin.peer = tL_peerUser;
            tL_peerUser.user_id = b2.id;
            tL_channelParticipantAdmin.date = ok2Var.getConnectionsManager().getCurrentTime();
            tL_channelParticipantAdmin.promoted_by = yuc.h(ok2Var.getAccountInstance().a).n;
            arrayList.add(tL_channelParticipantAdmin);
            jv6Var.k(b2.id, tL_channelParticipantAdmin);
            Collections.sort(arrayList, new wa((byte) 26));
            ok2Var.L0(I0);
        }
    }

    @Override
    public final void c(long j, TLObject tLObject) {
        if (tLObject != null) {
            ok2 ok2Var = this.a;
            jv6 jv6Var = ok2Var.N;
            ArrayList arrayList = ok2Var.I;
            if (jv6Var.f(j) == null) {
                ik2 I0 = ok2Var.I0();
                arrayList.add(tLObject);
                ok2Var.N.k(j, tLObject);
                Collections.sort(arrayList, new wa((byte) 26));
                ok2Var.L0(I0);
            }
        }
    }

    @Override
    public final void d(long j) {
    }
}

package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class cj2 implements fj2 {
    public final mj2 a;

    public cj2(mj2 mj2Var) {
        this.a = mj2Var;
    }

    @Override
    public final void a(TLRPC.User user) {
        this.a.E0(user);
    }

    @Override
    public final void b(long j) {
        mj2 mj2Var = this.a;
        ep7 messagesController = mj2Var.getMessagesController();
        ArrayList arrayList = mj2Var.I;
        cu6 cu6Var = mj2Var.N;
        TLRPC.User X1 = messagesController.X1(Long.valueOf(j));
        if (X1 != null) {
            cm.g3(new nd2(this, X1, (byte) 15), 200L);
        }
        if (cu6Var.f(j) == null) {
            gj2 I0 = mj2Var.I0();
            TLRPC.TL_channelParticipantAdmin tL_channelParticipantAdmin = new TLRPC.TL_channelParticipantAdmin();
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            tL_channelParticipantAdmin.peer = tL_peerUser;
            tL_peerUser.user_id = X1.id;
            tL_channelParticipantAdmin.date = mj2Var.getConnectionsManager().getCurrentTime();
            tL_channelParticipantAdmin.promoted_by = ztc.h(mj2Var.getAccountInstance().a).n;
            arrayList.add(tL_channelParticipantAdmin);
            cu6Var.k(X1.id, tL_channelParticipantAdmin);
            Collections.sort(arrayList, new wa((byte) 26));
            mj2Var.L0(I0);
        }
    }

    @Override
    public final void c(long j, TLObject tLObject) {
        if (tLObject != null) {
            mj2 mj2Var = this.a;
            cu6 cu6Var = mj2Var.N;
            ArrayList arrayList = mj2Var.I;
            if (cu6Var.f(j) == null) {
                gj2 I0 = mj2Var.I0();
                arrayList.add(tLObject);
                mj2Var.N.k(j, tLObject);
                Collections.sort(arrayList, new wa((byte) 26));
                mj2Var.L0(I0);
            }
        }
    }

    @Override
    public final void d(long j) {
    }
}

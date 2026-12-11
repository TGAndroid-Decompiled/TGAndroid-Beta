package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ph2 implements sh2 {
    public final zh2 a;

    public ph2(zh2 zh2Var) {
        this.a = zh2Var;
    }

    @Override
    public final void a(TLRPC.User user) {
        this.a.x0(user);
    }

    @Override
    public final void b(long j) {
        zh2 zh2Var = this.a;
        li7 messagesController = zh2Var.getMessagesController();
        ArrayList arrayList = zh2Var.F;
        vn6 vn6Var = zh2Var.K;
        TLRPC.User X1 = messagesController.X1(Long.valueOf(j));
        if (X1 != null) {
            am.g3(new bc2(this, X1, (byte) 16), 200L);
        }
        if (vn6Var.f(j) == null) {
            th2 B0 = zh2Var.B0();
            TLRPC.TL_channelParticipantAdmin tL_channelParticipantAdmin = new TLRPC.TL_channelParticipantAdmin();
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            tL_channelParticipantAdmin.peer = tL_peerUser;
            tL_peerUser.user_id = X1.id;
            tL_channelParticipantAdmin.date = zh2Var.getConnectionsManager().getCurrentTime();
            tL_channelParticipantAdmin.promoted_by = djc.h(zh2Var.getAccountInstance().a).n;
            arrayList.add(tL_channelParticipantAdmin);
            vn6Var.k(X1.id, tL_channelParticipantAdmin);
            Collections.sort(arrayList, new va((byte) 26));
            zh2Var.E0(B0);
        }
    }

    @Override
    public final void c(long j, TLObject tLObject) {
        if (tLObject != null) {
            zh2 zh2Var = this.a;
            vn6 vn6Var = zh2Var.K;
            ArrayList arrayList = zh2Var.F;
            if (vn6Var.f(j) == null) {
                th2 B0 = zh2Var.B0();
                arrayList.add(tLObject);
                zh2Var.K.k(j, tLObject);
                Collections.sort(arrayList, new va((byte) 26));
                zh2Var.E0(B0);
            }
        }
    }

    @Override
    public final void d(long j) {
    }
}

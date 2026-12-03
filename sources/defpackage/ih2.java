package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ih2 implements lh2 {
    public final sh2 a;

    public ih2(sh2 sh2Var) {
        this.a = sh2Var;
    }

    @Override
    public final void a(TLRPC.User user) {
        this.a.w0(user);
    }

    @Override
    public final void b(long j) {
        sh2 sh2Var = this.a;
        ah7 messagesController = sh2Var.getMessagesController();
        ArrayList arrayList = sh2Var.F;
        bm6 bm6Var = sh2Var.K;
        TLRPC.User X1 = messagesController.X1(Long.valueOf(j));
        if (X1 != null) {
            pl.f3(new yb2(this, X1, (byte) 15), 200L);
        }
        if (bm6Var.f(j) == null) {
            mh2 A0 = sh2Var.A0();
            TLRPC.TL_channelParticipantAdmin tL_channelParticipantAdmin = new TLRPC.TL_channelParticipantAdmin();
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            tL_channelParticipantAdmin.peer = tL_peerUser;
            tL_peerUser.user_id = X1.id;
            tL_channelParticipantAdmin.date = sh2Var.getConnectionsManager().getCurrentTime();
            tL_channelParticipantAdmin.promoted_by = ygc.h(sh2Var.getAccountInstance().a).n;
            arrayList.add(tL_channelParticipantAdmin);
            bm6Var.k(X1.id, tL_channelParticipantAdmin);
            Collections.sort(arrayList, new ta((byte) 26));
            sh2Var.D0(A0);
        }
    }

    @Override
    public final void c(long j, TLObject tLObject) {
        if (tLObject != null) {
            sh2 sh2Var = this.a;
            bm6 bm6Var = sh2Var.K;
            ArrayList arrayList = sh2Var.F;
            if (bm6Var.f(j) == null) {
                mh2 A0 = sh2Var.A0();
                arrayList.add(tLObject);
                sh2Var.K.k(j, tLObject);
                Collections.sort(arrayList, new ta((byte) 26));
                sh2Var.D0(A0);
            }
        }
    }

    @Override
    public final void d(long j) {
    }
}

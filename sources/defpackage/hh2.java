package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class hh2 implements kh2 {
    public final rh2 a;

    public hh2(rh2 rh2Var) {
        this.a = rh2Var;
    }

    @Override
    public final void a(TLRPC.User user) {
        this.a.w0(user);
    }

    @Override
    public final void b(long j) {
        rh2 rh2Var = this.a;
        kh7 messagesController = rh2Var.getMessagesController();
        ArrayList arrayList = rh2Var.F;
        lm6 lm6Var = rh2Var.K;
        TLRPC.User X1 = messagesController.X1(Long.valueOf(j));
        if (X1 != null) {
            pl.f3(new xb2(this, X1, (byte) 15), 200L);
        }
        if (lm6Var.f(j) == null) {
            lh2 A0 = rh2Var.A0();
            TLRPC.TL_channelParticipantAdmin tL_channelParticipantAdmin = new TLRPC.TL_channelParticipantAdmin();
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            tL_channelParticipantAdmin.peer = tL_peerUser;
            tL_peerUser.user_id = X1.id;
            tL_channelParticipantAdmin.date = rh2Var.getConnectionsManager().getCurrentTime();
            tL_channelParticipantAdmin.promoted_by = nic.h(rh2Var.getAccountInstance().a).n;
            arrayList.add(tL_channelParticipantAdmin);
            lm6Var.k(X1.id, tL_channelParticipantAdmin);
            Collections.sort(arrayList, new ta((byte) 26));
            rh2Var.D0(A0);
        }
    }

    @Override
    public final void c(long j, TLObject tLObject) {
        if (tLObject != null) {
            rh2 rh2Var = this.a;
            lm6 lm6Var = rh2Var.K;
            ArrayList arrayList = rh2Var.F;
            if (lm6Var.f(j) == null) {
                lh2 A0 = rh2Var.A0();
                arrayList.add(tLObject);
                rh2Var.K.k(j, tLObject);
                Collections.sort(arrayList, new ta((byte) 26));
                rh2Var.D0(A0);
            }
        }
    }

    @Override
    public final void d(long j) {
    }
}

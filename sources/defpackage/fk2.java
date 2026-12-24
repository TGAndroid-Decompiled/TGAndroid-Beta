package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class fk2 implements jk2 {
    public final qk2 a;

    public fk2(qk2 qk2Var) {
        this.a = qk2Var;
    }

    @Override
    public final void c(long j, TLObject tLObject) {
        qk2 qk2Var = this.a;
        mv6 mv6Var = qk2Var.N;
        ArrayList arrayList = qk2Var.I;
        if (mv6Var.f(j) == null) {
            kk2 I0 = qk2Var.I0();
            arrayList.add(tLObject);
            qk2Var.N.k(j, tLObject);
            Collections.sort(arrayList, new wj2(qk2Var, qk2Var.getConnectionsManager().getCurrentTime(), (byte) 0));
            qk2Var.L0(I0);
        }
    }

    @Override
    public final void d(long j) {
        qk2 qk2Var = this.a;
        mv6 mv6Var = qk2Var.N;
        ArrayList arrayList = qk2Var.I;
        if (mv6Var.f(j) == null) {
            kk2 I0 = qk2Var.I0();
            TLRPC.TL_channelParticipantBanned tL_channelParticipantBanned = new TLRPC.TL_channelParticipantBanned();
            if (j > 0) {
                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                tL_channelParticipantBanned.peer = tL_peerUser;
                tL_peerUser.user_id = j;
            } else {
                TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                tL_channelParticipantBanned.peer = tL_peerChannel;
                tL_peerChannel.channel_id = -j;
            }
            tL_channelParticipantBanned.date = qk2Var.getConnectionsManager().getCurrentTime();
            tL_channelParticipantBanned.kicked_by = hwc.h(qk2Var.getAccountInstance().a).n;
            qk2Var.r.kicked_count++;
            arrayList.add(tL_channelParticipantBanned);
            qk2Var.N.k(j, tL_channelParticipantBanned);
            Collections.sort(arrayList, new wj2(qk2Var, qk2Var.getConnectionsManager().getCurrentTime(), (byte) 0));
            qk2Var.L0(I0);
        }
    }

    @Override
    public final void a(TLRPC.User user) {
    }

    @Override
    public final void b(long j) {
    }
}

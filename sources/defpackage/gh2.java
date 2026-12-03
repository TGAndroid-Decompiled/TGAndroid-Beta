package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class gh2 implements kh2 {
    public final rh2 a;

    public gh2(rh2 rh2Var) {
        this.a = rh2Var;
    }

    @Override
    public final void c(long j, TLObject tLObject) {
        rh2 rh2Var = this.a;
        zl6 zl6Var = rh2Var.K;
        ArrayList arrayList = rh2Var.F;
        if (zl6Var.f(j) == null) {
            lh2 A0 = rh2Var.A0();
            arrayList.add(tLObject);
            rh2Var.K.k(j, tLObject);
            Collections.sort(arrayList, new xg2(rh2Var, rh2Var.getConnectionsManager().getCurrentTime(), (byte) 0));
            rh2Var.D0(A0);
        }
    }

    @Override
    public final void d(long j) {
        rh2 rh2Var = this.a;
        zl6 zl6Var = rh2Var.K;
        ArrayList arrayList = rh2Var.F;
        if (zl6Var.f(j) == null) {
            lh2 A0 = rh2Var.A0();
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
            tL_channelParticipantBanned.date = rh2Var.getConnectionsManager().getCurrentTime();
            tL_channelParticipantBanned.kicked_by = xgc.h(rh2Var.getAccountInstance().a).n;
            rh2Var.r.kicked_count++;
            arrayList.add(tL_channelParticipantBanned);
            rh2Var.K.k(j, tL_channelParticipantBanned);
            Collections.sort(arrayList, new xg2(rh2Var, rh2Var.getConnectionsManager().getCurrentTime(), (byte) 0));
            rh2Var.D0(A0);
        }
    }

    @Override
    public final void a(TLRPC.User user) {
    }

    @Override
    public final void b(long j) {
    }
}

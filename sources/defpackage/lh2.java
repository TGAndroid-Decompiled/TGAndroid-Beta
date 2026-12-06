package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class lh2 implements ph2 {
    public final wh2 a;

    public lh2(wh2 wh2Var) {
        this.a = wh2Var;
    }

    @Override
    public final void c(long j, TLObject tLObject) {
        wh2 wh2Var = this.a;
        qm6 qm6Var = wh2Var.K;
        ArrayList arrayList = wh2Var.F;
        if (qm6Var.f(j) == null) {
            qh2 A0 = wh2Var.A0();
            arrayList.add(tLObject);
            wh2Var.K.k(j, tLObject);
            Collections.sort(arrayList, new ch2(wh2Var, wh2Var.getConnectionsManager().getCurrentTime(), (byte) 0));
            wh2Var.D0(A0);
        }
    }

    @Override
    public final void d(long j) {
        wh2 wh2Var = this.a;
        qm6 qm6Var = wh2Var.K;
        ArrayList arrayList = wh2Var.F;
        if (qm6Var.f(j) == null) {
            qh2 A0 = wh2Var.A0();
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
            tL_channelParticipantBanned.date = wh2Var.getConnectionsManager().getCurrentTime();
            tL_channelParticipantBanned.kicked_by = uic.h(wh2Var.getAccountInstance().a).n;
            wh2Var.r.kicked_count++;
            arrayList.add(tL_channelParticipantBanned);
            wh2Var.K.k(j, tL_channelParticipantBanned);
            Collections.sort(arrayList, new ch2(wh2Var, wh2Var.getConnectionsManager().getCurrentTime(), (byte) 0));
            wh2Var.D0(A0);
        }
    }

    @Override
    public final void a(TLRPC.User user) {
    }

    @Override
    public final void b(long j) {
    }
}

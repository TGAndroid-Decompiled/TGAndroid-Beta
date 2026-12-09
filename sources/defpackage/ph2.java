package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ph2 implements th2 {
    public final ai2 a;

    public ph2(ai2 ai2Var) {
        this.a = ai2Var;
    }

    @Override
    public final void c(long j, TLObject tLObject) {
        ai2 ai2Var = this.a;
        wn6 wn6Var = ai2Var.K;
        ArrayList arrayList = ai2Var.F;
        if (wn6Var.f(j) == null) {
            uh2 A0 = ai2Var.A0();
            arrayList.add(tLObject);
            ai2Var.K.k(j, tLObject);
            Collections.sort(arrayList, new gh2(ai2Var, ai2Var.getConnectionsManager().getCurrentTime(), (byte) 0));
            ai2Var.D0(A0);
        }
    }

    @Override
    public final void d(long j) {
        ai2 ai2Var = this.a;
        wn6 wn6Var = ai2Var.K;
        ArrayList arrayList = ai2Var.F;
        if (wn6Var.f(j) == null) {
            uh2 A0 = ai2Var.A0();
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
            tL_channelParticipantBanned.date = ai2Var.getConnectionsManager().getCurrentTime();
            tL_channelParticipantBanned.kicked_by = njc.h(ai2Var.getAccountInstance().a).n;
            ai2Var.r.kicked_count++;
            arrayList.add(tL_channelParticipantBanned);
            ai2Var.K.k(j, tL_channelParticipantBanned);
            Collections.sort(arrayList, new gh2(ai2Var, ai2Var.getConnectionsManager().getCurrentTime(), (byte) 0));
            ai2Var.D0(A0);
        }
    }

    @Override
    public final void a(TLRPC.User user) {
    }

    @Override
    public final void b(long j) {
    }
}

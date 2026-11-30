package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ag2 implements eg2 {
    public final lg2 a;

    public ag2(lg2 lg2Var) {
        this.a = lg2Var;
    }

    @Override
    public final void c(long j, TLObject tLObject) {
        lg2 lg2Var = this.a;
        ik6 ik6Var = lg2Var.K;
        ArrayList arrayList = lg2Var.F;
        if (ik6Var.f(j) == null) {
            fg2 z0 = lg2Var.z0();
            arrayList.add(tLObject);
            lg2Var.K.k(j, tLObject);
            Collections.sort(arrayList, new rf2(lg2Var, lg2Var.getConnectionsManager().getCurrentTime(), (byte) 0));
            lg2Var.C0(z0);
        }
    }

    @Override
    public final void d(long j) {
        lg2 lg2Var = this.a;
        ik6 ik6Var = lg2Var.K;
        ArrayList arrayList = lg2Var.F;
        if (ik6Var.f(j) == null) {
            fg2 z0 = lg2Var.z0();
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
            tL_channelParticipantBanned.date = lg2Var.getConnectionsManager().getCurrentTime();
            tL_channelParticipantBanned.kicked_by = wec.h(lg2Var.getAccountInstance().a).n;
            lg2Var.r.kicked_count++;
            arrayList.add(tL_channelParticipantBanned);
            lg2Var.K.k(j, tL_channelParticipantBanned);
            Collections.sort(arrayList, new rf2(lg2Var, lg2Var.getConnectionsManager().getCurrentTime(), (byte) 0));
            lg2Var.C0(z0);
        }
    }

    @Override
    public final void a(TLRPC.User user) {
    }

    @Override
    public final void b(long j) {
    }
}

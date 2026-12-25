package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class dk2 implements hk2 {
    public final ok2 a;

    public dk2(ok2 ok2Var) {
        this.a = ok2Var;
    }

    @Override
    public final void c(long j, TLObject tLObject) {
        ok2 ok2Var = this.a;
        jv6 jv6Var = ok2Var.N;
        ArrayList arrayList = ok2Var.I;
        if (jv6Var.f(j) == null) {
            ik2 I0 = ok2Var.I0();
            arrayList.add(tLObject);
            ok2Var.N.k(j, tLObject);
            Collections.sort(arrayList, new uj2(ok2Var, ok2Var.getConnectionsManager().getCurrentTime(), (byte) 0));
            ok2Var.L0(I0);
        }
    }

    @Override
    public final void d(long j) {
        ok2 ok2Var = this.a;
        jv6 jv6Var = ok2Var.N;
        ArrayList arrayList = ok2Var.I;
        if (jv6Var.f(j) == null) {
            ik2 I0 = ok2Var.I0();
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
            tL_channelParticipantBanned.date = ok2Var.getConnectionsManager().getCurrentTime();
            tL_channelParticipantBanned.kicked_by = yuc.h(ok2Var.getAccountInstance().a).n;
            ok2Var.r.kicked_count++;
            arrayList.add(tL_channelParticipantBanned);
            ok2Var.N.k(j, tL_channelParticipantBanned);
            Collections.sort(arrayList, new uj2(ok2Var, ok2Var.getConnectionsManager().getCurrentTime(), (byte) 0));
            ok2Var.L0(I0);
        }
    }

    @Override
    public final void a(TLRPC.User user) {
    }

    @Override
    public final void b(long j) {
    }
}

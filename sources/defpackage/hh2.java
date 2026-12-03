package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class hh2 implements lh2 {
    public final sh2 a;

    public hh2(sh2 sh2Var) {
        this.a = sh2Var;
    }

    @Override
    public final void c(long j, TLObject tLObject) {
        sh2 sh2Var = this.a;
        bm6 bm6Var = sh2Var.K;
        ArrayList arrayList = sh2Var.F;
        if (bm6Var.f(j) == null) {
            mh2 A0 = sh2Var.A0();
            arrayList.add(tLObject);
            sh2Var.K.k(j, tLObject);
            Collections.sort(arrayList, new yg2(sh2Var, sh2Var.getConnectionsManager().getCurrentTime(), (byte) 0));
            sh2Var.D0(A0);
        }
    }

    @Override
    public final void d(long j) {
        sh2 sh2Var = this.a;
        bm6 bm6Var = sh2Var.K;
        ArrayList arrayList = sh2Var.F;
        if (bm6Var.f(j) == null) {
            mh2 A0 = sh2Var.A0();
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
            tL_channelParticipantBanned.date = sh2Var.getConnectionsManager().getCurrentTime();
            tL_channelParticipantBanned.kicked_by = ygc.h(sh2Var.getAccountInstance().a).n;
            sh2Var.r.kicked_count++;
            arrayList.add(tL_channelParticipantBanned);
            sh2Var.K.k(j, tL_channelParticipantBanned);
            Collections.sort(arrayList, new yg2(sh2Var, sh2Var.getConnectionsManager().getCurrentTime(), (byte) 0));
            sh2Var.D0(A0);
        }
    }

    @Override
    public final void a(TLRPC.User user) {
    }

    @Override
    public final void b(long j) {
    }
}

package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class oh2 implements sh2 {
    public final zh2 a;

    public oh2(zh2 zh2Var) {
        this.a = zh2Var;
    }

    @Override
    public final void c(long j, TLObject tLObject) {
        zh2 zh2Var = this.a;
        vn6 vn6Var = zh2Var.K;
        ArrayList arrayList = zh2Var.F;
        if (vn6Var.f(j) == null) {
            th2 B0 = zh2Var.B0();
            arrayList.add(tLObject);
            zh2Var.K.k(j, tLObject);
            Collections.sort(arrayList, new fh2(zh2Var, zh2Var.getConnectionsManager().getCurrentTime(), (byte) 0));
            zh2Var.E0(B0);
        }
    }

    @Override
    public final void d(long j) {
        zh2 zh2Var = this.a;
        vn6 vn6Var = zh2Var.K;
        ArrayList arrayList = zh2Var.F;
        if (vn6Var.f(j) == null) {
            th2 B0 = zh2Var.B0();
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
            tL_channelParticipantBanned.date = zh2Var.getConnectionsManager().getCurrentTime();
            tL_channelParticipantBanned.kicked_by = djc.h(zh2Var.getAccountInstance().a).n;
            zh2Var.r.kicked_count++;
            arrayList.add(tL_channelParticipantBanned);
            zh2Var.K.k(j, tL_channelParticipantBanned);
            Collections.sort(arrayList, new fh2(zh2Var, zh2Var.getConnectionsManager().getCurrentTime(), (byte) 0));
            zh2Var.E0(B0);
        }
    }

    @Override
    public final void a(TLRPC.User user) {
    }

    @Override
    public final void b(long j) {
    }
}

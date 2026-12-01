package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class tg2 implements xg2 {
    public final eh2 a;

    public tg2(eh2 eh2Var) {
        this.a = eh2Var;
    }

    @Override
    public final void c(long j, TLObject tLObject) {
        eh2 eh2Var = this.a;
        fl6 fl6Var = eh2Var.K;
        ArrayList arrayList = eh2Var.F;
        if (fl6Var.f(j) == null) {
            yg2 z0 = eh2Var.z0();
            arrayList.add(tLObject);
            eh2Var.K.k(j, tLObject);
            Collections.sort(arrayList, new kg2(eh2Var, eh2Var.getConnectionsManager().getCurrentTime(), (byte) 0));
            eh2Var.C0(z0);
        }
    }

    @Override
    public final void d(long j) {
        eh2 eh2Var = this.a;
        fl6 fl6Var = eh2Var.K;
        ArrayList arrayList = eh2Var.F;
        if (fl6Var.f(j) == null) {
            yg2 z0 = eh2Var.z0();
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
            tL_channelParticipantBanned.date = eh2Var.getConnectionsManager().getCurrentTime();
            tL_channelParticipantBanned.kicked_by = yfc.h(eh2Var.getAccountInstance().a).n;
            eh2Var.r.kicked_count++;
            arrayList.add(tL_channelParticipantBanned);
            eh2Var.K.k(j, tL_channelParticipantBanned);
            Collections.sort(arrayList, new kg2(eh2Var, eh2Var.getConnectionsManager().getCurrentTime(), (byte) 0));
            eh2Var.C0(z0);
        }
    }

    @Override
    public final void a(TLRPC.User user) {
    }

    @Override
    public final void b(long j) {
    }
}

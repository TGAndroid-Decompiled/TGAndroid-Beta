package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class kh2 implements nh2 {
    public final uh2 a;

    public kh2(uh2 uh2Var) {
        this.a = uh2Var;
    }

    @Override
    public final void c(long j, TLObject tLObject) {
        uh2 uh2Var = this.a;
        xo6 xo6Var = uh2Var.N;
        ArrayList arrayList = uh2Var.I;
        if (xo6Var.f(j) == null) {
            oh2 I0 = uh2Var.I0();
            arrayList.add(tLObject);
            uh2Var.N.k(j, tLObject);
            Collections.sort(arrayList, new ah2(uh2Var, uh2Var.getConnectionsManager().getCurrentTime(), (byte) 0));
            uh2Var.L0(I0);
        }
    }

    @Override
    public final void d(long j) {
        uh2 uh2Var = this.a;
        xo6 xo6Var = uh2Var.N;
        ArrayList arrayList = uh2Var.I;
        if (xo6Var.f(j) == null) {
            oh2 I0 = uh2Var.I0();
            TLRPC.TL_channelParticipantBanned tL_channelParticipantBanned = new TLRPC.TL_channelParticipantBanned();
            if (j > 0) {
                ?? tLObject = new TLObject();
                tL_channelParticipantBanned.peer = tLObject;
                tLObject.user_id = j;
            } else {
                ?? tLObject2 = new TLObject();
                tL_channelParticipantBanned.peer = tLObject2;
                tLObject2.channel_id = -j;
            }
            tL_channelParticipantBanned.date = uh2Var.getConnectionsManager().getCurrentTime();
            tL_channelParticipantBanned.kicked_by = b6f.h(uh2Var.getAccountInstance().a).n;
            uh2Var.r.kicked_count++;
            arrayList.add(tL_channelParticipantBanned);
            uh2Var.N.k(j, tL_channelParticipantBanned);
            Collections.sort(arrayList, new ah2(uh2Var, uh2Var.getConnectionsManager().getCurrentTime(), (byte) 0));
            uh2Var.L0(I0);
        }
    }

    @Override
    public final void a(qzc qzcVar) {
    }

    @Override
    public final void b(long j) {
    }
}

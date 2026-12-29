package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class lh2 implements oh2 {
    public final vh2 a;

    public lh2(vh2 vh2Var) {
        this.a = vh2Var;
    }

    @Override
    public final void c(long j, TLObject tLObject) {
        vh2 vh2Var = this.a;
        sp6 sp6Var = vh2Var.N;
        ArrayList arrayList = vh2Var.I;
        if (sp6Var.f(j) == null) {
            ph2 I0 = vh2Var.I0();
            arrayList.add(tLObject);
            vh2Var.N.k(j, tLObject);
            Collections.sort(arrayList, new bh2(vh2Var, vh2Var.getConnectionsManager().getCurrentTime(), (byte) 0));
            vh2Var.L0(I0);
        }
    }

    @Override
    public final void d(long j) {
        vh2 vh2Var = this.a;
        sp6 sp6Var = vh2Var.N;
        ArrayList arrayList = vh2Var.I;
        if (sp6Var.f(j) == null) {
            ph2 I0 = vh2Var.I0();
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
            tL_channelParticipantBanned.date = vh2Var.getConnectionsManager().getCurrentTime();
            tL_channelParticipantBanned.kicked_by = t9f.h(vh2Var.getAccountInstance().a).n;
            vh2Var.r.kicked_count++;
            arrayList.add(tL_channelParticipantBanned);
            vh2Var.N.k(j, tL_channelParticipantBanned);
            Collections.sort(arrayList, new bh2(vh2Var, vh2Var.getConnectionsManager().getCurrentTime(), (byte) 0));
            vh2Var.L0(I0);
        }
    }

    @Override
    public final void a(k2d k2dVar) {
    }

    @Override
    public final void b(long j) {
    }
}

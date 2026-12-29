package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class mh2 implements oh2 {
    public final vh2 a;

    public mh2(vh2 vh2Var) {
        this.a = vh2Var;
    }

    @Override
    public final void a(k2d k2dVar) {
        this.a.E0(k2dVar);
    }

    @Override
    public final void b(long j) {
        vh2 vh2Var = this.a;
        mk7 messagesController = vh2Var.getMessagesController();
        ArrayList arrayList = vh2Var.I;
        sp6 sp6Var = vh2Var.N;
        k2d b2 = messagesController.b2(Long.valueOf(j));
        if (b2 != null) {
            nm.i3(new ac2(this, b2, (byte) 16), 200L);
        }
        if (sp6Var.f(j) == null) {
            ph2 I0 = vh2Var.I0();
            TLRPC.TL_channelParticipantAdmin tL_channelParticipantAdmin = new TLRPC.TL_channelParticipantAdmin();
            ?? tLObject = new TLObject();
            tL_channelParticipantAdmin.peer = tLObject;
            tLObject.user_id = b2.id;
            tL_channelParticipantAdmin.date = vh2Var.getConnectionsManager().getCurrentTime();
            tL_channelParticipantAdmin.promoted_by = t9f.h(vh2Var.getAccountInstance().a).n;
            arrayList.add(tL_channelParticipantAdmin);
            sp6Var.k(b2.id, tL_channelParticipantAdmin);
            Collections.sort(arrayList, new ua((byte) 26));
            vh2Var.L0(I0);
        }
    }

    @Override
    public final void c(long j, TLObject tLObject) {
        if (tLObject != null) {
            vh2 vh2Var = this.a;
            sp6 sp6Var = vh2Var.N;
            ArrayList arrayList = vh2Var.I;
            if (sp6Var.f(j) == null) {
                ph2 I0 = vh2Var.I0();
                arrayList.add(tLObject);
                vh2Var.N.k(j, tLObject);
                Collections.sort(arrayList, new ua((byte) 26));
                vh2Var.L0(I0);
            }
        }
    }

    @Override
    public final void d(long j) {
    }
}

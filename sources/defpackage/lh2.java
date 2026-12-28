package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class lh2 implements nh2 {
    public final uh2 a;

    public lh2(uh2 uh2Var) {
        this.a = uh2Var;
    }

    @Override
    public final void a(qzc qzcVar) {
        this.a.E0(qzcVar);
    }

    @Override
    public final void b(long j) {
        uh2 uh2Var = this.a;
        gj7 messagesController = uh2Var.getMessagesController();
        ArrayList arrayList = uh2Var.I;
        xo6 xo6Var = uh2Var.N;
        qzc b2 = messagesController.b2(Long.valueOf(j));
        if (b2 != null) {
            nm.i3(new zb2(this, b2, (byte) 16), 200L);
        }
        if (xo6Var.f(j) == null) {
            oh2 I0 = uh2Var.I0();
            TLRPC.TL_channelParticipantAdmin tL_channelParticipantAdmin = new TLRPC.TL_channelParticipantAdmin();
            ?? tLObject = new TLObject();
            tL_channelParticipantAdmin.peer = tLObject;
            tLObject.user_id = b2.id;
            tL_channelParticipantAdmin.date = uh2Var.getConnectionsManager().getCurrentTime();
            tL_channelParticipantAdmin.promoted_by = b6f.h(uh2Var.getAccountInstance().a).n;
            arrayList.add(tL_channelParticipantAdmin);
            xo6Var.k(b2.id, tL_channelParticipantAdmin);
            Collections.sort(arrayList, new ua((byte) 26));
            uh2Var.L0(I0);
        }
    }

    @Override
    public final void c(long j, TLObject tLObject) {
        if (tLObject != null) {
            uh2 uh2Var = this.a;
            xo6 xo6Var = uh2Var.N;
            ArrayList arrayList = uh2Var.I;
            if (xo6Var.f(j) == null) {
                oh2 I0 = uh2Var.I0();
                arrayList.add(tLObject);
                uh2Var.N.k(j, tLObject);
                Collections.sort(arrayList, new ua((byte) 26));
                uh2Var.L0(I0);
            }
        }
    }

    @Override
    public final void d(long j) {
    }
}

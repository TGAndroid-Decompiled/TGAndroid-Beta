package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class nf5 implements re, y26 {
    public final tf5 a;

    public nf5(tf5 tf5Var) {
        this.a = tf5Var;
    }

    @Override
    public final void a(g8c g8cVar, boolean z, boolean z2, boolean z3) {
        TLObject O0;
        og5 og5Var = this.a.b;
        oe2 oe2Var = og5Var.S2;
        j5 j5Var = og5Var.m1;
        if (oe2Var != null) {
            boolean z4 = g8cVar instanceof q8c;
            if (z4) {
                O0 = mk7.w1(j5Var.a).b2(Long.valueOf(g8cVar.user_id));
            } else if (g8cVar instanceof m8c) {
                O0 = mk7.w1(j5Var.a).O0(Long.valueOf(g8cVar.chat_id));
            } else {
                O0 = mk7.w1(j5Var.a).O0(Long.valueOf(g8cVar.channel_id));
            }
            TLObject tLObject = O0;
            if (og5Var.S2.k()) {
                og5Var.Y0().k(0L, 37, tLObject, og5Var.R2, null, null);
                if (g8cVar instanceof i8c) {
                    ?? tLObject2 = new TLObject();
                    og5Var.t2 = tLObject2;
                    tLObject2.channel_id = g8cVar.channel_id;
                } else if (z4) {
                    ?? tLObject3 = new TLObject();
                    og5Var.t2 = tLObject3;
                    tLObject3.user_id = g8cVar.user_id;
                } else if (g8cVar instanceof m8c) {
                    ?? tLObject4 = new TLObject();
                    og5Var.t2 = tLObject4;
                    tLObject4.chat_id = g8cVar.chat_id;
                }
                og5Var.Q2 = g8cVar;
                dxb P0 = mk7.w1(j5Var.a).P0(og5Var.V0());
                if (P0 != null) {
                    P0.groupcall_default_join_as = og5Var.t2;
                    boolean z5 = P0 instanceof yxb;
                    int i = P0.flags;
                    if (z5) {
                        P0.flags = i | 32768;
                    } else {
                        P0.flags = i | 67108864;
                    }
                }
                ?? tLMethod = new TLMethod();
                tLMethod.peer = mk7.o1(og5Var.R2);
                tLMethod.join_as = g8cVar;
                ConnectionsManager.getInstance(j5Var.a).sendRequest(tLMethod, new bg1((byte) 2));
                og5Var.A1();
            } else if (VoIPService.getSharedInstance() != null && z) {
                u3c u3cVar = (u3c) og5Var.S2.d.f(dc7.G1(og5Var.t2));
                VoIPService.getSharedInstance().setGroupCallPeer(g8cVar);
                og5Var.u2 = tLObject;
            }
        }
    }

    @Override
    public final void u(ze zeVar, int i) {
        tf5 tf5Var = this.a;
        og5 og5Var = tf5Var.b;
        oe2 oe2Var = og5Var.S2;
        j5 j5Var = og5Var.m1;
        if (oe2Var.k()) {
            int i2 = j5Var.a;
            int i3 = j5Var.a;
            dxb P0 = mk7.w1(i2).P0(og5Var.V0());
            if (P0 != null) {
                P0.flags &= -2097153;
                P0.call = null;
                ex7.f(i3).k(ex7.x2, Long.valueOf(og5Var.V0()), Long.valueOf(og5Var.S2.b.id), Boolean.FALSE);
            }
            ?? tLMethod = new TLMethod();
            oe2 oe2Var2 = og5Var.S2;
            tLMethod.call = oe2Var2.h(oe2Var2.a);
            ConnectionsManager.getInstance(i3).sendRequest(tLMethod, new fg(tf5Var, (byte) 29));
        } else if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(1);
        }
        og5Var.dismiss();
        ex7.e().k(ex7.w2, new Object[0]);
    }
}

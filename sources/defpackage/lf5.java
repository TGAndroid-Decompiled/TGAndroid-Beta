package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class lf5 implements re, x26 {
    public final rf5 a;

    public lf5(rf5 rf5Var) {
        this.a = rf5Var;
    }

    @Override
    public final void a(p5c p5cVar, boolean z, boolean z2, boolean z3) {
        TLObject O0;
        mg5 mg5Var = this.a.b;
        ne2 ne2Var = mg5Var.S2;
        j5 j5Var = mg5Var.m1;
        if (ne2Var != null) {
            boolean z4 = p5cVar instanceof z5c;
            if (z4) {
                O0 = gj7.w1(j5Var.a).b2(Long.valueOf(p5cVar.user_id));
            } else if (p5cVar instanceof v5c) {
                O0 = gj7.w1(j5Var.a).O0(Long.valueOf(p5cVar.chat_id));
            } else {
                O0 = gj7.w1(j5Var.a).O0(Long.valueOf(p5cVar.channel_id));
            }
            TLObject tLObject = O0;
            if (mg5Var.S2.k()) {
                mg5Var.Y0().k(0L, 37, tLObject, mg5Var.R2, null, null);
                if (p5cVar instanceof r5c) {
                    ?? tLObject2 = new TLObject();
                    mg5Var.t2 = tLObject2;
                    tLObject2.channel_id = p5cVar.channel_id;
                } else if (z4) {
                    ?? tLObject3 = new TLObject();
                    mg5Var.t2 = tLObject3;
                    tLObject3.user_id = p5cVar.user_id;
                } else if (p5cVar instanceof v5c) {
                    ?? tLObject4 = new TLObject();
                    mg5Var.t2 = tLObject4;
                    tLObject4.chat_id = p5cVar.chat_id;
                }
                mg5Var.Q2 = p5cVar;
                vub P0 = gj7.w1(j5Var.a).P0(mg5Var.V0());
                if (P0 != null) {
                    P0.groupcall_default_join_as = mg5Var.t2;
                    boolean z5 = P0 instanceof qvb;
                    int i = P0.flags;
                    if (z5) {
                        P0.flags = i | 32768;
                    } else {
                        P0.flags = i | 67108864;
                    }
                }
                ?? tLMethod = new TLMethod();
                tLMethod.peer = gj7.o1(mg5Var.R2);
                tLMethod.join_as = p5cVar;
                ConnectionsManager.getInstance(j5Var.a).sendRequest(tLMethod, new ag1((byte) 2));
                mg5Var.A1();
            } else if (VoIPService.getSharedInstance() != null && z) {
                d1c d1cVar = (d1c) mg5Var.S2.d.f(xa7.G1(mg5Var.t2));
                VoIPService.getSharedInstance().setGroupCallPeer(p5cVar);
                mg5Var.u2 = tLObject;
            }
        }
    }

    @Override
    public final void u(ze zeVar, int i) {
        rf5 rf5Var = this.a;
        mg5 mg5Var = rf5Var.b;
        ne2 ne2Var = mg5Var.S2;
        j5 j5Var = mg5Var.m1;
        if (ne2Var.k()) {
            int i2 = j5Var.a;
            int i3 = j5Var.a;
            vub P0 = gj7.w1(i2).P0(mg5Var.V0());
            if (P0 != null) {
                P0.flags &= -2097153;
                P0.call = null;
                yv7.f(i3).k(yv7.x2, Long.valueOf(mg5Var.V0()), Long.valueOf(mg5Var.S2.b.id), Boolean.FALSE);
            }
            ?? tLMethod = new TLMethod();
            ne2 ne2Var2 = mg5Var.S2;
            tLMethod.call = ne2Var2.h(ne2Var2.a);
            ConnectionsManager.getInstance(i3).sendRequest(tLMethod, new fg(rf5Var, (byte) 29));
        } else if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(1);
        }
        mg5Var.dismiss();
        yv7.e().k(yv7.w2, new Object[0]);
    }
}

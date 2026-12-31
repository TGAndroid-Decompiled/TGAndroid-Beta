package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class sc5 implements te, nz5 {
    public final aa2 a;

    public sc5(aa2 aa2Var) {
        this.a = aa2Var;
    }

    @Override
    public final void a(h4c h4cVar, boolean z, boolean z2, boolean z3) {
        TLObject O0;
        rd5 rd5Var = (rd5) this.a.c;
        ed2 ed2Var = rd5Var.S2;
        l5 l5Var = rd5Var.m1;
        if (ed2Var != null) {
            boolean z4 = h4cVar instanceof r4c;
            if (z4) {
                O0 = gg7.w1(l5Var.a).b2(Long.valueOf(h4cVar.user_id));
            } else if (h4cVar instanceof n4c) {
                O0 = gg7.w1(l5Var.a).O0(Long.valueOf(h4cVar.chat_id));
            } else {
                O0 = gg7.w1(l5Var.a).O0(Long.valueOf(h4cVar.channel_id));
            }
            TLObject tLObject = O0;
            if (rd5Var.S2.k()) {
                rd5Var.Y0().k(0L, 37, tLObject, rd5Var.R2, null, null);
                if (h4cVar instanceof j4c) {
                    ?? tLObject2 = new TLObject();
                    rd5Var.t2 = tLObject2;
                    tLObject2.channel_id = h4cVar.channel_id;
                } else if (z4) {
                    ?? tLObject3 = new TLObject();
                    rd5Var.t2 = tLObject3;
                    tLObject3.user_id = h4cVar.user_id;
                } else if (h4cVar instanceof n4c) {
                    ?? tLObject4 = new TLObject();
                    rd5Var.t2 = tLObject4;
                    tLObject4.chat_id = h4cVar.chat_id;
                }
                rd5Var.Q2 = h4cVar;
                lqb P0 = gg7.w1(l5Var.a).P0(rd5Var.V0());
                if (P0 != null) {
                    P0.groupcall_default_join_as = rd5Var.t2;
                    boolean z5 = P0 instanceof lrb;
                    int i = P0.flags;
                    if (z5) {
                        P0.flags = i | 32768;
                    } else {
                        P0.flags = i | 67108864;
                    }
                }
                ?? tLMethod = new TLMethod();
                tLMethod.peer = gg7.o1(rd5Var.R2);
                tLMethod.join_as = h4cVar;
                ConnectionsManager.getInstance(l5Var.a).sendRequest(tLMethod, new mf1((byte) 2));
                rd5Var.A1();
            } else if (VoIPService.getSharedInstance() != null && z) {
                xyb xybVar = (xyb) rd5Var.S2.d.f(z77.G1(rd5Var.t2));
                VoIPService.getSharedInstance().setGroupCallPeer(h4cVar);
                rd5Var.u2 = tLObject;
            }
        }
    }

    @Override
    public final void q(bf bfVar, int i) {
        aa2 aa2Var = this.a;
        rd5 rd5Var = (rd5) aa2Var.c;
        ed2 ed2Var = rd5Var.S2;
        l5 l5Var = rd5Var.m1;
        if (ed2Var.k()) {
            int i2 = l5Var.a;
            int i3 = l5Var.a;
            lqb P0 = gg7.w1(i2).P0(rd5Var.V0());
            if (P0 != null) {
                P0.flags &= -2097153;
                P0.call = null;
                ws7.f(i3).k(ws7.x2, Long.valueOf(rd5Var.V0()), Long.valueOf(rd5Var.S2.b.id), Boolean.FALSE);
            }
            ?? tLMethod = new TLMethod();
            ed2 ed2Var2 = rd5Var.S2;
            tLMethod.call = ed2Var2.h(ed2Var2.a);
            ConnectionsManager.getInstance(i3).sendRequest(tLMethod, new hg(aa2Var, (byte) 29));
        } else if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(1);
        }
        rd5Var.dismiss();
        ws7.e().k(ws7.w2, new Object[0]);
    }
}

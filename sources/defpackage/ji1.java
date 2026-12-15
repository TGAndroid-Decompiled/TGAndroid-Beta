package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stories;
public final class ji1 {
    public final mj7 a;
    public final ConnectionsManager b;

    public ji1(int i) {
        this.a = mj7.s1(i);
        this.b = ConnectionsManager.getInstance(i);
    }

    public final void a(long j, zmc zmcVar) {
        TL_stories.TL_premium_getBoostsStatus tL_premium_getBoostsStatus = new TL_stories.TL_premium_getBoostsStatus();
        tL_premium_getBoostsStatus.peer = this.a.j1(j);
        this.b.sendRequest(tL_premium_getBoostsStatus, new gi1(zmcVar, (byte) 0));
    }

    public final void b(long j, TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, zmc zmcVar) {
        ii1 ii1Var = new ii1();
        mj7 mj7Var = this.a;
        mj7Var.y1(j);
        ii1Var.j = j;
        ii1Var.k = mj7Var.M0(Long.valueOf(-j));
        rd rdVar = new rd(ii1Var, tL_premium_boostsStatus, zmcVar, (byte) 7);
        y0 y0Var = new y0(ii1Var, zmcVar, (byte) 14);
        ConnectionsManager.getInstance(glc.t0).sendRequest(new TL_stories.TL_premium_getMyBoosts(), new oo0((zmc) y0Var, mj7.s1(glc.t0), (zmc) rdVar, (byte) 1));
    }
}

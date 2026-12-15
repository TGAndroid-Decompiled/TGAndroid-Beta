package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stories;
public final class ji1 {
    public final ij7 a;
    public final ConnectionsManager b;

    public ji1(int i) {
        this.a = ij7.s1(i);
        this.b = ConnectionsManager.getInstance(i);
    }

    public final void a(long j, qmc qmcVar) {
        TL_stories.TL_premium_getBoostsStatus tL_premium_getBoostsStatus = new TL_stories.TL_premium_getBoostsStatus();
        tL_premium_getBoostsStatus.peer = this.a.j1(j);
        this.b.sendRequest(tL_premium_getBoostsStatus, new gi1(qmcVar, (byte) 0));
    }

    public final void b(long j, TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, qmc qmcVar) {
        ii1 ii1Var = new ii1();
        ij7 ij7Var = this.a;
        ij7Var.y1(j);
        ii1Var.j = j;
        ii1Var.k = ij7Var.M0(Long.valueOf(-j));
        rd rdVar = new rd(ii1Var, tL_premium_boostsStatus, qmcVar, (byte) 7);
        y0 y0Var = new y0(ii1Var, qmcVar, (byte) 14);
        ConnectionsManager.getInstance(wkc.t0).sendRequest(new TL_stories.TL_premium_getMyBoosts(), new oo0((qmc) y0Var, ij7.s1(wkc.t0), (qmc) rdVar, (byte) 1));
    }
}

package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stories;
public final class ji1 {
    public final lj7 a;
    public final ConnectionsManager b;

    public ji1(int i) {
        this.a = lj7.s1(i);
        this.b = ConnectionsManager.getInstance(i);
    }

    public final void a(long j, xmc xmcVar) {
        TL_stories.TL_premium_getBoostsStatus tL_premium_getBoostsStatus = new TL_stories.TL_premium_getBoostsStatus();
        tL_premium_getBoostsStatus.peer = this.a.j1(j);
        this.b.sendRequest(tL_premium_getBoostsStatus, new gi1(xmcVar, (byte) 0));
    }

    public final void b(long j, TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, xmc xmcVar) {
        ii1 ii1Var = new ii1();
        lj7 lj7Var = this.a;
        lj7Var.y1(j);
        ii1Var.j = j;
        ii1Var.k = lj7Var.M0(Long.valueOf(-j));
        rd rdVar = new rd(ii1Var, tL_premium_boostsStatus, xmcVar, (byte) 7);
        y0 y0Var = new y0(ii1Var, xmcVar, (byte) 14);
        ConnectionsManager.getInstance(dlc.t0).sendRequest(new TL_stories.TL_premium_getMyBoosts(), new oo0((xmc) y0Var, lj7.s1(dlc.t0), (xmc) rdVar, (byte) 1));
    }
}

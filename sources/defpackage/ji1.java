package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stories;
public final class ji1 {
    public final oj7 a;
    public final ConnectionsManager b;

    public ji1(int i) {
        this.a = oj7.s1(i);
        this.b = ConnectionsManager.getInstance(i);
    }

    public final void a(long j, cnc cncVar) {
        TL_stories.TL_premium_getBoostsStatus tL_premium_getBoostsStatus = new TL_stories.TL_premium_getBoostsStatus();
        tL_premium_getBoostsStatus.peer = this.a.j1(j);
        this.b.sendRequest(tL_premium_getBoostsStatus, new gi1(cncVar, (byte) 0));
    }

    public final void b(long j, TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, cnc cncVar) {
        ii1 ii1Var = new ii1();
        oj7 oj7Var = this.a;
        oj7Var.y1(j);
        ii1Var.j = j;
        ii1Var.k = oj7Var.M0(Long.valueOf(-j));
        rd rdVar = new rd(ii1Var, tL_premium_boostsStatus, cncVar, (byte) 7);
        y0 y0Var = new y0(ii1Var, cncVar, (byte) 14);
        ConnectionsManager.getInstance(ilc.t0).sendRequest(new TL_stories.TL_premium_getMyBoosts(), new oo0((cnc) y0Var, oj7.s1(ilc.t0), (cnc) rdVar, (byte) 1));
    }
}

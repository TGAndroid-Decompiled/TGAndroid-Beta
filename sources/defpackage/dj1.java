package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stories;
public final class dj1 {
    public final ep7 a;
    public final ConnectionsManager b;

    public dj1(int i) {
        this.a = ep7.s1(i);
        this.b = ConnectionsManager.getInstance(i);
    }

    public final void a(long j, yvc yvcVar) {
        TL_stories.TL_premium_getBoostsStatus tL_premium_getBoostsStatus = new TL_stories.TL_premium_getBoostsStatus();
        tL_premium_getBoostsStatus.peer = this.a.j1(j);
        this.b.sendRequest(tL_premium_getBoostsStatus, new aj1(yvcVar, (byte) 0));
    }

    public final void b(long j, TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, yvc yvcVar) {
        cj1 cj1Var = new cj1();
        ep7 ep7Var = this.a;
        ep7Var.y1(j);
        cj1Var.j = j;
        cj1Var.k = ep7Var.M0(Long.valueOf(-j));
        sd sdVar = new sd(cj1Var, tL_premium_boostsStatus, yvcVar, (byte) 7);
        x0 x0Var = new x0(cj1Var, yvcVar, (byte) 14);
        ConnectionsManager.getInstance(ztc.w0).sendRequest(new TL_stories.TL_premium_getMyBoosts(), new ep0((yvc) x0Var, ep7.s1(ztc.w0), (yvc) sdVar, (byte) 1));
    }
}

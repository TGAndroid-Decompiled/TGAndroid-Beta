package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stories;
public final class ei1 {
    public final qh7 a;
    public final ConnectionsManager b;

    public ei1(int i) {
        this.a = qh7.s1(i);
        this.b = ConnectionsManager.getInstance(i);
    }

    public final void a(long j, mkc mkcVar) {
        TL_stories.TL_premium_getBoostsStatus tL_premium_getBoostsStatus = new TL_stories.TL_premium_getBoostsStatus();
        tL_premium_getBoostsStatus.peer = this.a.j1(j);
        this.b.sendRequest(tL_premium_getBoostsStatus, new bi1(mkcVar, (byte) 0));
    }

    public final void b(long j, TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, mkc mkcVar) {
        di1 di1Var = new di1();
        qh7 qh7Var = this.a;
        qh7Var.y1(j);
        di1Var.j = j;
        di1Var.k = qh7Var.M0(Long.valueOf(-j));
        yt ytVar = new yt(di1Var, tL_premium_boostsStatus, mkcVar, (byte) 6);
        y0 y0Var = new y0(di1Var, mkcVar, (byte) 13);
        ConnectionsManager.getInstance(uic.t0).sendRequest(new TL_stories.TL_premium_getMyBoosts(), new io0((mkc) y0Var, qh7.s1(uic.t0), (mkc) ytVar, (byte) 1));
    }
}

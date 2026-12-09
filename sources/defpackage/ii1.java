package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stories;
public final class ii1 {
    public final xi7 a;
    public final ConnectionsManager b;

    public ii1(int i) {
        this.a = xi7.s1(i);
        this.b = ConnectionsManager.getInstance(i);
    }

    public final void a(long j, glc glcVar) {
        TL_stories.TL_premium_getBoostsStatus tL_premium_getBoostsStatus = new TL_stories.TL_premium_getBoostsStatus();
        tL_premium_getBoostsStatus.peer = this.a.j1(j);
        this.b.sendRequest(tL_premium_getBoostsStatus, new fi1(glcVar, (byte) 0));
    }

    public final void b(long j, TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, glc glcVar) {
        hi1 hi1Var = new hi1();
        xi7 xi7Var = this.a;
        xi7Var.y1(j);
        hi1Var.j = j;
        hi1Var.k = xi7Var.M0(Long.valueOf(-j));
        rd rdVar = new rd(hi1Var, tL_premium_boostsStatus, glcVar, (byte) 7);
        y0 y0Var = new y0(hi1Var, glcVar, (byte) 14);
        ConnectionsManager.getInstance(njc.t0).sendRequest(new TL_stories.TL_premium_getMyBoosts(), new no0((glc) y0Var, xi7.s1(njc.t0), (glc) rdVar, (byte) 1));
    }
}

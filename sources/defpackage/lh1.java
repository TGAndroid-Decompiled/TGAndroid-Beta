package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stories;
public final class lh1 {
    public final fg7 a;
    public final ConnectionsManager b;

    public lh1(int i) {
        this.a = fg7.s1(i);
        this.b = ConnectionsManager.getInstance(i);
    }

    public final void a(long j, vhc vhcVar) {
        TL_stories.TL_premium_getBoostsStatus tL_premium_getBoostsStatus = new TL_stories.TL_premium_getBoostsStatus();
        tL_premium_getBoostsStatus.peer = this.a.j1(j);
        this.b.sendRequest(tL_premium_getBoostsStatus, new ih1(vhcVar, (byte) 0));
    }

    public final void b(long j, TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, vhc vhcVar) {
        kh1 kh1Var = new kh1();
        fg7 fg7Var = this.a;
        fg7Var.y1(j);
        kh1Var.j = j;
        kh1Var.k = fg7Var.M0(Long.valueOf(-j));
        et etVar = new et(kh1Var, tL_premium_boostsStatus, vhcVar, (byte) 6);
        y0 y0Var = new y0(kh1Var, vhcVar, (byte) 13);
        ConnectionsManager.getInstance(dgc.t0).sendRequest(new TL_stories.TL_premium_getMyBoosts(), new qn0((vhc) y0Var, fg7.s1(dgc.t0), (vhc) etVar, (byte) 1));
    }
}

package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stories;
public final class gi1 {
    public final li7 a;
    public final ConnectionsManager b;

    public gi1(int i) {
        this.a = li7.s1(i);
        this.b = ConnectionsManager.getInstance(i);
    }

    public final void a(long j, xkc xkcVar) {
        TL_stories.TL_premium_getBoostsStatus tL_premium_getBoostsStatus = new TL_stories.TL_premium_getBoostsStatus();
        tL_premium_getBoostsStatus.peer = this.a.j1(j);
        this.b.sendRequest(tL_premium_getBoostsStatus, new di1(xkcVar, (byte) 0));
    }

    public final void b(long j, TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, xkc xkcVar) {
        fi1 fi1Var = new fi1();
        li7 li7Var = this.a;
        li7Var.y1(j);
        fi1Var.j = j;
        fi1Var.k = li7Var.M0(Long.valueOf(-j));
        qd qdVar = new qd(fi1Var, tL_premium_boostsStatus, xkcVar, (byte) 7);
        y0 y0Var = new y0(fi1Var, xkcVar, (byte) 14);
        ConnectionsManager.getInstance(djc.t0).sendRequest(new TL_stories.TL_premium_getMyBoosts(), new oo0((xkc) y0Var, li7.s1(djc.t0), (xkc) qdVar, (byte) 1));
    }
}

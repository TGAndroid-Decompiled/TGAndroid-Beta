package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_premium_getBoostsStatus;
import org.telegram.tlgen.TLMethod_premium_getMyBoosts;
public final class gi1 {
    public final pk7 a;
    public final ConnectionsManager b;

    public gi1(int i) {
        this.a = pk7.u1(i);
        this.b = ConnectionsManager.getInstance(i);
    }

    public final void a(long j, cqc cqcVar) {
        TLMethod_premium_getBoostsStatus tLMethod_premium_getBoostsStatus = new TLMethod_premium_getBoostsStatus();
        tLMethod_premium_getBoostsStatus.peer = this.a.l1(j);
        this.b.sendRequest(tLMethod_premium_getBoostsStatus, new di1(cqcVar, (byte) 0));
    }

    public final void b(long j, TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, cqc cqcVar) {
        fi1 fi1Var = new fi1();
        pk7 pk7Var = this.a;
        pk7Var.A1(j);
        fi1Var.j = j;
        fi1Var.k = pk7Var.M0(Long.valueOf(-j));
        rd rdVar = new rd(fi1Var, tL_premium_boostsStatus, cqcVar, (byte) 7);
        y0 y0Var = new y0(fi1Var, cqcVar, (byte) 14);
        ConnectionsManager.getInstance(znc.t0).sendRequest(new TLMethod_premium_getMyBoosts(), new mo0((cqc) y0Var, pk7.u1(znc.t0), (cqc) rdVar, (byte) 1));
    }
}

package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_premium_getBoostsStatus;
import org.telegram.tlgen.TLMethod_premium_getMyBoosts;
public final class bk1 {
    public final pq7 a;
    public final ConnectionsManager b;

    public bk1(int i) {
        this.a = pq7.v1(i);
        this.b = ConnectionsManager.getInstance(i);
    }

    public final void a(long j, kyc kycVar) {
        TLMethod_premium_getBoostsStatus tLMethod_premium_getBoostsStatus = new TLMethod_premium_getBoostsStatus();
        tLMethod_premium_getBoostsStatus.peer = this.a.m1(j);
        this.b.sendRequest(tLMethod_premium_getBoostsStatus, new yj1(kycVar, (byte) 0));
    }

    public final void b(long j, TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, kyc kycVar) {
        ak1 ak1Var = new ak1();
        pq7 pq7Var = this.a;
        pq7Var.B1(j);
        ak1Var.j = j;
        ak1Var.k = pq7Var.N0(Long.valueOf(-j));
        se seVar = new se(ak1Var, tL_premium_boostsStatus, kycVar, (byte) 7);
        x0 x0Var = new x0(ak1Var, kycVar, (byte) 15);
        ConnectionsManager.getInstance(hwc.w0).sendRequest(new TLMethod_premium_getMyBoosts(), new eq0((kyc) x0Var, pq7.v1(hwc.w0), (kyc) seVar, (byte) 1));
    }
}

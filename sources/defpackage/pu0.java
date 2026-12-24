package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tlgen.TLMethod_bots_getAdminedBots;
import org.telegram.tlgen.TLMethod_channels_getAdminedPublicChannels;
import org.telegram.tlgen.TLMethod_payments_getConnectedStarRefBot;
import org.telegram.tlgen.TLMethod_payments_getStarsRevenueStats;
import org.telegram.tlgen.TLMethod_payments_getStarsTransactions;
public final class pu0 {
    public static volatile pu0[] m = new pu0[4];
    public static final Object[] n = new Object[4];
    public final int a;
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();
    public final HashMap e = new HashMap();
    public final HashMap f = new HashMap();
    public final HashMap g = new HashMap();
    public final HashMap h = new HashMap();
    public boolean i;
    public ArrayList j;
    public boolean k;
    public ArrayList l;

    static {
        for (int i = 0; i < 4; i++) {
            n[i] = new Object();
        }
    }

    public pu0(int i) {
        this.a = i;
    }

    public static pu0 g(int i) {
        pu0 pu0Var;
        pu0 pu0Var2 = m[i];
        if (pu0Var2 == null) {
            synchronized (n[i]) {
                pu0Var = m[i];
                if (pu0Var == null) {
                    pu0[] pu0VarArr = m;
                    pu0 pu0Var3 = new pu0(i);
                    pu0VarArr[i] = pu0Var3;
                    pu0Var = pu0Var3;
                }
            }
            return pu0Var;
        }
        return pu0Var2;
    }

    public final boolean a(long j) {
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        TLRPC.TL_payments_starsRevenueStats h = h(j, false);
        if (h == null || (tL_starsRevenueStatus = h.status) == null || (tL_starsRevenueStatus.available_balance.amount <= 0 && tL_starsRevenueStatus.overall_revenue.amount <= 0 && tL_starsRevenueStatus.current_balance.amount <= 0)) {
            return false;
        }
        return true;
    }

    public final boolean b(long j) {
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        TLRPC.TL_payments_starsRevenueStats j2 = j(j, false);
        if (j2 == null || (tL_starsRevenueStatus = j2.status) == null || (tL_starsRevenueStatus.current_balance.amount <= 0 && tL_starsRevenueStatus.available_balance.amount <= 0 && tL_starsRevenueStatus.overall_revenue.amount <= 0)) {
            return false;
        }
        return true;
    }

    public final TL_stars.StarsAmount c(long j) {
        TLRPC.TL_payments_starsRevenueStats h = h(j, false);
        if (h == null) {
            return TL_stars.StarsAmount.ofStars(0L);
        }
        return h.status.current_balance;
    }

    public final mu0 d(long j) {
        Long valueOf = Long.valueOf(j);
        HashMap hashMap = this.g;
        mu0 mu0Var = (mu0) hashMap.get(valueOf);
        if (mu0Var == null) {
            Long valueOf2 = Long.valueOf(j);
            mu0 mu0Var2 = new mu0(this.a, j);
            hashMap.put(valueOf2, mu0Var2);
            return mu0Var2;
        }
        return mu0Var;
    }

    public final nu0 e(long j) {
        Long valueOf = Long.valueOf(j);
        HashMap hashMap = this.h;
        nu0 nu0Var = (nu0) hashMap.get(valueOf);
        if (nu0Var == null) {
            Long valueOf2 = Long.valueOf(j);
            nu0 nu0Var2 = new nu0(this.a, j);
            hashMap.put(valueOf2, nu0Var2);
            return nu0Var2;
        }
        return nu0Var;
    }

    public final void f(Context context, long j, long j2, cqc cqcVar) {
        mu0 mu0Var = (mu0) this.g.get(Long.valueOf(j));
        if (mu0Var != null) {
            ArrayList arrayList = mu0Var.e;
            for (int i = 0; i < arrayList.size(); i++) {
                if (!((TL_payments.connectedBotStarRef) arrayList.get(i)).revoked && ((TL_payments.connectedBotStarRef) arrayList.get(i)).bot_id == j2) {
                    cqcVar.a((TL_payments.connectedBotStarRef) arrayList.get(i));
                    return;
                }
            }
        }
        de deVar = new de(3, null, context);
        TLMethod_payments_getConnectedStarRefBot tLMethod_payments_getConnectedStarRefBot = new TLMethod_payments_getConnectedStarRefBot();
        int i2 = this.a;
        tLMethod_payments_getConnectedStarRefBot.peer = pk7.u1(i2).l1(j);
        tLMethod_payments_getConnectedStarRefBot.bot = pk7.u1(i2).q1(j2);
        int sendRequest = ConnectionsManager.getInstance(i2).sendRequest(tLMethod_payments_getConnectedStarRefBot, new ku0(this, deVar, j2, cqcVar, (byte) 0));
        deVar.j0 = true;
        deVar.setOnCancelListener(new lu0(this, sendRequest, (byte) 0));
        deVar.r(200L);
    }

    public final TLRPC.TL_payments_starsRevenueStats h(long j, boolean z) {
        Long l = (Long) this.b.get(Long.valueOf(j));
        TLRPC.TL_payments_starsRevenueStats tL_payments_starsRevenueStats = (TLRPC.TL_payments_starsRevenueStats) this.c.get(Long.valueOf(j));
        if (l != null && System.currentTimeMillis() - l.longValue() <= 300000 && !z) {
            return tL_payments_starsRevenueStats;
        }
        TLMethod_payments_getStarsRevenueStats tLMethod_payments_getStarsRevenueStats = new TLMethod_payments_getStarsRevenueStats();
        tLMethod_payments_getStarsRevenueStats.dark = p0c.I.o();
        int i = this.a;
        tLMethod_payments_getStarsRevenueStats.peer = pk7.u1(i).l1(j);
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_payments_getStarsRevenueStats, new gu0(this, j, (byte) 0));
        return tL_payments_starsRevenueStats;
    }

    public final long i(long j) {
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        TL_stars.StarsAmount starsAmount;
        TLRPC.TL_payments_starsRevenueStats j2 = j(j, false);
        if (j2 != null && (tL_starsRevenueStatus = j2.status) != null && (starsAmount = tL_starsRevenueStatus.current_balance) != null) {
            return starsAmount.amount;
        }
        return 0L;
    }

    public final TLRPC.TL_payments_starsRevenueStats j(long j, boolean z) {
        int i;
        Long l = (Long) this.d.get(Long.valueOf(j));
        TLRPC.TL_payments_starsRevenueStats tL_payments_starsRevenueStats = (TLRPC.TL_payments_starsRevenueStats) this.e.get(Long.valueOf(j));
        if (l != null && System.currentTimeMillis() - l.longValue() <= 300000 && !z) {
            return tL_payments_starsRevenueStats;
        }
        TLMethod_payments_getStarsRevenueStats tLMethod_payments_getStarsRevenueStats = new TLMethod_payments_getStarsRevenueStats();
        tLMethod_payments_getStarsRevenueStats.ton = true;
        tLMethod_payments_getStarsRevenueStats.dark = p0c.I.o();
        int i2 = this.a;
        tLMethod_payments_getStarsRevenueStats.peer = pk7.u1(i2).l1(j);
        TLRPC.ChatFull N0 = pk7.u1(i2).N0(-j);
        if (N0 != null) {
            i = N0.stats_dc;
        } else {
            i = Integer.MAX_VALUE;
        }
        ConnectionsManager.getInstance(i2).sendRequest(tLMethod_payments_getStarsRevenueStats, new gu0(this, j, (byte) 1), null, null, 0, i, 1, true);
        return tL_payments_starsRevenueStats;
    }

    public final ou0 k(long j) {
        Long valueOf = Long.valueOf(j);
        HashMap hashMap = this.f;
        ou0 ou0Var = (ou0) hashMap.get(valueOf);
        if (ou0Var == null) {
            Long valueOf2 = Long.valueOf(j);
            ou0 ou0Var2 = new ou0();
            hashMap.put(valueOf2, ou0Var2);
            return ou0Var2;
        }
        return ou0Var;
    }

    public final void l(long j) {
        ou0 k = k(j);
        boolean[] zArr = k.d;
        for (int i = 0; i < 3; i++) {
            if (!zArr[i]) {
                k.a[i].clear();
                k.c[i] = null;
                zArr[i] = false;
                k.e[i] = false;
                p(i, j);
            }
        }
    }

    public final boolean m(long j) {
        if (j(j, false) == null) {
            return false;
        }
        return true;
    }

    public final void n() {
        if (!this.i && this.j == null) {
            this.i = true;
            ConnectionsManager.getInstance(this.a).sendRequest(new TLMethod_bots_getAdminedBots(), new ju0(this, (byte) 1));
        }
    }

    public final void o() {
        if (!this.k && this.l == null) {
            this.k = true;
            ConnectionsManager.getInstance(this.a).sendRequest(new TLMethod_channels_getAdminedPublicChannels(), new ju0(this, (byte) 0));
        }
    }

    public final void p(int i, long j) {
        boolean z;
        ou0 k = k(j);
        boolean[] zArr = k.d;
        if (!zArr[i] && !k.e[i]) {
            boolean z2 = true;
            zArr[i] = true;
            TLMethod_payments_getStarsTransactions tLMethod_payments_getStarsTransactions = new TLMethod_payments_getStarsTransactions();
            int i2 = this.a;
            tLMethod_payments_getStarsTransactions.peer = pk7.u1(i2).l1(j);
            if (i == 1) {
                z = true;
            } else {
                z = false;
            }
            tLMethod_payments_getStarsTransactions.inbound = z;
            if (i != 2) {
                z2 = false;
            }
            tLMethod_payments_getStarsTransactions.outbound = z2;
            String str = k.c[i];
            tLMethod_payments_getStarsTransactions.offset = str;
            if (str == null) {
                tLMethod_payments_getStarsTransactions.offset = "";
            }
            tLMethod_payments_getStarsTransactions.limit = 50;
            ConnectionsManager.getInstance(i2).sendRequest(tLMethod_payments_getStarsTransactions, new ah(this, k, i, j, (byte) 1));
        }
    }

    public final void q(TL_update.TL_updateStarsRevenueStatus tL_updateStarsRevenueStatus) {
        long n2 = qi3.n(tL_updateStarsRevenueStatus.peer);
        if (n2 < 0) {
            sk1 sk1Var = sk1.t1;
            if (sk1Var != null && sk1Var.p0 == qi3.n(tL_updateStarsRevenueStatus.peer)) {
                sk1 sk1Var2 = sk1.t1;
                TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus = tL_updateStarsRevenueStatus.status;
                sk1Var2.M(tL_starsRevenueStatus.current_balance instanceof TL_stars.TL_starsTonAmount, tL_starsRevenueStatus);
                sk1.t1.K();
                return;
            }
            return;
        }
        TLRPC.TL_payments_starsRevenueStats h = h(n2, true);
        if (h != null) {
            h.status = tL_updateStarsRevenueStatus.status;
            xw7.f(this.a).k(xw7.I3, Long.valueOf(n2));
        }
        l(n2);
    }

    public final void r(long j) {
        boolean z;
        Long l = (Long) this.b.get(Long.valueOf(j));
        if (l != null && System.currentTimeMillis() - l.longValue() <= 30000) {
            z = false;
        } else {
            z = true;
        }
        h(j, z);
    }
}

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
public final class gw0 {
    public static volatile gw0[] m = new gw0[4];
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

    public gw0(int i) {
        this.a = i;
    }

    public static gw0 g(int i) {
        gw0 gw0Var;
        gw0 gw0Var2 = m[i];
        if (gw0Var2 == null) {
            synchronized (n[i]) {
                gw0Var = m[i];
                if (gw0Var == null) {
                    gw0[] gw0VarArr = m;
                    gw0 gw0Var3 = new gw0(i);
                    gw0VarArr[i] = gw0Var3;
                    gw0Var = gw0Var3;
                }
            }
            return gw0Var;
        }
        return gw0Var2;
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

    public final dw0 d(long j) {
        Long valueOf = Long.valueOf(j);
        HashMap hashMap = this.g;
        dw0 dw0Var = (dw0) hashMap.get(valueOf);
        if (dw0Var == null) {
            Long valueOf2 = Long.valueOf(j);
            dw0 dw0Var2 = new dw0(this.a, j);
            hashMap.put(valueOf2, dw0Var2);
            return dw0Var2;
        }
        return dw0Var;
    }

    public final ew0 e(long j) {
        Long valueOf = Long.valueOf(j);
        HashMap hashMap = this.h;
        ew0 ew0Var = (ew0) hashMap.get(valueOf);
        if (ew0Var == null) {
            Long valueOf2 = Long.valueOf(j);
            ew0 ew0Var2 = new ew0(this.a, j);
            hashMap.put(valueOf2, ew0Var2);
            return ew0Var2;
        }
        return ew0Var;
    }

    public final void f(Context context, long j, long j2, kyc kycVar) {
        dw0 dw0Var = (dw0) this.g.get(Long.valueOf(j));
        if (dw0Var != null) {
            ArrayList arrayList = dw0Var.e;
            for (int i = 0; i < arrayList.size(); i++) {
                if (!((TL_payments.connectedBotStarRef) arrayList.get(i)).revoked && ((TL_payments.connectedBotStarRef) arrayList.get(i)).bot_id == j2) {
                    kycVar.a((TL_payments.connectedBotStarRef) arrayList.get(i));
                    return;
                }
            }
        }
        ef efVar = new ef(3, null, context);
        TLMethod_payments_getConnectedStarRefBot tLMethod_payments_getConnectedStarRefBot = new TLMethod_payments_getConnectedStarRefBot();
        int i2 = this.a;
        tLMethod_payments_getConnectedStarRefBot.peer = pq7.v1(i2).m1(j);
        tLMethod_payments_getConnectedStarRefBot.bot = pq7.v1(i2).r1(j2);
        int sendRequest = ConnectionsManager.getInstance(i2).sendRequest(tLMethod_payments_getConnectedStarRefBot, new bw0(this, efVar, j2, kycVar, (byte) 0));
        efVar.m0 = true;
        efVar.setOnCancelListener(new cw0(this, sendRequest, (byte) 0));
        efVar.r(200L);
    }

    public final TLRPC.TL_payments_starsRevenueStats h(long j, boolean z) {
        Long l = (Long) this.b.get(Long.valueOf(j));
        TLRPC.TL_payments_starsRevenueStats tL_payments_starsRevenueStats = (TLRPC.TL_payments_starsRevenueStats) this.c.get(Long.valueOf(j));
        if (l != null && System.currentTimeMillis() - l.longValue() <= 300000 && !z) {
            return tL_payments_starsRevenueStats;
        }
        TLMethod_payments_getStarsRevenueStats tLMethod_payments_getStarsRevenueStats = new TLMethod_payments_getStarsRevenueStats();
        tLMethod_payments_getStarsRevenueStats.dark = l8c.I.o();
        int i = this.a;
        tLMethod_payments_getStarsRevenueStats.peer = pq7.v1(i).m1(j);
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_payments_getStarsRevenueStats, new xv0(this, j, (byte) 0));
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
        tLMethod_payments_getStarsRevenueStats.dark = l8c.I.o();
        int i2 = this.a;
        tLMethod_payments_getStarsRevenueStats.peer = pq7.v1(i2).m1(j);
        TLRPC.ChatFull O0 = pq7.v1(i2).O0(-j);
        if (O0 != null) {
            i = O0.stats_dc;
        } else {
            i = Integer.MAX_VALUE;
        }
        ConnectionsManager.getInstance(i2).sendRequest(tLMethod_payments_getStarsRevenueStats, new xv0(this, j, (byte) 1), null, null, 0, i, 1, true);
        return tL_payments_starsRevenueStats;
    }

    public final fw0 k(long j) {
        Long valueOf = Long.valueOf(j);
        HashMap hashMap = this.f;
        fw0 fw0Var = (fw0) hashMap.get(valueOf);
        if (fw0Var == null) {
            Long valueOf2 = Long.valueOf(j);
            fw0 fw0Var2 = new fw0();
            hashMap.put(valueOf2, fw0Var2);
            return fw0Var2;
        }
        return fw0Var;
    }

    public final void l(long j) {
        fw0 k = k(j);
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
            ConnectionsManager.getInstance(this.a).sendRequest(new TLMethod_bots_getAdminedBots(), new aw0(this, (byte) 1));
        }
    }

    public final void o() {
        if (!this.k && this.l == null) {
            this.k = true;
            ConnectionsManager.getInstance(this.a).sendRequest(new TLMethod_channels_getAdminedPublicChannels(), new aw0(this, (byte) 0));
        }
    }

    public final void p(int i, long j) {
        boolean z;
        fw0 k = k(j);
        boolean[] zArr = k.d;
        if (!zArr[i] && !k.e[i]) {
            boolean z2 = true;
            zArr[i] = true;
            TLMethod_payments_getStarsTransactions tLMethod_payments_getStarsTransactions = new TLMethod_payments_getStarsTransactions();
            int i2 = this.a;
            tLMethod_payments_getStarsTransactions.peer = pq7.v1(i2).m1(j);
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
            ConnectionsManager.getInstance(i2).sendRequest(tLMethod_payments_getStarsTransactions, new bi(this, k, i, j, (byte) 1));
        }
    }

    public final void q(TL_update.TL_updateStarsRevenueStatus tL_updateStarsRevenueStatus) {
        long n2 = km3.n(tL_updateStarsRevenueStatus.peer);
        if (n2 < 0) {
            pm1 pm1Var = pm1.w1;
            if (pm1Var != null && pm1Var.s0 == km3.n(tL_updateStarsRevenueStatus.peer)) {
                pm1 pm1Var2 = pm1.w1;
                TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus = tL_updateStarsRevenueStatus.status;
                pm1Var2.M(tL_starsRevenueStatus.current_balance instanceof TL_stars.TL_starsTonAmount, tL_starsRevenueStatus);
                pm1.w1.K();
                return;
            }
            return;
        }
        TLRPC.TL_payments_starsRevenueStats h = h(n2, true);
        if (h != null) {
            h.status = tL_updateStarsRevenueStatus.status;
            j38.f(this.a).k(j38.I3, Long.valueOf(n2));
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

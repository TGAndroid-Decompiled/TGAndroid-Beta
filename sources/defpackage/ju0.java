package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_update;
public final class ju0 {
    public static volatile ju0[] m = new ju0[4];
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

    public ju0(int i) {
        this.a = i;
    }

    public static ju0 g(int i) {
        ju0 ju0Var;
        ju0 ju0Var2 = m[i];
        if (ju0Var2 == null) {
            synchronized (n[i]) {
                ju0Var = m[i];
                if (ju0Var == null) {
                    ju0[] ju0VarArr = m;
                    ju0 ju0Var3 = new ju0(i);
                    ju0VarArr[i] = ju0Var3;
                    ju0Var = ju0Var3;
                }
            }
            return ju0Var;
        }
        return ju0Var2;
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

    public final gu0 d(long j) {
        Long valueOf = Long.valueOf(j);
        HashMap hashMap = this.g;
        gu0 gu0Var = (gu0) hashMap.get(valueOf);
        if (gu0Var == null) {
            Long valueOf2 = Long.valueOf(j);
            gu0 gu0Var2 = new gu0(this.a, j);
            hashMap.put(valueOf2, gu0Var2);
            return gu0Var2;
        }
        return gu0Var;
    }

    public final hu0 e(long j) {
        Long valueOf = Long.valueOf(j);
        HashMap hashMap = this.h;
        hu0 hu0Var = (hu0) hashMap.get(valueOf);
        if (hu0Var == null) {
            Long valueOf2 = Long.valueOf(j);
            hu0 hu0Var2 = new hu0(this.a, j);
            hashMap.put(valueOf2, hu0Var2);
            return hu0Var2;
        }
        return hu0Var;
    }

    public final void f(Context context, long j, long j2, fkc fkcVar) {
        gu0 gu0Var = (gu0) this.g.get(Long.valueOf(j));
        if (gu0Var != null) {
            ArrayList arrayList = gu0Var.e;
            for (int i = 0; i < arrayList.size(); i++) {
                if (!((TL_payments.connectedBotStarRef) arrayList.get(i)).revoked && ((TL_payments.connectedBotStarRef) arrayList.get(i)).bot_id == j2) {
                    fkcVar.a((TL_payments.connectedBotStarRef) arrayList.get(i));
                    return;
                }
            }
        }
        qd qdVar = new qd(3, null, context);
        TL_payments.getConnectedStarRefBot getconnectedstarrefbot = new TL_payments.getConnectedStarRefBot();
        int i2 = this.a;
        getconnectedstarrefbot.peer = kh7.s1(i2).j1(j);
        getconnectedstarrefbot.bot = kh7.s1(i2).o1(j2);
        int sendRequest = ConnectionsManager.getInstance(i2).sendRequest(getconnectedstarrefbot, new eu0(this, qdVar, j2, fkcVar, (byte) 0));
        qdVar.j0 = true;
        qdVar.setOnCancelListener(new fu0(this, sendRequest, (byte) 0));
        qdVar.q(200L);
    }

    public final TLRPC.TL_payments_starsRevenueStats h(long j, boolean z) {
        Long l = (Long) this.b.get(Long.valueOf(j));
        TLRPC.TL_payments_starsRevenueStats tL_payments_starsRevenueStats = (TLRPC.TL_payments_starsRevenueStats) this.c.get(Long.valueOf(j));
        if (l != null && System.currentTimeMillis() - l.longValue() <= 300000 && !z) {
            return tL_payments_starsRevenueStats;
        }
        TLRPC.TL_payments_getStarsRevenueStats tL_payments_getStarsRevenueStats = new TLRPC.TL_payments_getStarsRevenueStats();
        tL_payments_getStarsRevenueStats.dark = lvb.I.o();
        int i = this.a;
        tL_payments_getStarsRevenueStats.peer = kh7.s1(i).j1(j);
        ConnectionsManager.getInstance(i).sendRequest(tL_payments_getStarsRevenueStats, new au0(this, j, (byte) 0));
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
        TLRPC.TL_payments_getStarsRevenueStats tL_payments_getStarsRevenueStats = new TLRPC.TL_payments_getStarsRevenueStats();
        tL_payments_getStarsRevenueStats.ton = true;
        tL_payments_getStarsRevenueStats.dark = lvb.I.o();
        int i2 = this.a;
        tL_payments_getStarsRevenueStats.peer = kh7.s1(i2).j1(j);
        TLRPC.ChatFull N0 = kh7.s1(i2).N0(-j);
        if (N0 != null) {
            i = N0.stats_dc;
        } else {
            i = Integer.MAX_VALUE;
        }
        ConnectionsManager.getInstance(i2).sendRequest(tL_payments_getStarsRevenueStats, new au0(this, j, (byte) 1), null, null, 0, i, 1, true);
        return tL_payments_starsRevenueStats;
    }

    public final iu0 k(long j) {
        Long valueOf = Long.valueOf(j);
        HashMap hashMap = this.f;
        iu0 iu0Var = (iu0) hashMap.get(valueOf);
        if (iu0Var == null) {
            Long valueOf2 = Long.valueOf(j);
            iu0 iu0Var2 = new iu0();
            hashMap.put(valueOf2, iu0Var2);
            return iu0Var2;
        }
        return iu0Var;
    }

    public final void l(long j) {
        iu0 k = k(j);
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
            ConnectionsManager.getInstance(this.a).sendRequest(new TL_bots.getAdminedBots(), new du0(this, (byte) 1));
        }
    }

    public final void o() {
        if (!this.k && this.l == null) {
            this.k = true;
            ConnectionsManager.getInstance(this.a).sendRequest(new TLRPC.TL_channels_getAdminedPublicChannels(), new du0(this, (byte) 0));
        }
    }

    public final void p(int i, long j) {
        boolean z;
        iu0 k = k(j);
        boolean[] zArr = k.d;
        if (!zArr[i] && !k.e[i]) {
            boolean z2 = true;
            zArr[i] = true;
            TL_stars.TL_payments_getStarsTransactions tL_payments_getStarsTransactions = new TL_stars.TL_payments_getStarsTransactions();
            int i2 = this.a;
            tL_payments_getStarsTransactions.peer = kh7.s1(i2).j1(j);
            if (i == 1) {
                z = true;
            } else {
                z = false;
            }
            tL_payments_getStarsTransactions.inbound = z;
            if (i != 2) {
                z2 = false;
            }
            tL_payments_getStarsTransactions.outbound = z2;
            String str = k.c[i];
            tL_payments_getStarsTransactions.offset = str;
            if (str == null) {
                tL_payments_getStarsTransactions.offset = "";
            }
            ConnectionsManager.getInstance(i2).sendRequest(tL_payments_getStarsTransactions, new og(this, k, i, j, (byte) 1));
        }
    }

    public final void q(TL_update.TL_updateStarsRevenueStatus tL_updateStarsRevenueStatus) {
        long n2 = uh3.n(tL_updateStarsRevenueStatus.peer);
        if (n2 < 0) {
            jk1 jk1Var = jk1.t1;
            if (jk1Var != null && jk1Var.p0 == uh3.n(tL_updateStarsRevenueStatus.peer)) {
                jk1 jk1Var2 = jk1.t1;
                TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus = tL_updateStarsRevenueStatus.status;
                jk1Var2.M(tL_starsRevenueStatus.current_balance instanceof TL_stars.TL_starsTonAmount, tL_starsRevenueStatus);
                jk1.t1.K();
                return;
            }
            return;
        }
        TLRPC.TL_payments_starsRevenueStats h = h(n2, true);
        if (h != null) {
            h.status = tL_updateStarsRevenueStatus.status;
            rt7.f(this.a).k(rt7.F3, Long.valueOf(n2));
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

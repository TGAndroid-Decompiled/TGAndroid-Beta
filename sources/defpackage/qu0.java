package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
public final class qu0 {
    public static volatile qu0[] m = new qu0[4];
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

    public qu0(int i) {
        this.a = i;
    }

    public static qu0 g(int i) {
        qu0 qu0Var;
        qu0 qu0Var2 = m[i];
        if (qu0Var2 == null) {
            synchronized (n[i]) {
                qu0Var = m[i];
                if (qu0Var == null) {
                    qu0[] qu0VarArr = m;
                    qu0 qu0Var3 = new qu0(i);
                    qu0VarArr[i] = qu0Var3;
                    qu0Var = qu0Var3;
                }
            }
            return qu0Var;
        }
        return qu0Var2;
    }

    public final boolean a(long j) {
        eyc eycVar;
        rrd h = h(j, false);
        if (h == null || (eycVar = h.status) == null || (eycVar.available_balance.amount <= 0 && eycVar.overall_revenue.amount <= 0 && eycVar.current_balance.amount <= 0)) {
            return false;
        }
        return true;
    }

    public final boolean b(long j) {
        eyc eycVar;
        rrd j2 = j(j, false);
        if (j2 == null || (eycVar = j2.status) == null || (eycVar.current_balance.amount <= 0 && eycVar.available_balance.amount <= 0 && eycVar.overall_revenue.amount <= 0)) {
            return false;
        }
        return true;
    }

    public final xxc c(long j) {
        rrd h = h(j, false);
        if (h == null) {
            return zbi.b(0L);
        }
        return h.status.current_balance;
    }

    public final nu0 d(long j) {
        Long valueOf = Long.valueOf(j);
        HashMap hashMap = this.g;
        nu0 nu0Var = (nu0) hashMap.get(valueOf);
        if (nu0Var == null) {
            Long valueOf2 = Long.valueOf(j);
            nu0 nu0Var2 = new nu0(this.a, j);
            hashMap.put(valueOf2, nu0Var2);
            return nu0Var2;
        }
        return nu0Var;
    }

    public final ou0 e(long j) {
        Long valueOf = Long.valueOf(j);
        HashMap hashMap = this.h;
        ou0 ou0Var = (ou0) hashMap.get(valueOf);
        if (ou0Var == null) {
            Long valueOf2 = Long.valueOf(j);
            ou0 ou0Var2 = new ou0(this.a, j);
            hashMap.put(valueOf2, ou0Var2);
            return ou0Var2;
        }
        return ou0Var;
    }

    public final void f(Context context, long j, long j2, yjf yjfVar) {
        nu0 nu0Var = (nu0) this.g.get(Long.valueOf(j));
        if (nu0Var != null) {
            ArrayList arrayList = nu0Var.e;
            for (int i = 0; i < arrayList.size(); i++) {
                if (!((iub) arrayList.get(i)).revoked && ((iub) arrayList.get(i)).bot_id == j2) {
                    yjfVar.a((iub) arrayList.get(i));
                    return;
                }
            }
        }
        bf bfVar = new bf(3, null, context);
        ?? tLMethod = new TLMethod();
        int i2 = this.a;
        tLMethod.peer = gg7.w1(i2).n1(j);
        tLMethod.bot = gg7.w1(i2).s1(j2);
        int sendRequest = ConnectionsManager.getInstance(i2).sendRequest(tLMethod, new lu0(this, bfVar, j2, yjfVar, (byte) 0));
        bfVar.m0 = true;
        bfVar.setOnCancelListener(new mu0(this, sendRequest, (byte) 0));
        bfVar.r(200L);
    }

    public final rrd h(long j, boolean z) {
        Long l = (Long) this.b.get(Long.valueOf(j));
        rrd rrdVar = (rrd) this.c.get(Long.valueOf(j));
        if (l != null && System.currentTimeMillis() - l.longValue() <= 300000 && !z) {
            return rrdVar;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.dark = ave.I.o();
        int i = this.a;
        tLMethod.peer = gg7.w1(i).n1(j);
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new hu0(this, j, (byte) 1));
        return rrdVar;
    }

    public final long i(long j) {
        eyc eycVar;
        xxc xxcVar;
        rrd j2 = j(j, false);
        if (j2 != null && (eycVar = j2.status) != null && (xxcVar = eycVar.current_balance) != null) {
            return xxcVar.amount;
        }
        return 0L;
    }

    public final rrd j(long j, boolean z) {
        int i;
        Long l = (Long) this.d.get(Long.valueOf(j));
        rrd rrdVar = (rrd) this.e.get(Long.valueOf(j));
        if (l != null && System.currentTimeMillis() - l.longValue() <= 300000 && !z) {
            return rrdVar;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.ton = true;
        tLMethod.dark = ave.I.o();
        int i2 = this.a;
        tLMethod.peer = gg7.w1(i2).n1(j);
        lqb P0 = gg7.w1(i2).P0(-j);
        if (P0 != null) {
            i = P0.stats_dc;
        } else {
            i = Integer.MAX_VALUE;
        }
        ConnectionsManager.getInstance(i2).sendRequest(tLMethod, new hu0(this, j, (byte) 0), null, null, 0, i, 1, true);
        return rrdVar;
    }

    public final pu0 k(long j) {
        Long valueOf = Long.valueOf(j);
        HashMap hashMap = this.f;
        pu0 pu0Var = (pu0) hashMap.get(valueOf);
        if (pu0Var == null) {
            Long valueOf2 = Long.valueOf(j);
            pu0 pu0Var2 = new pu0();
            hashMap.put(valueOf2, pu0Var2);
            return pu0Var2;
        }
        return pu0Var;
    }

    public final void l(long j) {
        pu0 k = k(j);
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
            ConnectionsManager.getInstance(this.a).sendRequest(new TLMethod<>(), new ku0(this, (byte) 1));
        }
    }

    public final void o() {
        if (!this.k && this.l == null) {
            this.k = true;
            ConnectionsManager.getInstance(this.a).sendRequest(new TLMethod<>(), new ku0(this, (byte) 0));
        }
    }

    public final void p(int i, long j) {
        boolean z;
        pu0 k = k(j);
        boolean[] zArr = k.d;
        if (!zArr[i] && !k.e[i]) {
            boolean z2 = true;
            zArr[i] = true;
            ?? tLMethod = new TLMethod();
            int i2 = this.a;
            tLMethod.peer = gg7.w1(i2).n1(j);
            if (i == 1) {
                z = true;
            } else {
                z = false;
            }
            tLMethod.inbound = z;
            if (i != 2) {
                z2 = false;
            }
            tLMethod.outbound = z2;
            String str = k.c[i];
            tLMethod.offset = str;
            if (str == null) {
                tLMethod.offset = "";
            }
            tLMethod.limit = 50;
            ConnectionsManager.getInstance(i2).sendRequest(tLMethod, new ai(this, k, i, j, (byte) 1));
        }
    }

    public final void q(i7d i7dVar) {
        long n2 = nth.n(i7dVar.peer);
        if (n2 < 0) {
            gk1 gk1Var = gk1.w1;
            if (gk1Var != null && gk1Var.s0 == nth.n(i7dVar.peer)) {
                gk1 gk1Var2 = gk1.w1;
                eyc eycVar = i7dVar.status;
                gk1Var2.M(eycVar.current_balance instanceof zxc, eycVar);
                gk1.w1.K();
                return;
            }
            return;
        }
        rrd h = h(n2, true);
        if (h != null) {
            h.status = i7dVar.status;
            ws7.f(this.a).k(ws7.I3, Long.valueOf(n2));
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

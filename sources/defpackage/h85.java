package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.SystemClock;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class h85 {
    public static final long[] w = {4000, 10000, 30000, 60000, 120000};
    public static final long[] x = {3000, 8000, 15000, 35000, 60000};
    public static final h85[] y = new h85[4];
    public final int a;
    public avd b;
    public long c;
    public long d;
    public avd f;
    public int j;
    public int k;
    public boolean l;
    public long n;
    public long o;
    public int s;
    public vb7 u;
    public int e = -1;
    public int g = -1;
    public final a85 h = new Runnable(this) {
        public final h85 b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            h85 h85Var = this.b;
            switch (b) {
                case 0:
                    if (h85Var.g >= 0) {
                        h85Var.k(true);
                        int i = h85Var.g + 1;
                        h85Var.g = i;
                        if (i >= 5) {
                            h85Var.q(0L);
                            return;
                        } else {
                            pm.i3(h85Var.h, h85.w[i]);
                            return;
                        }
                    }
                    return;
                case 1:
                    h85Var.j = 0;
                    h85Var.k(true);
                    c.F(h85Var.a).O();
                    return;
                default:
                    int i2 = h85Var.p;
                    if (i2 >= 0) {
                        h85Var.p = i2 + 1;
                        if (!h85Var.i() && h85Var.p < 5) {
                            c.F(h85Var.a).O();
                            pm.i3(h85Var.q, h85.x[h85Var.p]);
                            return;
                        }
                        h85Var.r();
                        return;
                    }
                    return;
            }
        }
    };
    public final a85 i = new Runnable(this) {
        public final h85 b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            h85 h85Var = this.b;
            switch (b) {
                case 0:
                    if (h85Var.g >= 0) {
                        h85Var.k(true);
                        int i = h85Var.g + 1;
                        h85Var.g = i;
                        if (i >= 5) {
                            h85Var.q(0L);
                            return;
                        } else {
                            pm.i3(h85Var.h, h85.w[i]);
                            return;
                        }
                    }
                    return;
                case 1:
                    h85Var.j = 0;
                    h85Var.k(true);
                    c.F(h85Var.a).O();
                    return;
                default:
                    int i2 = h85Var.p;
                    if (i2 >= 0) {
                        h85Var.p = i2 + 1;
                        if (!h85Var.i() && h85Var.p < 5) {
                            c.F(h85Var.a).O();
                            pm.i3(h85Var.q, h85.x[h85Var.p]);
                            return;
                        }
                        h85Var.r();
                        return;
                    }
                    return;
            }
        }
    };
    public long m = -1;
    public int p = -1;
    public final a85 q = new Runnable(this) {
        public final h85 b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            h85 h85Var = this.b;
            switch (b) {
                case 0:
                    if (h85Var.g >= 0) {
                        h85Var.k(true);
                        int i = h85Var.g + 1;
                        h85Var.g = i;
                        if (i >= 5) {
                            h85Var.q(0L);
                            return;
                        } else {
                            pm.i3(h85Var.h, h85.w[i]);
                            return;
                        }
                    }
                    return;
                case 1:
                    h85Var.j = 0;
                    h85Var.k(true);
                    c.F(h85Var.a).O();
                    return;
                default:
                    int i2 = h85Var.p;
                    if (i2 >= 0) {
                        h85Var.p = i2 + 1;
                        if (!h85Var.i() && h85Var.p < 5) {
                            c.F(h85Var.a).O();
                            pm.i3(h85Var.q, h85.x[h85Var.p]);
                            return;
                        }
                        h85Var.r();
                        return;
                    }
                    return;
            }
        }
    };
    public final wv2 r = new wv2(this, (byte) 2);
    public int t = -1;
    public final ArrayList v = new ArrayList();

    public h85(int i) {
        this.a = i;
        avd avdVar = null;
        try {
            long e = zhf.h(i).e();
            if (m(i).getLong("user_id", 0L) != e) {
                m(i).edit().clear().putLong("user_id", e).apply();
            } else {
                String string = m(i).getString("info", null);
                if (!TextUtils.isEmpty(string)) {
                    SerializedData serializedData = new SerializedData(Utilities.w(string));
                    avd a = avd.a(serializedData, serializedData.readInt32(false), false);
                    serializedData.cleanup();
                    avdVar = a;
                }
            }
        } catch (Exception e2) {
            qe4.g(e2, true);
        }
        this.b = avdVar;
        this.k = m(this.a).getInt("no_pending_since", 0);
    }

    public static String c(int i) {
        int max = Math.max(0, i);
        int i2 = max / 3600;
        int i3 = (max / 60) % 60;
        int i4 = max % 60;
        if (i2 > 0) {
            return String.format(Locale.US, "%d:%02d:%02d", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4));
        }
        return String.format(Locale.US, "%d:%02d", Integer.valueOf(i3), Integer.valueOf(i4));
    }

    public static h85 e(int i) {
        h85 h85Var;
        h85[] h85VarArr = y;
        h85 h85Var2 = h85VarArr[i];
        if (h85Var2 == null) {
            synchronized (h85.class) {
                h85Var = h85VarArr[i];
                if (h85Var == null) {
                    h85Var = new h85(i);
                    h85VarArr[i] = h85Var;
                }
            }
            return h85Var;
        }
        return h85Var2;
    }

    public static SharedPreferences m(int i) {
        Context context = a.b;
        return context.getSharedPreferences("wallet_staking_" + i, 0);
    }

    public final boolean a() {
        if (this.t < 0 && this.u == null) {
            return false;
        }
        b();
        this.l = false;
        ws7.f(this.a).k(ws7.k4, new Object[0]);
        return true;
    }

    public final void b() {
        this.s++;
        if (this.t >= 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.t, true);
            this.t = -1;
        }
        vb7 vb7Var = this.u;
        if (vb7Var != null) {
            pm.r(vb7Var);
            this.u = null;
        }
    }

    public final avd d() {
        if (h()) {
            return this.b;
        }
        return null;
    }

    public final long f() {
        long j = 0;
        if ((this.g >= 0 || this.p >= 0) && this.m >= 0 && h()) {
            return this.m;
        }
        long C = c.F(this.a).C();
        avd d = d();
        if (d != null) {
            j = Math.max(0L, d.staked);
        }
        return j + C;
    }

    public final boolean g(TL_wallet.walletTransaction wallettransaction) {
        avd d;
        if (wallettransaction != null) {
            dcd dcdVar = wallettransaction.peer;
            if ((dcdVar instanceof icd) && ((icd) dcdVar).action == zbd.walletStakingActionWithdrawPending && (d = d()) != null && d.pending_ton > 0 && wallettransaction.date >= this.k) {
                return true;
            }
        }
        return false;
    }

    public final boolean h() {
        if (gg7.w1(this.a).r4.H0.f && c.F(this.a).R()) {
            return true;
        }
        return false;
    }

    public final boolean i() {
        if (Math.abs((c.F(this.a).C() - this.n) - this.o) <= 100000000) {
            return true;
        }
        return false;
    }

    public final boolean j() {
        if (!this.l && this.g < 0 && !c.F(this.a).L()) {
            return false;
        }
        return true;
    }

    public final void k(boolean z) {
        if (h() && this.e < 0) {
            if (z || this.b == null || SystemClock.elapsedRealtime() - this.c >= 60000) {
                if (z || this.d <= 0 || SystemClock.elapsedRealtime() - this.d >= 15000) {
                    this.e = ConnectionsManager.getInstance(this.a).sendRequestTyped(new e9e((byte) 15), new mc((byte) 0), new tw4(this, (byte) 6));
                }
            }
        }
    }

    public final void l(avd avdVar) {
        a85 a85Var = this.h;
        pm.r(a85Var);
        if (this.g < 0) {
            long f = f();
            this.m = f;
            avd d = d();
            long j = 0;
            if (d != null) {
                j = Math.max(0L, d.staked);
            }
            this.n = f - j;
            r();
        }
        this.f = avdVar;
        this.g = 0;
        pm.i3(a85Var, w[0]);
        ws7.f(this.a).k(ws7.k4, new Object[0]);
    }

    public final void n(TLMethod tLMethod, boolean z, f85 f85Var, c85 c85Var, e85 e85Var, r3g r3gVar) {
        int i = this.a;
        if (z) {
            if (j()) {
                r3gVar.a("WALLET_STAKING_BUSY");
                return;
            } else {
                this.l = true;
                ws7.f(i).k(ws7.k4, new Object[0]);
            }
        }
        i75 i75Var = new i75(this, r3gVar, (byte) 2);
        int i2 = 1 + this.s;
        this.s = i2;
        this.t = ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod, new mc((byte) 0), new gj(this, i2, z, tLMethod, f85Var, c85Var, e85Var, r3gVar, i75Var));
    }

    public final int o() {
        int i;
        avd d = d();
        if (d == null || (i = d.round_closes_at) <= 0) {
            return 0;
        }
        return Math.max(0, i - ConnectionsManager.getInstance(this.a).getCurrentTime());
    }

    public final void p(avd avdVar) {
        long j;
        avd avdVar2;
        avd avdVar3;
        int i;
        avd avdVar4 = this.b;
        long j2 = 0;
        if (avdVar4 != null) {
            j = avdVar4.pending_ton;
        } else {
            j = 0;
        }
        this.b = avdVar;
        this.c = SystemClock.elapsedRealtime();
        int i2 = this.a;
        if (avdVar == null) {
            m(i2).edit().remove("info").apply();
        } else {
            SerializedData serializedData = new SerializedData(avdVar.getObjectSize());
            avdVar.serializeToStream(serializedData);
            m(i2).edit().putString("info", Utilities.f(serializedData.toByteArray())).putLong("user_id", zhf.h(i2).e()).apply();
            serializedData.cleanup();
            if (avdVar.pending_ton <= 0 && this.g < 0) {
                this.k = Math.max(this.k, ConnectionsManager.getInstance(i2).getCurrentTime() - 150);
                m(i2).edit().putInt("no_pending_since", this.k).apply();
            }
        }
        if (avdVar != null && j > 0 && avdVar.pending_ton < j) {
            c.F(i2).O();
        }
        avd avdVar5 = this.b;
        a85 a85Var = this.i;
        if (avdVar5 != null && avdVar5.pending_ton > 0 && (i = avdVar5.round_closes_at) > 0) {
            if (this.j != i) {
                this.j = i;
                pm.r(a85Var);
                pm.i3(a85Var, (o() * 1000) + 30000);
            }
        } else {
            pm.r(a85Var);
            this.j = 0;
        }
        if (this.g >= 0 && ((avdVar2 = this.f) == null || avdVar == null ? avdVar2 != avdVar : !(Math.abs(avdVar2.staked - avdVar.staked) < 10000000 && avdVar2.pending_ton == avdVar.pending_ton && Math.abs(avdVar2.available - avdVar.available) < 10000000))) {
            if (avdVar != null && (avdVar3 = this.f) != null) {
                j2 = (avdVar3.staked - avdVar.staked) + (avdVar3.pending_ton - avdVar.pending_ton);
            }
            q(j2);
        }
        ws7.f(i2).k(ws7.k4, new Object[0]);
    }

    public final void q(long j) {
        pm.r(this.h);
        this.g = -1;
        this.f = null;
        this.o = j;
        int i = (this.m > 0L ? 1 : (this.m == 0L ? 0 : -1));
        int i2 = this.a;
        if (i >= 0 && Math.abs(j) > 100000000 && !i()) {
            this.p = 0;
            ws7.f(i2).a(this.r, ws7.i4);
            c.F(i2).O();
            pm.i3(this.q, x[0]);
        } else {
            this.m = -1L;
        }
        ws7.f(i2).k(ws7.k4, new Object[0]);
    }

    public final void r() {
        if (this.p >= 0) {
            pm.r(this.q);
            this.p = -1;
            int i = this.a;
            ws7.f(i).n(this.r, ws7.i4);
            if (this.g < 0) {
                this.m = -1L;
                ws7.f(i).k(ws7.k4, new Object[0]);
            }
        }
    }
}

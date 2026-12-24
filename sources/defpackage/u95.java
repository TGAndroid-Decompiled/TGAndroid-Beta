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
import org.telegram.tlgen.TLMethod_wallet_getStakingInfo;
import org.telegram.ui.Wallet.c;
public final class u95 {
    public static final long[] r = {4000, 10000, 30000, 60000, 120000};
    public static final u95[] s = new u95[4];
    public final int a;
    public TL_wallet.walletStakingInfo b;
    public long c;
    public long d;
    public TL_wallet.walletStakingInfo f;
    public int j;
    public int k;
    public boolean l;
    public int n;
    public gg7 p;
    public int e = -1;
    public int g = -1;
    public final o95 h = new Runnable(this) {
        public final u95 b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            u95 u95Var = this.b;
            switch (b) {
                case 0:
                    if (u95Var.g >= 0) {
                        u95Var.j(true);
                        int i = u95Var.g + 1;
                        u95Var.g = i;
                        if (i >= 5) {
                            u95Var.p();
                            return;
                        } else {
                            bm.h3(u95Var.h, u95.r[i]);
                            return;
                        }
                    }
                    return;
                default:
                    u95Var.j = 0;
                    u95Var.j(true);
                    c.F(u95Var.a).O();
                    return;
            }
        }
    };
    public final o95 i = new Runnable(this) {
        public final u95 b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            u95 u95Var = this.b;
            switch (b) {
                case 0:
                    if (u95Var.g >= 0) {
                        u95Var.j(true);
                        int i = u95Var.g + 1;
                        u95Var.g = i;
                        if (i >= 5) {
                            u95Var.p();
                            return;
                        } else {
                            bm.h3(u95Var.h, u95.r[i]);
                            return;
                        }
                    }
                    return;
                default:
                    u95Var.j = 0;
                    u95Var.j(true);
                    c.F(u95Var.a).O();
                    return;
            }
        }
    };
    public long m = -1;
    public int o = -1;
    public final ArrayList q = new ArrayList();

    public u95(int i) {
        this.a = i;
        TL_wallet.walletStakingInfo walletstakinginfo = null;
        try {
            long e = znc.h(i).e();
            if (l(i).getLong("user_id", 0L) != e) {
                l(i).edit().clear().putLong("user_id", e).apply();
            } else {
                String string = l(i).getString("info", null);
                if (!TextUtils.isEmpty(string)) {
                    SerializedData serializedData = new SerializedData(Utilities.v(string));
                    TL_wallet.walletStakingInfo TLdeserialize = TL_wallet.walletStakingInfo.TLdeserialize(serializedData, serializedData.readInt32(false), false);
                    serializedData.cleanup();
                    walletstakinginfo = TLdeserialize;
                }
            }
        } catch (Exception e2) {
            zf4.g(e2, true);
        }
        this.b = walletstakinginfo;
        this.k = l(this.a).getInt("no_pending_since", 0);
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

    public static u95 e(int i) {
        u95 u95Var;
        u95[] u95VarArr = s;
        u95 u95Var2 = u95VarArr[i];
        if (u95Var2 == null) {
            synchronized (u95.class) {
                u95Var = u95VarArr[i];
                if (u95Var == null) {
                    u95Var = new u95(i);
                    u95VarArr[i] = u95Var;
                }
            }
            return u95Var;
        }
        return u95Var2;
    }

    public static SharedPreferences l(int i) {
        Context context = a.b;
        return context.getSharedPreferences("wallet_staking_" + i, 0);
    }

    public final boolean a() {
        if (this.o < 0 && this.p == null) {
            return false;
        }
        b();
        this.l = false;
        xw7.f(this.a).k(xw7.j4, new Object[0]);
        return true;
    }

    public final void b() {
        this.n++;
        if (this.o >= 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.o, true);
            this.o = -1;
        }
        gg7 gg7Var = this.p;
        if (gg7Var != null) {
            bm.r(gg7Var);
            this.p = null;
        }
    }

    public final TL_wallet.walletStakingInfo d() {
        if (h()) {
            return this.b;
        }
        return null;
    }

    public final long f() {
        long j = 0;
        if (this.g >= 0 && this.m >= 0 && h()) {
            return this.m;
        }
        long C = c.F(this.a).C();
        TL_wallet.walletStakingInfo d = d();
        if (d != null) {
            j = Math.max(0L, d.staked);
        }
        return j + C;
    }

    public final boolean g(TL_wallet.walletTransaction wallettransaction) {
        TL_wallet.walletStakingInfo d;
        if (wallettransaction != null) {
            TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
            if ((walletTransactionPeer instanceof TL_wallet.walletTransactionPeerStaking) && (((TL_wallet.walletTransactionPeerStaking) walletTransactionPeer).action instanceof TL_wallet.walletStakingActionWithdrawPending) && (d = d()) != null && d.pending_ton > 0 && wallettransaction.date >= this.k) {
                return true;
            }
        }
        return false;
    }

    public final boolean h() {
        if (pk7.u1(this.a).n4.F0.f && c.F(this.a).R()) {
            return true;
        }
        return false;
    }

    public final boolean i() {
        if (!this.l && this.g < 0 && !c.F(this.a).L()) {
            return false;
        }
        return true;
    }

    public final void j(boolean z) {
        if (h() && this.e < 0) {
            if (z || this.b == null || SystemClock.elapsedRealtime() - this.c >= 60000) {
                if (z || this.d <= 0 || SystemClock.elapsedRealtime() - this.d >= 15000) {
                    this.e = ConnectionsManager.getInstance(this.a).sendRequestTyped(new TLMethod_wallet_getStakingInfo(), new tc((byte) 0), new ny4(this, (byte) 6));
                }
            }
        }
    }

    public final void k(TL_wallet.walletStakingInfo walletstakinginfo) {
        o95 o95Var = this.h;
        bm.r(o95Var);
        if (this.g < 0) {
            this.m = f();
        }
        this.f = walletstakinginfo;
        this.g = 0;
        bm.h3(o95Var, r[0]);
        xw7.f(this.a).k(xw7.j4, new Object[0]);
    }

    public final void m(TLMethod tLMethod, boolean z, s95 s95Var, q95 q95Var, r95 r95Var, r8d r8dVar) {
        int i = this.a;
        if (z) {
            if (i()) {
                r8dVar.a("WALLET_STAKING_BUSY");
                return;
            } else {
                this.l = true;
                xw7.f(i).k(xw7.j4, new Object[0]);
            }
        }
        w85 w85Var = new w85(this, r8dVar, (byte) 2);
        int i2 = 1 + this.n;
        this.n = i2;
        this.o = ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod, new tc((byte) 0), new af(this, i2, z, tLMethod, s95Var, q95Var, r95Var, r8dVar, w85Var));
    }

    public final int n() {
        int i;
        TL_wallet.walletStakingInfo d = d();
        if (d == null || (i = d.round_closes_at) <= 0) {
            return 0;
        }
        return Math.max(0, i - ConnectionsManager.getInstance(this.a).getCurrentTime());
    }

    public final void o(TL_wallet.walletStakingInfo walletstakinginfo) {
        long j;
        TL_wallet.walletStakingInfo walletstakinginfo2;
        int i;
        TL_wallet.walletStakingInfo walletstakinginfo3 = this.b;
        if (walletstakinginfo3 != null) {
            j = walletstakinginfo3.pending_ton;
        } else {
            j = 0;
        }
        this.b = walletstakinginfo;
        this.c = SystemClock.elapsedRealtime();
        int i2 = this.a;
        if (walletstakinginfo == null) {
            l(i2).edit().remove("info").apply();
        } else {
            SerializedData serializedData = new SerializedData(walletstakinginfo.getObjectSize());
            walletstakinginfo.serializeToStream(serializedData);
            l(i2).edit().putString("info", Utilities.f(serializedData.toByteArray())).putLong("user_id", znc.h(i2).e()).apply();
            serializedData.cleanup();
            if (walletstakinginfo.pending_ton <= 0 && this.g < 0) {
                this.k = Math.max(this.k, ConnectionsManager.getInstance(i2).getCurrentTime() - 150);
                l(i2).edit().putInt("no_pending_since", this.k).apply();
            }
        }
        if (walletstakinginfo != null && j > 0 && walletstakinginfo.pending_ton < j) {
            c.F(i2).O();
        }
        TL_wallet.walletStakingInfo walletstakinginfo4 = this.b;
        o95 o95Var = this.i;
        if (walletstakinginfo4 != null && walletstakinginfo4.pending_ton > 0 && (i = walletstakinginfo4.round_closes_at) > 0) {
            if (this.j != i) {
                this.j = i;
                bm.r(o95Var);
                bm.h3(o95Var, (n() * 1000) + 30000);
            }
        } else {
            bm.r(o95Var);
            this.j = 0;
        }
        if (this.g >= 0 && ((walletstakinginfo2 = this.f) == null || walletstakinginfo == null ? walletstakinginfo2 != walletstakinginfo : !(Math.abs(walletstakinginfo2.staked - walletstakinginfo.staked) < 10000000 && walletstakinginfo2.pending_ton == walletstakinginfo.pending_ton && Math.abs(walletstakinginfo2.available - walletstakinginfo.available) < 10000000))) {
            p();
        }
        xw7.f(i2).k(xw7.j4, new Object[0]);
    }

    public final void p() {
        bm.r(this.h);
        this.g = -1;
        this.f = null;
        this.m = -1L;
        xw7.f(this.a).k(xw7.j4, new Object[0]);
    }
}

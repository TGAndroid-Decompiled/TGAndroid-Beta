package defpackage;

import android.content.SharedPreferences;
import android.os.SystemClock;
import android.text.TextUtils;
import java.util.Locale;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class o95 {
    public static final long[] l = {4000, 10000, 30000, 60000, 120000};
    public static final o95[] m = new o95[4];
    public final int a;
    public TL_wallet.walletStakingInfo b;
    public long c;
    public TL_wallet.walletStakingInfo e;
    public int i;
    public int j;
    public boolean k;
    public int d = -1;
    public int f = -1;
    public final g95 g = new Runnable(this) {
        public final o95 b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            o95 o95Var = this.b;
            switch (b) {
                case 0:
                    if (o95Var.f >= 0) {
                        o95Var.g(true);
                        int i = o95Var.f + 1;
                        o95Var.f = i;
                        if (i >= 5) {
                            o95Var.m();
                            return;
                        } else {
                            bm.g3(o95Var.g, o95.l[i]);
                            return;
                        }
                    }
                    return;
                default:
                    o95Var.i = 0;
                    o95Var.g(true);
                    c.D(o95Var.a).M();
                    return;
            }
        }
    };
    public final g95 h = new Runnable(this) {
        public final o95 b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            o95 o95Var = this.b;
            switch (b) {
                case 0:
                    if (o95Var.f >= 0) {
                        o95Var.g(true);
                        int i = o95Var.f + 1;
                        o95Var.f = i;
                        if (i >= 5) {
                            o95Var.m();
                            return;
                        } else {
                            bm.g3(o95Var.g, o95.l[i]);
                            return;
                        }
                    }
                    return;
                default:
                    o95Var.i = 0;
                    o95Var.g(true);
                    c.D(o95Var.a).M();
                    return;
            }
        }
    };

    public o95(int i) {
        this.a = i;
        TL_wallet.walletStakingInfo walletstakinginfo = null;
        try {
            String string = i().getString("info", null);
            if (!TextUtils.isEmpty(string)) {
                SerializedData serializedData = new SerializedData(Utilities.v(string));
                TL_wallet.walletStakingInfo TLdeserialize = TL_wallet.walletStakingInfo.TLdeserialize(serializedData, serializedData.readInt32(false), false);
                serializedData.cleanup();
                walletstakinginfo = TLdeserialize;
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
        this.b = walletstakinginfo;
        this.j = i().getInt("no_pending_since", 0);
    }

    public static String a(int i) {
        int max = Math.max(0, i);
        int i2 = max / 3600;
        int i3 = (max / 60) % 60;
        int i4 = max % 60;
        if (i2 > 0) {
            return String.format(Locale.US, "%d:%02d:%02d", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4));
        }
        return String.format(Locale.US, "%d:%02d", Integer.valueOf(i3), Integer.valueOf(i4));
    }

    public static o95 c(int i) {
        o95 o95Var;
        o95[] o95VarArr = m;
        o95 o95Var2 = o95VarArr[i];
        if (o95Var2 == null) {
            synchronized (o95.class) {
                o95Var = o95VarArr[i];
                if (o95Var == null) {
                    o95Var = new o95(i);
                    o95VarArr[i] = o95Var;
                }
            }
            return o95Var;
        }
        return o95Var2;
    }

    public final TL_wallet.walletStakingInfo b() {
        if (e()) {
            return this.b;
        }
        return null;
    }

    public final boolean d(TL_wallet.walletTransaction wallettransaction) {
        TL_wallet.walletStakingInfo b;
        if (wallettransaction != null) {
            TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
            if ((walletTransactionPeer instanceof TL_wallet.walletTransactionPeerStaking) && (((TL_wallet.walletTransactionPeerStaking) walletTransactionPeer).action instanceof TL_wallet.walletStakingActionWithdrawPending) && (b = b()) != null && b.pending_ton > 0 && wallettransaction.date >= this.j) {
                return true;
            }
        }
        return false;
    }

    public final boolean e() {
        if (oj7.s1(this.a).n4.A0.f && c.D(this.a).P()) {
            return true;
        }
        return false;
    }

    public final boolean f() {
        if (!this.k && this.f < 0 && !c.D(this.a).J()) {
            return false;
        }
        return true;
    }

    public final void g(boolean z) {
        if (e() && this.d < 0) {
            if (z || this.b == null || SystemClock.elapsedRealtime() - this.c >= 60000) {
                this.d = ConnectionsManager.getInstance(this.a).sendRequestTyped(new TL_wallet.getStakingInfo(), new tc((byte) 0), new jy4(this, (byte) 6));
            }
        }
    }

    public final void h(TL_wallet.walletStakingInfo walletstakinginfo) {
        g95 g95Var = this.g;
        bm.r(g95Var);
        this.e = walletstakinginfo;
        this.f = 0;
        bm.g3(g95Var, l[0]);
        uv7.f(this.a).k(uv7.g4, new Object[0]);
    }

    public final SharedPreferences i() {
        return ds1.o(new StringBuilder("wallet_staking_"), this.a, a.b, 0);
    }

    public final void j(final TLMethod tLMethod, final boolean z, final m95 m95Var, final k95 k95Var, final l95 l95Var, final l5d l5dVar) {
        int i = this.a;
        if (z) {
            if (f()) {
                l5dVar.a("WALLET_STAKING_BUSY");
                return;
            } else {
                this.k = true;
                uv7.f(i).k(uv7.g4, new Object[0]);
            }
        }
        final o85 o85Var = new o85(this, l5dVar, (byte) 1);
        ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod, new tc((byte) 0), new vmc() {
            @Override
            public final void a(Object obj, Object obj2) {
                String str;
                TL_wallet.walletStakingPrepared walletstakingprepared = (TL_wallet.walletStakingPrepared) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                o95 o95Var = o95.this;
                m95 m95Var2 = m95Var;
                k95 k95Var2 = k95Var;
                l95 l95Var2 = l95Var;
                o85 o85Var2 = o85Var;
                if (tL_error == null) {
                    if (walletstakingprepared == null) {
                        str = "NULL_RESPONSE";
                    } else {
                        String mo16a = m95Var2.mo16a(walletstakingprepared);
                        if (mo16a != null) {
                            cg4.d("wallet staking: prepared value " + walletstakingprepared.value + " refused");
                            o85Var2.a(mo16a);
                            return;
                        }
                        c D = c.D(o95Var.a);
                        if (D.I()) {
                            o85Var2.a("WALLET_STAKING_TRANSFER_PENDING");
                            return;
                        } else if (walletstakingprepared.value + 5000000 > D.A()) {
                            o85Var2.a("WALLET_STAKING_BALANCE_LOW");
                            return;
                        } else {
                            z85 z85Var = new z85(walletstakingprepared.destination, walletstakingprepared.value, walletstakingprepared.body, null, 3);
                            TL_wallet.WalletStakingAction run = k95Var2.run();
                            long a = l95Var2.a(walletstakingprepared);
                            z85Var.k = run;
                            z85Var.l = a;
                            TL_wallet.walletStakingInfo walletstakinginfo = o95Var.b;
                            D.t0(z85Var, o85Var2, new rd(o95Var, walletstakinginfo, D, (byte) 21), new si4(o95Var, walletstakinginfo, (byte) 21));
                            return;
                        }
                    }
                } else {
                    str = tL_error.text;
                }
                if (z && "WALLET_STAKING_POOL_UNREACHABLE".equals(str)) {
                    bm.g3(new cg7(o95Var, tLMethod, m95Var2, k95Var2, l95Var2, l5dVar, (byte) 11), 1500L);
                } else {
                    o85Var2.a(str);
                }
            }
        });
    }

    public final int k() {
        int i;
        TL_wallet.walletStakingInfo b = b();
        if (b == null || (i = b.round_closes_at) <= 0) {
            return 0;
        }
        return Math.max(0, i - ConnectionsManager.getInstance(this.a).getCurrentTime());
    }

    public final void l(TL_wallet.walletStakingInfo walletstakinginfo) {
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
            i().edit().remove("info").apply();
        } else {
            SerializedData serializedData = new SerializedData(walletstakinginfo.getObjectSize());
            walletstakinginfo.serializeToStream(serializedData);
            i().edit().putString("info", Utilities.f(serializedData.toByteArray())).apply();
            serializedData.cleanup();
            if (walletstakinginfo.pending_ton <= 0 && this.f < 0) {
                this.j = Math.max(this.j, ConnectionsManager.getInstance(i2).getCurrentTime() - 150);
                i().edit().putInt("no_pending_since", this.j).apply();
            }
        }
        if (walletstakinginfo != null && j > 0 && walletstakinginfo.pending_ton < j) {
            c.D(i2).M();
        }
        TL_wallet.walletStakingInfo walletstakinginfo4 = this.b;
        g95 g95Var = this.h;
        if (walletstakinginfo4 != null && walletstakinginfo4.pending_ton > 0 && (i = walletstakinginfo4.round_closes_at) > 0) {
            if (this.i != i) {
                this.i = i;
                bm.r(g95Var);
                bm.g3(g95Var, (k() * 1000) + 30000);
            }
        } else {
            bm.r(g95Var);
            this.i = 0;
        }
        if (this.f >= 0 && ((walletstakinginfo2 = this.e) == null || walletstakinginfo == null ? walletstakinginfo2 != walletstakinginfo : !(Math.abs(walletstakinginfo2.staked - walletstakinginfo.staked) < 10000000 && walletstakinginfo2.pending_ton == walletstakinginfo.pending_ton && Math.abs(walletstakinginfo2.available - walletstakinginfo.available) < 10000000))) {
            m();
        }
        uv7.f(i2).k(uv7.g4, new Object[0]);
    }

    public final void m() {
        bm.r(this.g);
        this.f = -1;
        this.e = null;
        uv7.f(this.a).k(uv7.g4, new Object[0]);
    }
}

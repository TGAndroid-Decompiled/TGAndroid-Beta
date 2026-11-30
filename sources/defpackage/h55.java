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
public final class h55 {
    public static final long[] l = {4000, 10000, 30000, 60000, 120000};
    public static final h55[] m = new h55[4];
    public final int a;
    public TL_wallet.walletStakingInfo b;
    public long c;
    public TL_wallet.walletStakingInfo e;
    public int i;
    public int j;
    public boolean k;
    public int d = -1;
    public int f = -1;
    public final z45 g = new Runnable(this) {
        public final h55 b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            h55 h55Var = this.b;
            switch (b) {
                case 0:
                    if (h55Var.f >= 0) {
                        h55Var.g(true);
                        int i = h55Var.f + 1;
                        h55Var.f = i;
                        if (i >= 5) {
                            h55Var.m();
                            return;
                        } else {
                            hl.e3(h55Var.g, h55.l[i]);
                            return;
                        }
                    }
                    return;
                default:
                    h55Var.i = 0;
                    h55Var.g(true);
                    c.D(h55Var.a).M();
                    return;
            }
        }
    };
    public final z45 h = new Runnable(this) {
        public final h55 b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            h55 h55Var = this.b;
            switch (b) {
                case 0:
                    if (h55Var.f >= 0) {
                        h55Var.g(true);
                        int i = h55Var.f + 1;
                        h55Var.f = i;
                        if (i >= 5) {
                            h55Var.m();
                            return;
                        } else {
                            hl.e3(h55Var.g, h55.l[i]);
                            return;
                        }
                    }
                    return;
                default:
                    h55Var.i = 0;
                    h55Var.g(true);
                    c.D(h55Var.a).M();
                    return;
            }
        }
    };

    public h55(int i) {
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
            ed4.g(e, true);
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

    public static h55 c(int i) {
        h55 h55Var;
        h55[] h55VarArr = m;
        h55 h55Var2 = h55VarArr[i];
        if (h55Var2 == null) {
            synchronized (h55.class) {
                h55Var = h55VarArr[i];
                if (h55Var == null) {
                    h55Var = new h55(i);
                    h55VarArr[i] = h55Var;
                }
            }
            return h55Var;
        }
        return h55Var2;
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
        if (ef7.s1(this.a).l4.z0.f && c.D(this.a).P()) {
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
                this.d = ConnectionsManager.getInstance(this.a).sendRequestTyped(new TL_wallet.getStakingInfo(), new ic((byte) 0), new iv4(this, (byte) 6));
            }
        }
    }

    public final void h(TL_wallet.walletStakingInfo walletstakinginfo) {
        z45 z45Var = this.g;
        hl.r(z45Var);
        this.e = walletstakinginfo;
        this.f = 0;
        hl.e3(z45Var, l[0]);
        lq7.f(this.a).k(lq7.e4, new Object[0]);
    }

    public final SharedPreferences i() {
        return dp1.k(new StringBuilder("wallet_staking_"), this.a, a.b, 0);
    }

    public final void j(final TLMethod tLMethod, final boolean z, final f55 f55Var, final d55 d55Var, final e55 e55Var, final zyc zycVar) {
        int i = this.a;
        if (z) {
            if (f()) {
                zycVar.a("WALLET_STAKING_BUSY");
                return;
            } else {
                this.k = true;
                lq7.f(i).k(lq7.e4, new Object[0]);
            }
        }
        final c55 c55Var = new c55(this, zycVar, (byte) 0);
        ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod, new ic((byte) 0), new ggc() {
            @Override
            public final void a(Object obj, Object obj2) {
                String str;
                TL_wallet.walletStakingPrepared walletstakingprepared = (TL_wallet.walletStakingPrepared) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                h55 h55Var = h55.this;
                f55 f55Var2 = f55Var;
                d55 d55Var2 = d55Var;
                e55 e55Var2 = e55Var;
                c55 c55Var2 = c55Var;
                if (tL_error == null) {
                    if (walletstakingprepared == null) {
                        str = "NULL_RESPONSE";
                    } else {
                        String mo14a = f55Var2.mo14a(walletstakingprepared);
                        if (mo14a != null) {
                            ed4.d("wallet staking: prepared value " + walletstakingprepared.value + " refused");
                            c55Var2.a(mo14a);
                            return;
                        }
                        c D = c.D(h55Var.a);
                        if (D.I()) {
                            c55Var2.a("WALLET_STAKING_TRANSFER_PENDING");
                            return;
                        } else if (walletstakingprepared.value + 5000000 > D.A()) {
                            c55Var2.a("WALLET_STAKING_BALANCE_LOW");
                            return;
                        } else {
                            s45 s45Var = new s45(walletstakingprepared.destination, walletstakingprepared.value, walletstakingprepared.body, null, 3);
                            TL_wallet.WalletStakingAction run = d55Var2.run();
                            long a = e55Var2.a(walletstakingprepared);
                            s45Var.k = run;
                            s45Var.l = a;
                            TL_wallet.walletStakingInfo walletstakinginfo = h55Var.b;
                            D.s0(s45Var, c55Var2, new ft(h55Var, walletstakinginfo, D, (byte) 20), new vf4(h55Var, walletstakinginfo, (byte) 18));
                            return;
                        }
                    }
                } else {
                    str = tL_error.text;
                }
                if (z && "WALLET_STAKING_POOL_UNREACHABLE".equals(str)) {
                    hl.e3(new ib7(h55Var, tLMethod, f55Var2, d55Var2, e55Var2, zycVar, (byte) 11), 1500L);
                } else {
                    c55Var2.a(str);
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
        z45 z45Var = this.h;
        if (walletstakinginfo4 != null && walletstakinginfo4.pending_ton > 0 && (i = walletstakinginfo4.round_closes_at) > 0) {
            if (this.i != i) {
                this.i = i;
                hl.r(z45Var);
                hl.e3(z45Var, (k() * 1000) + 30000);
            }
        } else {
            hl.r(z45Var);
            this.i = 0;
        }
        if (this.f >= 0 && ((walletstakinginfo2 = this.e) == null || walletstakinginfo == null ? walletstakinginfo2 != walletstakinginfo : !(Math.abs(walletstakinginfo2.staked - walletstakinginfo.staked) < 10000000 && walletstakinginfo2.pending_ton == walletstakinginfo.pending_ton && Math.abs(walletstakinginfo2.available - walletstakinginfo.available) < 10000000))) {
            m();
        }
        lq7.f(i2).k(lq7.e4, new Object[0]);
    }

    public final void m() {
        hl.r(this.g);
        this.f = -1;
        this.e = null;
        lq7.f(this.a).k(lq7.e4, new Object[0]);
    }
}

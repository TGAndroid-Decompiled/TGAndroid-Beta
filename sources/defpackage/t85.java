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
public final class t85 {
    public static final long[] l = {4000, 10000, 30000, 60000, 120000};
    public static final t85[] m = new t85[4];
    public final int a;
    public TL_wallet.walletStakingInfo b;
    public long c;
    public TL_wallet.walletStakingInfo e;
    public int i;
    public int j;
    public boolean k;
    public int d = -1;
    public int f = -1;
    public final m85 g = new Runnable(this) {
        public final t85 b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            t85 t85Var = this.b;
            switch (b) {
                case 0:
                    if (t85Var.f >= 0) {
                        t85Var.g(true);
                        int i = t85Var.f + 1;
                        t85Var.f = i;
                        if (i >= 5) {
                            t85Var.m();
                            return;
                        } else {
                            bm.g3(t85Var.g, t85.l[i]);
                            return;
                        }
                    }
                    return;
                default:
                    t85Var.i = 0;
                    t85Var.g(true);
                    c.D(t85Var.a).M();
                    return;
            }
        }
    };
    public final m85 h = new Runnable(this) {
        public final t85 b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            t85 t85Var = this.b;
            switch (b) {
                case 0:
                    if (t85Var.f >= 0) {
                        t85Var.g(true);
                        int i = t85Var.f + 1;
                        t85Var.f = i;
                        if (i >= 5) {
                            t85Var.m();
                            return;
                        } else {
                            bm.g3(t85Var.g, t85.l[i]);
                            return;
                        }
                    }
                    return;
                default:
                    t85Var.i = 0;
                    t85Var.g(true);
                    c.D(t85Var.a).M();
                    return;
            }
        }
    };

    public t85(int i) {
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
            mf4.g(e, true);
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

    public static t85 c(int i) {
        t85 t85Var;
        t85[] t85VarArr = m;
        t85 t85Var2 = t85VarArr[i];
        if (t85Var2 == null) {
            synchronized (t85.class) {
                t85Var = t85VarArr[i];
                if (t85Var == null) {
                    t85Var = new t85(i);
                    t85VarArr[i] = t85Var;
                }
            }
            return t85Var;
        }
        return t85Var2;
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
        if (xi7.s1(this.a).n4.B0.f && c.D(this.a).P()) {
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
                this.d = ConnectionsManager.getInstance(this.a).sendRequestTyped(new TL_wallet.getStakingInfo(), new tc((byte) 0), new sx4(this, (byte) 6));
            }
        }
    }

    public final void h(TL_wallet.walletStakingInfo walletstakinginfo) {
        m85 m85Var = this.g;
        bm.r(m85Var);
        this.e = walletstakinginfo;
        this.f = 0;
        bm.g3(m85Var, l[0]);
        dv7.f(this.a).k(dv7.g4, new Object[0]);
    }

    public final SharedPreferences i() {
        return nq1.m(new StringBuilder("wallet_staking_"), this.a, a.b, 0);
    }

    public final void j(final TLMethod tLMethod, final boolean z, final r85 r85Var, final p85 p85Var, final q85 q85Var, final o3d o3dVar) {
        int i = this.a;
        if (z) {
            if (f()) {
                o3dVar.a("WALLET_STAKING_BUSY");
                return;
            } else {
                this.k = true;
                dv7.f(i).k(dv7.g4, new Object[0]);
            }
        }
        final u75 u75Var = new u75(this, o3dVar, (byte) 1);
        ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod, new tc((byte) 0), new zkc() {
            @Override
            public final void a(Object obj, Object obj2) {
                String str;
                TL_wallet.walletStakingPrepared walletstakingprepared = (TL_wallet.walletStakingPrepared) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                t85 t85Var = t85.this;
                r85 r85Var2 = r85Var;
                p85 p85Var2 = p85Var;
                q85 q85Var2 = q85Var;
                u75 u75Var2 = u75Var;
                if (tL_error == null) {
                    if (walletstakingprepared == null) {
                        str = "NULL_RESPONSE";
                    } else {
                        String mo24a = r85Var2.mo24a(walletstakingprepared);
                        if (mo24a != null) {
                            mf4.d("wallet staking: prepared value " + walletstakingprepared.value + " refused");
                            u75Var2.a(mo24a);
                            return;
                        }
                        c D = c.D(t85Var.a);
                        if (D.I()) {
                            u75Var2.a("WALLET_STAKING_TRANSFER_PENDING");
                            return;
                        } else if (walletstakingprepared.value + 5000000 > D.A()) {
                            u75Var2.a("WALLET_STAKING_BALANCE_LOW");
                            return;
                        } else {
                            f85 f85Var = new f85(walletstakingprepared.destination, walletstakingprepared.value, walletstakingprepared.body, null, 3);
                            TL_wallet.WalletStakingAction run = p85Var2.run();
                            long a = q85Var2.a(walletstakingprepared);
                            f85Var.k = run;
                            f85Var.l = a;
                            TL_wallet.walletStakingInfo walletstakinginfo = t85Var.b;
                            D.s0(f85Var, u75Var2, new rd(t85Var, walletstakinginfo, D, (byte) 21), new di4(t85Var, walletstakinginfo, (byte) 22));
                            return;
                        }
                    }
                } else {
                    str = tL_error.text;
                }
                if (z && "WALLET_STAKING_POOL_UNREACHABLE".equals(str)) {
                    bm.g3(new lf7(t85Var, tLMethod, r85Var2, p85Var2, q85Var2, o3dVar, (byte) 11), 1500L);
                } else {
                    u75Var2.a(str);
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
        m85 m85Var = this.h;
        if (walletstakinginfo4 != null && walletstakinginfo4.pending_ton > 0 && (i = walletstakinginfo4.round_closes_at) > 0) {
            if (this.i != i) {
                this.i = i;
                bm.r(m85Var);
                bm.g3(m85Var, (k() * 1000) + 30000);
            }
        } else {
            bm.r(m85Var);
            this.i = 0;
        }
        if (this.f >= 0 && ((walletstakinginfo2 = this.e) == null || walletstakinginfo == null ? walletstakinginfo2 != walletstakinginfo : !(Math.abs(walletstakinginfo2.staked - walletstakinginfo.staked) < 10000000 && walletstakinginfo2.pending_ton == walletstakinginfo.pending_ton && Math.abs(walletstakinginfo2.available - walletstakinginfo.available) < 10000000))) {
            m();
        }
        dv7.f(i2).k(dv7.g4, new Object[0]);
    }

    public final void m() {
        bm.r(this.g);
        this.f = -1;
        this.e = null;
        dv7.f(this.a).k(dv7.g4, new Object[0]);
    }
}

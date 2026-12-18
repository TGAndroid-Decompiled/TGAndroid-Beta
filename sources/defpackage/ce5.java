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
public final class ce5 {
    public static final long[] l = {4000, 10000, 30000, 60000, 120000};
    public static final ce5[] m = new ce5[4];
    public final int a;
    public TL_wallet.walletStakingInfo b;
    public long c;
    public TL_wallet.walletStakingInfo e;
    public int i;
    public int j;
    public boolean k;
    public int d = -1;
    public int f = -1;
    public final ud5 g = new Runnable(this) {
        public final ce5 b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            ce5 ce5Var = this.b;
            switch (b) {
                case 0:
                    if (ce5Var.f >= 0) {
                        ce5Var.g(true);
                        int i = ce5Var.f + 1;
                        ce5Var.f = i;
                        if (i >= 5) {
                            ce5Var.m();
                            return;
                        } else {
                            cm.g3(ce5Var.g, ce5.l[i]);
                            return;
                        }
                    }
                    return;
                default:
                    ce5Var.i = 0;
                    ce5Var.g(true);
                    c.D(ce5Var.a).M();
                    return;
            }
        }
    };
    public final ud5 h = new Runnable(this) {
        public final ce5 b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            ce5 ce5Var = this.b;
            switch (b) {
                case 0:
                    if (ce5Var.f >= 0) {
                        ce5Var.g(true);
                        int i = ce5Var.f + 1;
                        ce5Var.f = i;
                        if (i >= 5) {
                            ce5Var.m();
                            return;
                        } else {
                            cm.g3(ce5Var.g, ce5.l[i]);
                            return;
                        }
                    }
                    return;
                default:
                    ce5Var.i = 0;
                    ce5Var.g(true);
                    c.D(ce5Var.a).M();
                    return;
            }
        }
    };

    public ce5(int i) {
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
            pj4.g(e, true);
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

    public static ce5 c(int i) {
        ce5 ce5Var;
        ce5[] ce5VarArr = m;
        ce5 ce5Var2 = ce5VarArr[i];
        if (ce5Var2 == null) {
            synchronized (ce5.class) {
                ce5Var = ce5VarArr[i];
                if (ce5Var == null) {
                    ce5Var = new ce5(i);
                    ce5VarArr[i] = ce5Var;
                }
            }
            return ce5Var;
        }
        return ce5Var2;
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
        if (ep7.s1(this.a).q4.B0.f && c.D(this.a).P()) {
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
                this.d = ConnectionsManager.getInstance(this.a).sendRequestTyped(new TL_wallet.getStakingInfo(), new tc((byte) 0), new k25(this, (byte) 6));
            }
        }
    }

    public final void h(TL_wallet.walletStakingInfo walletstakinginfo) {
        ud5 ud5Var = this.g;
        cm.r(ud5Var);
        this.e = walletstakinginfo;
        this.f = 0;
        cm.g3(ud5Var, l[0]);
        v18.f(this.a).k(v18.g4, new Object[0]);
    }

    public final SharedPreferences i() {
        return fr1.l(new StringBuilder("wallet_staking_"), this.a, a.b, 0);
    }

    public final void j(final TLMethod tLMethod, final boolean z, final ae5 ae5Var, final yd5 yd5Var, final zd5 zd5Var, final tfd tfdVar) {
        int i = this.a;
        if (z) {
            if (f()) {
                tfdVar.a("WALLET_STAKING_BUSY");
                return;
            } else {
                this.k = true;
                v18.f(i).k(v18.g4, new Object[0]);
            }
        }
        final cd5 cd5Var = new cd5(this, tfdVar, (byte) 1);
        ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod, new tc((byte) 0), new rvc() {
            @Override
            public final void a(Object obj, Object obj2) {
                String str;
                TL_wallet.walletStakingPrepared walletstakingprepared = (TL_wallet.walletStakingPrepared) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                ce5 ce5Var = ce5.this;
                ae5 ae5Var2 = ae5Var;
                yd5 yd5Var2 = yd5Var;
                zd5 zd5Var2 = zd5Var;
                cd5 cd5Var2 = cd5Var;
                if (tL_error == null) {
                    if (walletstakingprepared == null) {
                        str = "NULL_RESPONSE";
                    } else {
                        String a = ae5Var2.a(walletstakingprepared);
                        if (a != null) {
                            pj4.d("wallet staking: prepared value " + walletstakingprepared.value + " refused");
                            cd5Var2.a(a);
                            return;
                        }
                        c D = c.D(ce5Var.a);
                        if (D.I()) {
                            cd5Var2.a("WALLET_STAKING_TRANSFER_PENDING");
                            return;
                        } else if (walletstakingprepared.value + 5000000 > D.A()) {
                            cd5Var2.a("WALLET_STAKING_BALANCE_LOW");
                            return;
                        } else {
                            nd5 nd5Var = new nd5(walletstakingprepared.destination, walletstakingprepared.value, walletstakingprepared.body, null, 3);
                            TL_wallet.WalletStakingAction run = yd5Var2.run();
                            long a2 = zd5Var2.a(walletstakingprepared);
                            nd5Var.k = run;
                            nd5Var.l = a2;
                            TL_wallet.walletStakingInfo walletstakinginfo = ce5Var.b;
                            D.t0(nd5Var, cd5Var2, new sd(ce5Var, walletstakinginfo, D, (byte) 21), new hm4(ce5Var, walletstakinginfo, (byte) 28));
                            return;
                        }
                    }
                } else {
                    str = tL_error.text;
                }
                if (z && "WALLET_STAKING_POOL_UNREACHABLE".equals(str)) {
                    cm.g3(new rl7(ce5Var, tLMethod, ae5Var2, yd5Var2, zd5Var2, tfdVar, (byte) 11), 1500L);
                } else {
                    cd5Var2.a(str);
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
        ud5 ud5Var = this.h;
        if (walletstakinginfo4 != null && walletstakinginfo4.pending_ton > 0 && (i = walletstakinginfo4.round_closes_at) > 0) {
            if (this.i != i) {
                this.i = i;
                cm.r(ud5Var);
                cm.g3(ud5Var, (k() * 1000) + 30000);
            }
        } else {
            cm.r(ud5Var);
            this.i = 0;
        }
        if (this.f >= 0 && ((walletstakinginfo2 = this.e) == null || walletstakinginfo == null ? walletstakinginfo2 != walletstakinginfo : !(Math.abs(walletstakinginfo2.staked - walletstakinginfo.staked) < 10000000 && walletstakinginfo2.pending_ton == walletstakinginfo.pending_ton && Math.abs(walletstakinginfo2.available - walletstakinginfo.available) < 10000000))) {
            m();
        }
        v18.f(i2).k(v18.g4, new Object[0]);
    }

    public final void m() {
        cm.r(this.g);
        this.f = -1;
        this.e = null;
        v18.f(this.a).k(v18.g4, new Object[0]);
    }
}

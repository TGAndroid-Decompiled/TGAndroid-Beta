package defpackage;

import android.content.SharedPreferences;
import android.util.LongSparseArray;
import j$.util.Comparator$CC;
import j$.util.List;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_update;
public final class mz4 extends ug0 {
    public static volatile mz4[] h = new mz4[4];
    public final et4 a;
    public final LongSparseArray b;
    public final ArrayList c;
    public boolean d;
    public final LongSparseArray e;
    public final qf9 f;

    public mz4(int i) {
        super(i);
        this.a = new et4((byte) 23);
        this.b = new LongSparseArray();
        this.c = new ArrayList();
        this.e = new LongSparseArray();
        this.f = new qf9(0, false);
    }

    public static mz4 c(int i) {
        mz4 mz4Var;
        mz4 mz4Var2 = h[i];
        if (mz4Var2 == null) {
            synchronized (mz4.class) {
                mz4Var = h[i];
                if (mz4Var == null) {
                    mz4[] mz4VarArr = h;
                    mz4 mz4Var3 = new mz4(i);
                    mz4VarArr[i] = mz4Var3;
                    mz4Var = mz4Var3;
                }
            }
            return mz4Var;
        }
        return mz4Var2;
    }

    public final void a(TL_stars.StarGift starGift, TL_stars.StarGiftAuctionState starGiftAuctionState, TL_stars.TL_StarGiftAuctionUserState tL_StarGiftAuctionUserState) {
        jz4 d = d(starGift.id);
        iz4 iz4Var = d.b;
        if (iz4Var == null) {
            iz4 iz4Var2 = new iz4(this.currentAccount, starGift, starGiftAuctionState, tL_StarGiftAuctionUserState);
            d.b = iz4Var2;
            iz4Var2.h = d.c;
        } else {
            iz4Var.d = starGift;
            iz4Var.a(starGiftAuctionState);
            iz4 iz4Var3 = d.b;
            iz4Var3.e = tL_StarGiftAuctionUserState;
            iz4Var3.h();
        }
        o();
        g(starGift.id);
    }

    public final iz4 b(long j) {
        jz4 jz4Var = (jz4) this.b.get(j);
        if (jz4Var != null) {
            return jz4Var.b;
        }
        return null;
    }

    public final jz4 d(long j) {
        LongSparseArray longSparseArray = this.b;
        jz4 jz4Var = (jz4) longSparseArray.get(j);
        if (jz4Var == null) {
            jz4 jz4Var2 = new jz4(j);
            longSparseArray.put(j, jz4Var2);
            return jz4Var2;
        }
        return jz4Var;
    }

    public final void e(long j, mkc mkcVar) {
        iz4 iz4Var;
        jz4 jz4Var = (jz4) this.b.get(j);
        if (jz4Var != null && (iz4Var = jz4Var.b) != null) {
            ArrayList arrayList = jz4Var.g;
            if (arrayList != null && iz4Var.e.acquired_count == arrayList.size()) {
                mkcVar.a(jz4Var.g);
                return;
            }
            TL_payments.TL_getStarGiftAuctionAcquiredGifts tL_getStarGiftAuctionAcquiredGifts = new TL_payments.TL_getStarGiftAuctionAcquiredGifts();
            tL_getStarGiftAuctionAcquiredGifts.gift_id = j;
            getConnectionsManager().sendRequestTyped(tL_getStarGiftAuctionAcquiredGifts, new sc((byte) 0), new p(this, mkcVar, jz4Var, (byte) 9));
            return;
        }
        mkcVar.a(null);
    }

    public final void f(long j, TL_payments.TL_StarGiftAuctionState tL_StarGiftAuctionState) {
        a(tL_StarGiftAuctionState.gift, tL_StarGiftAuctionState.state, tL_StarGiftAuctionState.user_state);
        jz4 jz4Var = (jz4) this.b.get(j);
        if (jz4Var != null && jz4Var.e) {
            pg2 pg2Var = new pg2(this, jz4Var, j, (byte) 22);
            jz4Var.d = pg2Var;
            ul.f3(pg2Var, tL_StarGiftAuctionState.timeout * 1000);
        }
    }

    public final void g(long j) {
        Iterator it;
        iz4 b = b(j);
        et4 et4Var = this.a;
        Long valueOf = Long.valueOf(j);
        synchronized (((HashMap) et4Var.c)) {
            qf9 qf9Var = (qf9) ((HashMap) et4Var.c).get(valueOf);
            if (qf9Var != null) {
                it = qf9Var.iterator();
            } else {
                it = null;
            }
        }
        if (b != null && it != null) {
            while (it.hasNext()) {
                ((lz4) it.next()).r(b);
            }
        }
    }

    public final void h(TL_update.TL_updateStarGiftAuctionState tL_updateStarGiftAuctionState) {
        iz4 iz4Var;
        jz4 jz4Var = (jz4) this.b.get(tL_updateStarGiftAuctionState.gift_id);
        if (jz4Var != null && (iz4Var = jz4Var.b) != null && iz4Var.a(tL_updateStarGiftAuctionState.state)) {
            o();
            g(jz4Var.a);
        }
    }

    public final void i(TL_update.TL_updateStarGiftAuctionUserState tL_updateStarGiftAuctionUserState) {
        iz4 iz4Var;
        jz4 jz4Var = (jz4) this.b.get(tL_updateStarGiftAuctionUserState.gift_id);
        if (jz4Var != null && (iz4Var = jz4Var.b) != null) {
            iz4Var.e = tL_updateStarGiftAuctionUserState.user_state;
            iz4Var.h();
            o();
            g(jz4Var.a);
        }
    }

    public final void j(long j, mkc mkcVar) {
        TL_stars.getStarGiftUpgradeAttributes getstargiftupgradeattributes = new TL_stars.getStarGiftUpgradeAttributes();
        getstargiftupgradeattributes.gift_id = j;
        getConnectionsManager().sendRequestTyped(getstargiftupgradeattributes, new sc((byte) 0), new hz4(mkcVar, (byte) 0));
    }

    public final void k(long j, xz xzVar, long j2, oz ozVar) {
        boolean z;
        jz4 jz4Var = (jz4) this.b.get(j);
        if (jz4Var != null && !jz4Var.f) {
            if (!x4b.v(this.currentAccount, false).e) {
                x4b.v(this.currentAccount, false).o(new fz4(this, ozVar, j, xzVar, j2));
                return;
            }
            iz4 iz4Var = jz4Var.b;
            if (iz4Var != null && iz4Var.e.bid_amount > 0) {
                z = true;
            } else {
                z = false;
            }
            jz4Var.f = true;
            TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
            TLRPC.TL_inputInvoiceStarGiftAuctionBid tL_inputInvoiceStarGiftAuctionBid = new TLRPC.TL_inputInvoiceStarGiftAuctionBid();
            tL_inputInvoiceStarGiftAuctionBid.gift_id = j;
            tL_inputInvoiceStarGiftAuctionBid.bid_amount = j2;
            tL_inputInvoiceStarGiftAuctionBid.update_bid = z;
            if (xzVar != null) {
                long j3 = xzVar.a;
                if (j3 == 0) {
                    tL_inputInvoiceStarGiftAuctionBid.peer = new TLRPC.TL_inputPeerSelf();
                } else {
                    tL_inputInvoiceStarGiftAuctionBid.peer = getMessagesController().j1(j3);
                }
                tL_inputInvoiceStarGiftAuctionBid.message = xzVar.c;
                tL_inputInvoiceStarGiftAuctionBid.hide_name = xzVar.b;
            } else if (!z) {
                tL_inputInvoiceStarGiftAuctionBid.peer = new TLRPC.TL_inputPeerSelf();
                tL_inputInvoiceStarGiftAuctionBid.hide_name = false;
            }
            tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftAuctionBid;
            getConnectionsManager().sendRequestTyped(tL_payments_getPaymentForm, new sc((byte) 0), new rv0(this, ozVar, jz4Var, tL_payments_getPaymentForm, (byte) 1));
            return;
        }
        ozVar.a(Boolean.FALSE, null);
    }

    public final iz4 l(long j, lz4 lz4Var) {
        et4 et4Var = this.a;
        Long valueOf = Long.valueOf(j);
        synchronized (((HashMap) et4Var.c)) {
            qf9 qf9Var = (qf9) ((HashMap) et4Var.c).get(valueOf);
            if (qf9Var == null) {
                qf9Var = (qf9) et4Var.b;
                if (qf9Var != null) {
                    et4Var.b = qf9Var.h;
                    qf9Var.h = null;
                } else {
                    qf9Var = new qf9(0, false);
                }
                ((HashMap) et4Var.c).put(valueOf, qf9Var);
            }
            qf9Var.add(lz4Var);
        }
        m(j);
        return b(j);
    }

    public final void m(long j) {
        int i;
        jz4 d = d(j);
        d.e = true;
        pg2 pg2Var = d.d;
        if (pg2Var != null) {
            ul.r(pg2Var);
            d.d = null;
        }
        TL_payments.TL_getStarGiftAuctionState tL_getStarGiftAuctionState = new TL_payments.TL_getStarGiftAuctionState();
        TL_stars.TL_inputStarGiftAuction tL_inputStarGiftAuction = new TL_stars.TL_inputStarGiftAuction();
        tL_inputStarGiftAuction.gift_id = d.a;
        tL_getStarGiftAuctionState.auction = tL_inputStarGiftAuction;
        iz4 iz4Var = d.b;
        if (iz4Var != null) {
            if (iz4Var.f()) {
                i = Integer.MAX_VALUE;
            } else {
                TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = iz4Var.f;
                if (tL_starGiftAuctionState != null) {
                    i = tL_starGiftAuctionState.version;
                }
            }
            tL_getStarGiftAuctionState.version = i;
            getConnectionsManager().sendRequestTyped(tL_getStarGiftAuctionState, new sc((byte) 0), new oz(this, j, (byte) 2));
        }
        i = 0;
        tL_getStarGiftAuctionState.version = i;
        getConnectionsManager().sendRequestTyped(tL_getStarGiftAuctionState, new sc((byte) 0), new oz(this, j, (byte) 2));
    }

    public final void n(long j, lz4 lz4Var) {
        et4 et4Var = this.a;
        Long valueOf = Long.valueOf(j);
        synchronized (((HashMap) et4Var.c)) {
            qf9 qf9Var = (qf9) ((HashMap) et4Var.c).get(valueOf);
            if (qf9Var != null) {
                qf9Var.remove(lz4Var);
                if (qf9Var.isEmpty()) {
                    ((HashMap) et4Var.c).remove(valueOf);
                    qf9Var.h = (qf9) et4Var.b;
                    et4Var.b = qf9Var;
                }
            }
        }
        jz4 jz4Var = (jz4) this.b.get(j);
        if (jz4Var != null) {
            jz4Var.e = this.a.G(Long.valueOf(j));
            pg2 pg2Var = jz4Var.d;
            if (pg2Var != null) {
                ul.r(pg2Var);
                jz4Var.d = null;
            }
        }
    }

    public final void o() {
        SharedPreferences sharedPreferences = getMessagesController().a4;
        if (sharedPreferences != null) {
            sharedPreferences.edit().putLong("lastGiftAuctionTimeUpdate", System.currentTimeMillis()).apply();
        }
        ArrayList arrayList = this.c;
        arrayList.clear();
        LongSparseArray longSparseArray = this.b;
        int size = longSparseArray.size();
        for (int i = 0; i < size; i++) {
            jz4 jz4Var = (jz4) longSparseArray.valueAt(i);
            iz4 iz4Var = jz4Var.b;
            if (iz4Var != null && !iz4Var.f()) {
                iz4 iz4Var2 = jz4Var.b;
                if (iz4Var2.e.bid_amount > 0) {
                    arrayList.add(iz4Var2);
                }
            }
        }
        List.EL.sort(arrayList, Comparator$CC.comparingInt(new an((byte) 5)));
        Iterator it = this.f.iterator();
        while (it.hasNext()) {
            ((kz4) it.next()).c(arrayList);
        }
        yt7.f(this.currentAccount).k(yt7.U3, new Object[0]);
    }
}

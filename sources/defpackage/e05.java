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
public final class e05 extends zg0 {
    public static volatile e05[] h = new e05[4];
    public final xt4 a;
    public final LongSparseArray b;
    public final ArrayList c;
    public boolean d;
    public final LongSparseArray e;
    public final qh9 f;

    public e05(int i) {
        super(i);
        this.a = new xt4((byte) 23);
        this.b = new LongSparseArray();
        this.c = new ArrayList();
        this.e = new LongSparseArray();
        this.f = new qh9(0, false);
    }

    public static e05 c(int i) {
        e05 e05Var;
        e05 e05Var2 = h[i];
        if (e05Var2 == null) {
            synchronized (e05.class) {
                e05Var = h[i];
                if (e05Var == null) {
                    e05[] e05VarArr = h;
                    e05 e05Var3 = new e05(i);
                    e05VarArr[i] = e05Var3;
                    e05Var = e05Var3;
                }
            }
            return e05Var;
        }
        return e05Var2;
    }

    public final void a(TL_stars.StarGift starGift, TL_stars.StarGiftAuctionState starGiftAuctionState, TL_stars.TL_StarGiftAuctionUserState tL_StarGiftAuctionUserState) {
        b05 d = d(starGift.id);
        a05 a05Var = d.b;
        if (a05Var == null) {
            a05 a05Var2 = new a05(this.currentAccount, starGift, starGiftAuctionState, tL_StarGiftAuctionUserState);
            d.b = a05Var2;
            a05Var2.h = d.c;
        } else {
            a05Var.d = starGift;
            a05Var.a(starGiftAuctionState);
            a05 a05Var3 = d.b;
            a05Var3.e = tL_StarGiftAuctionUserState;
            a05Var3.h();
        }
        o();
        g(starGift.id);
    }

    public final a05 b(long j) {
        b05 b05Var = (b05) this.b.get(j);
        if (b05Var != null) {
            return b05Var.b;
        }
        return null;
    }

    public final b05 d(long j) {
        LongSparseArray longSparseArray = this.b;
        b05 b05Var = (b05) longSparseArray.get(j);
        if (b05Var == null) {
            b05 b05Var2 = new b05(j);
            longSparseArray.put(j, b05Var2);
            return b05Var2;
        }
        return b05Var;
    }

    public final void e(long j, xmc xmcVar) {
        a05 a05Var;
        b05 b05Var = (b05) this.b.get(j);
        if (b05Var != null && (a05Var = b05Var.b) != null) {
            ArrayList arrayList = b05Var.g;
            if (arrayList != null && a05Var.e.acquired_count == arrayList.size()) {
                xmcVar.a(b05Var.g);
                return;
            }
            TL_payments.TL_getStarGiftAuctionAcquiredGifts tL_getStarGiftAuctionAcquiredGifts = new TL_payments.TL_getStarGiftAuctionAcquiredGifts();
            tL_getStarGiftAuctionAcquiredGifts.gift_id = j;
            getConnectionsManager().sendRequestTyped(tL_getStarGiftAuctionAcquiredGifts, new tc((byte) 0), new p(this, xmcVar, b05Var, (byte) 9));
            return;
        }
        xmcVar.a(null);
    }

    public final void f(long j, TL_payments.TL_StarGiftAuctionState tL_StarGiftAuctionState) {
        a(tL_StarGiftAuctionState.gift, tL_StarGiftAuctionState.state, tL_StarGiftAuctionState.user_state);
        b05 b05Var = (b05) this.b.get(j);
        if (b05Var != null && b05Var.e) {
            bh2 bh2Var = new bh2(this, b05Var, j, (byte) 22);
            b05Var.d = bh2Var;
            bm.g3(bh2Var, tL_StarGiftAuctionState.timeout * 1000);
        }
    }

    public final void g(long j) {
        Iterator it;
        a05 b = b(j);
        xt4 xt4Var = this.a;
        Long valueOf = Long.valueOf(j);
        synchronized (((HashMap) xt4Var.c)) {
            qh9 qh9Var = (qh9) ((HashMap) xt4Var.c).get(valueOf);
            if (qh9Var != null) {
                it = qh9Var.iterator();
            } else {
                it = null;
            }
        }
        if (b != null && it != null) {
            while (it.hasNext()) {
                ((d05) it.next()).q(b);
            }
        }
    }

    public final void h(TL_update.TL_updateStarGiftAuctionState tL_updateStarGiftAuctionState) {
        a05 a05Var;
        b05 b05Var = (b05) this.b.get(tL_updateStarGiftAuctionState.gift_id);
        if (b05Var != null && (a05Var = b05Var.b) != null && a05Var.a(tL_updateStarGiftAuctionState.state)) {
            o();
            g(b05Var.a);
        }
    }

    public final void i(TL_update.TL_updateStarGiftAuctionUserState tL_updateStarGiftAuctionUserState) {
        a05 a05Var;
        b05 b05Var = (b05) this.b.get(tL_updateStarGiftAuctionUserState.gift_id);
        if (b05Var != null && (a05Var = b05Var.b) != null) {
            a05Var.e = tL_updateStarGiftAuctionUserState.user_state;
            a05Var.h();
            o();
            g(b05Var.a);
        }
    }

    public final void j(long j, xmc xmcVar) {
        TL_stars.getStarGiftUpgradeAttributes getstargiftupgradeattributes = new TL_stars.getStarGiftUpgradeAttributes();
        getstargiftupgradeattributes.gift_id = j;
        getConnectionsManager().sendRequestTyped(getstargiftupgradeattributes, new tc((byte) 0), new zz4(xmcVar, (byte) 0));
    }

    public final void k(long j, d00 d00Var, long j2, tz tzVar) {
        boolean z;
        b05 b05Var = (b05) this.b.get(j);
        if (b05Var != null && !b05Var.f) {
            if (!d7b.v(this.currentAccount, false).e) {
                d7b.v(this.currentAccount, false).o(new xz4(this, tzVar, j, d00Var, j2));
                return;
            }
            a05 a05Var = b05Var.b;
            if (a05Var != null && a05Var.e.bid_amount > 0) {
                z = true;
            } else {
                z = false;
            }
            b05Var.f = true;
            TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
            TLRPC.TL_inputInvoiceStarGiftAuctionBid tL_inputInvoiceStarGiftAuctionBid = new TLRPC.TL_inputInvoiceStarGiftAuctionBid();
            tL_inputInvoiceStarGiftAuctionBid.gift_id = j;
            tL_inputInvoiceStarGiftAuctionBid.bid_amount = j2;
            tL_inputInvoiceStarGiftAuctionBid.update_bid = z;
            if (d00Var != null) {
                long j3 = d00Var.a;
                if (j3 == 0) {
                    tL_inputInvoiceStarGiftAuctionBid.peer = new TLRPC.TL_inputPeerSelf();
                } else {
                    tL_inputInvoiceStarGiftAuctionBid.peer = getMessagesController().j1(j3);
                }
                tL_inputInvoiceStarGiftAuctionBid.message = d00Var.c;
                tL_inputInvoiceStarGiftAuctionBid.hide_name = d00Var.b;
            } else if (!z) {
                tL_inputInvoiceStarGiftAuctionBid.peer = new TLRPC.TL_inputPeerSelf();
                tL_inputInvoiceStarGiftAuctionBid.hide_name = false;
            }
            tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftAuctionBid;
            getConnectionsManager().sendRequestTyped(tL_payments_getPaymentForm, new tc((byte) 0), new wv0(this, tzVar, b05Var, tL_payments_getPaymentForm, (byte) 1));
            return;
        }
        tzVar.a(Boolean.FALSE, null);
    }

    public final a05 l(long j, d05 d05Var) {
        xt4 xt4Var = this.a;
        Long valueOf = Long.valueOf(j);
        synchronized (((HashMap) xt4Var.c)) {
            qh9 qh9Var = (qh9) ((HashMap) xt4Var.c).get(valueOf);
            if (qh9Var == null) {
                qh9Var = (qh9) xt4Var.b;
                if (qh9Var != null) {
                    xt4Var.b = qh9Var.h;
                    qh9Var.h = null;
                } else {
                    qh9Var = new qh9(0, false);
                }
                ((HashMap) xt4Var.c).put(valueOf, qh9Var);
            }
            qh9Var.add(d05Var);
        }
        m(j);
        return b(j);
    }

    public final void m(long j) {
        int i;
        b05 d = d(j);
        d.e = true;
        bh2 bh2Var = d.d;
        if (bh2Var != null) {
            bm.r(bh2Var);
            d.d = null;
        }
        TL_payments.TL_getStarGiftAuctionState tL_getStarGiftAuctionState = new TL_payments.TL_getStarGiftAuctionState();
        TL_stars.TL_inputStarGiftAuction tL_inputStarGiftAuction = new TL_stars.TL_inputStarGiftAuction();
        tL_inputStarGiftAuction.gift_id = d.a;
        tL_getStarGiftAuctionState.auction = tL_inputStarGiftAuction;
        a05 a05Var = d.b;
        if (a05Var != null) {
            if (a05Var.f()) {
                i = Integer.MAX_VALUE;
            } else {
                TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = a05Var.f;
                if (tL_starGiftAuctionState != null) {
                    i = tL_starGiftAuctionState.version;
                }
            }
            tL_getStarGiftAuctionState.version = i;
            getConnectionsManager().sendRequestTyped(tL_getStarGiftAuctionState, new tc((byte) 0), new tz(this, j, (byte) 2));
        }
        i = 0;
        tL_getStarGiftAuctionState.version = i;
        getConnectionsManager().sendRequestTyped(tL_getStarGiftAuctionState, new tc((byte) 0), new tz(this, j, (byte) 2));
    }

    public final void n(long j, d05 d05Var) {
        xt4 xt4Var = this.a;
        Long valueOf = Long.valueOf(j);
        synchronized (((HashMap) xt4Var.c)) {
            qh9 qh9Var = (qh9) ((HashMap) xt4Var.c).get(valueOf);
            if (qh9Var != null) {
                qh9Var.remove(d05Var);
                if (qh9Var.isEmpty()) {
                    ((HashMap) xt4Var.c).remove(valueOf);
                    qh9Var.h = (qh9) xt4Var.b;
                    xt4Var.b = qh9Var;
                }
            }
        }
        b05 b05Var = (b05) this.b.get(j);
        if (b05Var != null) {
            b05Var.e = this.a.O(Long.valueOf(j));
            bh2 bh2Var = b05Var.d;
            if (bh2Var != null) {
                bm.r(bh2Var);
                b05Var.d = null;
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
            b05 b05Var = (b05) longSparseArray.valueAt(i);
            a05 a05Var = b05Var.b;
            if (a05Var != null && !a05Var.f()) {
                a05 a05Var2 = b05Var.b;
                if (a05Var2.e.bid_amount > 0) {
                    arrayList.add(a05Var2);
                }
            }
        }
        List.EL.sort(arrayList, Comparator$CC.comparingInt(new hn((byte) 5)));
        Iterator it = this.f.iterator();
        while (it.hasNext()) {
            ((c05) it.next()).c(arrayList);
        }
        rv7.f(this.currentAccount).k(rv7.U3, new Object[0]);
    }
}

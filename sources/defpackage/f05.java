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
public final class f05 extends zg0 {
    public static volatile f05[] h = new f05[4];
    public final yt4 a;
    public final LongSparseArray b;
    public final ArrayList c;
    public boolean d;
    public final LongSparseArray e;
    public final rh9 f;

    public f05(int i) {
        super(i);
        this.a = new yt4((byte) 23);
        this.b = new LongSparseArray();
        this.c = new ArrayList();
        this.e = new LongSparseArray();
        this.f = new rh9(0, false);
    }

    public static f05 c(int i) {
        f05 f05Var;
        f05 f05Var2 = h[i];
        if (f05Var2 == null) {
            synchronized (f05.class) {
                f05Var = h[i];
                if (f05Var == null) {
                    f05[] f05VarArr = h;
                    f05 f05Var3 = new f05(i);
                    f05VarArr[i] = f05Var3;
                    f05Var = f05Var3;
                }
            }
            return f05Var;
        }
        return f05Var2;
    }

    public final void a(TL_stars.StarGift starGift, TL_stars.StarGiftAuctionState starGiftAuctionState, TL_stars.TL_StarGiftAuctionUserState tL_StarGiftAuctionUserState) {
        c05 d = d(starGift.id);
        b05 b05Var = d.b;
        if (b05Var == null) {
            b05 b05Var2 = new b05(this.currentAccount, starGift, starGiftAuctionState, tL_StarGiftAuctionUserState);
            d.b = b05Var2;
            b05Var2.h = d.c;
        } else {
            b05Var.d = starGift;
            b05Var.a(starGiftAuctionState);
            b05 b05Var3 = d.b;
            b05Var3.e = tL_StarGiftAuctionUserState;
            b05Var3.h();
        }
        o();
        g(starGift.id);
    }

    public final b05 b(long j) {
        c05 c05Var = (c05) this.b.get(j);
        if (c05Var != null) {
            return c05Var.b;
        }
        return null;
    }

    public final c05 d(long j) {
        LongSparseArray longSparseArray = this.b;
        c05 c05Var = (c05) longSparseArray.get(j);
        if (c05Var == null) {
            c05 c05Var2 = new c05(j);
            longSparseArray.put(j, c05Var2);
            return c05Var2;
        }
        return c05Var;
    }

    public final void e(long j, zmc zmcVar) {
        b05 b05Var;
        c05 c05Var = (c05) this.b.get(j);
        if (c05Var != null && (b05Var = c05Var.b) != null) {
            ArrayList arrayList = c05Var.g;
            if (arrayList != null && b05Var.e.acquired_count == arrayList.size()) {
                zmcVar.a(c05Var.g);
                return;
            }
            TL_payments.TL_getStarGiftAuctionAcquiredGifts tL_getStarGiftAuctionAcquiredGifts = new TL_payments.TL_getStarGiftAuctionAcquiredGifts();
            tL_getStarGiftAuctionAcquiredGifts.gift_id = j;
            getConnectionsManager().sendRequestTyped(tL_getStarGiftAuctionAcquiredGifts, new tc((byte) 0), new p(this, zmcVar, c05Var, (byte) 9));
            return;
        }
        zmcVar.a(null);
    }

    public final void f(long j, TL_payments.TL_StarGiftAuctionState tL_StarGiftAuctionState) {
        a(tL_StarGiftAuctionState.gift, tL_StarGiftAuctionState.state, tL_StarGiftAuctionState.user_state);
        c05 c05Var = (c05) this.b.get(j);
        if (c05Var != null && c05Var.e) {
            bh2 bh2Var = new bh2(this, c05Var, j, (byte) 22);
            c05Var.d = bh2Var;
            bm.g3(bh2Var, tL_StarGiftAuctionState.timeout * 1000);
        }
    }

    public final void g(long j) {
        Iterator it;
        b05 b = b(j);
        yt4 yt4Var = this.a;
        Long valueOf = Long.valueOf(j);
        synchronized (((HashMap) yt4Var.c)) {
            rh9 rh9Var = (rh9) ((HashMap) yt4Var.c).get(valueOf);
            if (rh9Var != null) {
                it = rh9Var.iterator();
            } else {
                it = null;
            }
        }
        if (b != null && it != null) {
            while (it.hasNext()) {
                ((e05) it.next()).q(b);
            }
        }
    }

    public final void h(TL_update.TL_updateStarGiftAuctionState tL_updateStarGiftAuctionState) {
        b05 b05Var;
        c05 c05Var = (c05) this.b.get(tL_updateStarGiftAuctionState.gift_id);
        if (c05Var != null && (b05Var = c05Var.b) != null && b05Var.a(tL_updateStarGiftAuctionState.state)) {
            o();
            g(c05Var.a);
        }
    }

    public final void i(TL_update.TL_updateStarGiftAuctionUserState tL_updateStarGiftAuctionUserState) {
        b05 b05Var;
        c05 c05Var = (c05) this.b.get(tL_updateStarGiftAuctionUserState.gift_id);
        if (c05Var != null && (b05Var = c05Var.b) != null) {
            b05Var.e = tL_updateStarGiftAuctionUserState.user_state;
            b05Var.h();
            o();
            g(c05Var.a);
        }
    }

    public final void j(long j, zmc zmcVar) {
        TL_stars.getStarGiftUpgradeAttributes getstargiftupgradeattributes = new TL_stars.getStarGiftUpgradeAttributes();
        getstargiftupgradeattributes.gift_id = j;
        getConnectionsManager().sendRequestTyped(getstargiftupgradeattributes, new tc((byte) 0), new a05(zmcVar, (byte) 0));
    }

    public final void k(long j, d00 d00Var, long j2, tz tzVar) {
        boolean z;
        c05 c05Var = (c05) this.b.get(j);
        if (c05Var != null && !c05Var.f) {
            if (!e7b.v(this.currentAccount, false).e) {
                e7b.v(this.currentAccount, false).o(new yz4(this, tzVar, j, d00Var, j2));
                return;
            }
            b05 b05Var = c05Var.b;
            if (b05Var != null && b05Var.e.bid_amount > 0) {
                z = true;
            } else {
                z = false;
            }
            c05Var.f = true;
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
            getConnectionsManager().sendRequestTyped(tL_payments_getPaymentForm, new tc((byte) 0), new wv0(this, tzVar, c05Var, tL_payments_getPaymentForm, (byte) 1));
            return;
        }
        tzVar.a(Boolean.FALSE, null);
    }

    public final b05 l(long j, e05 e05Var) {
        yt4 yt4Var = this.a;
        Long valueOf = Long.valueOf(j);
        synchronized (((HashMap) yt4Var.c)) {
            rh9 rh9Var = (rh9) ((HashMap) yt4Var.c).get(valueOf);
            if (rh9Var == null) {
                rh9Var = (rh9) yt4Var.b;
                if (rh9Var != null) {
                    yt4Var.b = rh9Var.h;
                    rh9Var.h = null;
                } else {
                    rh9Var = new rh9(0, false);
                }
                ((HashMap) yt4Var.c).put(valueOf, rh9Var);
            }
            rh9Var.add(e05Var);
        }
        m(j);
        return b(j);
    }

    public final void m(long j) {
        int i;
        c05 d = d(j);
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
        b05 b05Var = d.b;
        if (b05Var != null) {
            if (b05Var.f()) {
                i = Integer.MAX_VALUE;
            } else {
                TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = b05Var.f;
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

    public final void n(long j, e05 e05Var) {
        yt4 yt4Var = this.a;
        Long valueOf = Long.valueOf(j);
        synchronized (((HashMap) yt4Var.c)) {
            rh9 rh9Var = (rh9) ((HashMap) yt4Var.c).get(valueOf);
            if (rh9Var != null) {
                rh9Var.remove(e05Var);
                if (rh9Var.isEmpty()) {
                    ((HashMap) yt4Var.c).remove(valueOf);
                    rh9Var.h = (rh9) yt4Var.b;
                    yt4Var.b = rh9Var;
                }
            }
        }
        c05 c05Var = (c05) this.b.get(j);
        if (c05Var != null) {
            c05Var.e = this.a.O(Long.valueOf(j));
            bh2 bh2Var = c05Var.d;
            if (bh2Var != null) {
                bm.r(bh2Var);
                c05Var.d = null;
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
            c05 c05Var = (c05) longSparseArray.valueAt(i);
            b05 b05Var = c05Var.b;
            if (b05Var != null && !b05Var.f()) {
                b05 b05Var2 = c05Var.b;
                if (b05Var2.e.bid_amount > 0) {
                    arrayList.add(b05Var2);
                }
            }
        }
        List.EL.sort(arrayList, Comparator$CC.comparingInt(new hn((byte) 5)));
        Iterator it = this.f.iterator();
        while (it.hasNext()) {
            ((d05) it.next()).c(arrayList);
        }
        sv7.f(this.currentAccount).k(sv7.U3, new Object[0]);
    }
}

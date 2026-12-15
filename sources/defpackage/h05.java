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
public final class h05 extends zg0 {
    public static volatile h05[] h = new h05[4];
    public final yt4 a;
    public final LongSparseArray b;
    public final ArrayList c;
    public boolean d;
    public final LongSparseArray e;
    public final th9 f;

    public h05(int i) {
        super(i);
        this.a = new yt4((byte) 23);
        this.b = new LongSparseArray();
        this.c = new ArrayList();
        this.e = new LongSparseArray();
        this.f = new th9(0, false);
    }

    public static h05 c(int i) {
        h05 h05Var;
        h05 h05Var2 = h[i];
        if (h05Var2 == null) {
            synchronized (h05.class) {
                h05Var = h[i];
                if (h05Var == null) {
                    h05[] h05VarArr = h;
                    h05 h05Var3 = new h05(i);
                    h05VarArr[i] = h05Var3;
                    h05Var = h05Var3;
                }
            }
            return h05Var;
        }
        return h05Var2;
    }

    public final void a(TL_stars.StarGift starGift, TL_stars.StarGiftAuctionState starGiftAuctionState, TL_stars.TL_StarGiftAuctionUserState tL_StarGiftAuctionUserState) {
        e05 d = d(starGift.id);
        d05 d05Var = d.b;
        if (d05Var == null) {
            d05 d05Var2 = new d05(this.currentAccount, starGift, starGiftAuctionState, tL_StarGiftAuctionUserState);
            d.b = d05Var2;
            d05Var2.h = d.c;
        } else {
            d05Var.d = starGift;
            d05Var.a(starGiftAuctionState);
            d05 d05Var3 = d.b;
            d05Var3.e = tL_StarGiftAuctionUserState;
            d05Var3.h();
        }
        o();
        g(starGift.id);
    }

    public final d05 b(long j) {
        e05 e05Var = (e05) this.b.get(j);
        if (e05Var != null) {
            return e05Var.b;
        }
        return null;
    }

    public final e05 d(long j) {
        LongSparseArray longSparseArray = this.b;
        e05 e05Var = (e05) longSparseArray.get(j);
        if (e05Var == null) {
            e05 e05Var2 = new e05(j);
            longSparseArray.put(j, e05Var2);
            return e05Var2;
        }
        return e05Var;
    }

    public final void e(long j, cnc cncVar) {
        d05 d05Var;
        e05 e05Var = (e05) this.b.get(j);
        if (e05Var != null && (d05Var = e05Var.b) != null) {
            ArrayList arrayList = e05Var.g;
            if (arrayList != null && d05Var.e.acquired_count == arrayList.size()) {
                cncVar.a(e05Var.g);
                return;
            }
            TL_payments.TL_getStarGiftAuctionAcquiredGifts tL_getStarGiftAuctionAcquiredGifts = new TL_payments.TL_getStarGiftAuctionAcquiredGifts();
            tL_getStarGiftAuctionAcquiredGifts.gift_id = j;
            getConnectionsManager().sendRequestTyped(tL_getStarGiftAuctionAcquiredGifts, new tc((byte) 0), new p(this, cncVar, e05Var, (byte) 9));
            return;
        }
        cncVar.a(null);
    }

    public final void f(long j, TL_payments.TL_StarGiftAuctionState tL_StarGiftAuctionState) {
        a(tL_StarGiftAuctionState.gift, tL_StarGiftAuctionState.state, tL_StarGiftAuctionState.user_state);
        e05 e05Var = (e05) this.b.get(j);
        if (e05Var != null && e05Var.e) {
            bh2 bh2Var = new bh2(this, e05Var, j, (byte) 22);
            e05Var.d = bh2Var;
            bm.g3(bh2Var, tL_StarGiftAuctionState.timeout * 1000);
        }
    }

    public final void g(long j) {
        Iterator it;
        d05 b = b(j);
        yt4 yt4Var = this.a;
        Long valueOf = Long.valueOf(j);
        synchronized (((HashMap) yt4Var.c)) {
            th9 th9Var = (th9) ((HashMap) yt4Var.c).get(valueOf);
            if (th9Var != null) {
                it = th9Var.iterator();
            } else {
                it = null;
            }
        }
        if (b != null && it != null) {
            while (it.hasNext()) {
                ((g05) it.next()).q(b);
            }
        }
    }

    public final void h(TL_update.TL_updateStarGiftAuctionState tL_updateStarGiftAuctionState) {
        d05 d05Var;
        e05 e05Var = (e05) this.b.get(tL_updateStarGiftAuctionState.gift_id);
        if (e05Var != null && (d05Var = e05Var.b) != null && d05Var.a(tL_updateStarGiftAuctionState.state)) {
            o();
            g(e05Var.a);
        }
    }

    public final void i(TL_update.TL_updateStarGiftAuctionUserState tL_updateStarGiftAuctionUserState) {
        d05 d05Var;
        e05 e05Var = (e05) this.b.get(tL_updateStarGiftAuctionUserState.gift_id);
        if (e05Var != null && (d05Var = e05Var.b) != null) {
            d05Var.e = tL_updateStarGiftAuctionUserState.user_state;
            d05Var.h();
            o();
            g(e05Var.a);
        }
    }

    public final void j(long j, cnc cncVar) {
        TL_stars.getStarGiftUpgradeAttributes getstargiftupgradeattributes = new TL_stars.getStarGiftUpgradeAttributes();
        getstargiftupgradeattributes.gift_id = j;
        getConnectionsManager().sendRequestTyped(getstargiftupgradeattributes, new tc((byte) 0), new c05(cncVar, (byte) 0));
    }

    public final void k(long j, d00 d00Var, long j2, tz tzVar) {
        boolean z;
        e05 e05Var = (e05) this.b.get(j);
        if (e05Var != null && !e05Var.f) {
            if (!g7b.v(this.currentAccount, false).e) {
                g7b.v(this.currentAccount, false).o(new a05(this, tzVar, j, d00Var, j2));
                return;
            }
            d05 d05Var = e05Var.b;
            if (d05Var != null && d05Var.e.bid_amount > 0) {
                z = true;
            } else {
                z = false;
            }
            e05Var.f = true;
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
            getConnectionsManager().sendRequestTyped(tL_payments_getPaymentForm, new tc((byte) 0), new wv0(this, tzVar, e05Var, tL_payments_getPaymentForm, (byte) 1));
            return;
        }
        tzVar.a(Boolean.FALSE, null);
    }

    public final d05 l(long j, g05 g05Var) {
        yt4 yt4Var = this.a;
        Long valueOf = Long.valueOf(j);
        synchronized (((HashMap) yt4Var.c)) {
            th9 th9Var = (th9) ((HashMap) yt4Var.c).get(valueOf);
            if (th9Var == null) {
                th9Var = (th9) yt4Var.b;
                if (th9Var != null) {
                    yt4Var.b = th9Var.h;
                    th9Var.h = null;
                } else {
                    th9Var = new th9(0, false);
                }
                ((HashMap) yt4Var.c).put(valueOf, th9Var);
            }
            th9Var.add(g05Var);
        }
        m(j);
        return b(j);
    }

    public final void m(long j) {
        int i;
        e05 d = d(j);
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
        d05 d05Var = d.b;
        if (d05Var != null) {
            if (d05Var.f()) {
                i = Integer.MAX_VALUE;
            } else {
                TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = d05Var.f;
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

    public final void n(long j, g05 g05Var) {
        yt4 yt4Var = this.a;
        Long valueOf = Long.valueOf(j);
        synchronized (((HashMap) yt4Var.c)) {
            th9 th9Var = (th9) ((HashMap) yt4Var.c).get(valueOf);
            if (th9Var != null) {
                th9Var.remove(g05Var);
                if (th9Var.isEmpty()) {
                    ((HashMap) yt4Var.c).remove(valueOf);
                    th9Var.h = (th9) yt4Var.b;
                    yt4Var.b = th9Var;
                }
            }
        }
        e05 e05Var = (e05) this.b.get(j);
        if (e05Var != null) {
            e05Var.e = this.a.O(Long.valueOf(j));
            bh2 bh2Var = e05Var.d;
            if (bh2Var != null) {
                bm.r(bh2Var);
                e05Var.d = null;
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
            e05 e05Var = (e05) longSparseArray.valueAt(i);
            d05 d05Var = e05Var.b;
            if (d05Var != null && !d05Var.f()) {
                d05 d05Var2 = e05Var.b;
                if (d05Var2.e.bid_amount > 0) {
                    arrayList.add(d05Var2);
                }
            }
        }
        List.EL.sort(arrayList, Comparator$CC.comparingInt(new hn((byte) 5)));
        Iterator it = this.f.iterator();
        while (it.hasNext()) {
            ((f05) it.next()).c(arrayList);
        }
        uv7.f(this.currentAccount).k(uv7.U3, new Object[0]);
    }
}

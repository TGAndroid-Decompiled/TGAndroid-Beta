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
import org.telegram.tlgen.TLMethod_payments_getPaymentForm;
import org.telegram.tlgen.TLMethod_payments_getStarGiftAuctionAcquiredGifts;
import org.telegram.tlgen.TLMethod_payments_getStarGiftAuctionState;
import org.telegram.tlgen.TLMethod_payments_getStarGiftUpgradeAttributes;
public final class l05 extends zg0 {
    public static volatile l05[] h = new l05[4];
    public final fn4 a;
    public final LongSparseArray b;
    public final ArrayList c;
    public boolean d;
    public final LongSparseArray e;
    public final oj9 f;

    public l05(int i) {
        super(i);
        this.a = new fn4((byte) 21);
        this.b = new LongSparseArray();
        this.c = new ArrayList();
        this.e = new LongSparseArray();
        this.f = new oj9(0, false);
    }

    public static l05 c(int i) {
        l05 l05Var;
        l05 l05Var2 = h[i];
        if (l05Var2 == null) {
            synchronized (l05.class) {
                l05Var = h[i];
                if (l05Var == null) {
                    l05[] l05VarArr = h;
                    l05 l05Var3 = new l05(i);
                    l05VarArr[i] = l05Var3;
                    l05Var = l05Var3;
                }
            }
            return l05Var;
        }
        return l05Var2;
    }

    public final void a(TL_stars.StarGift starGift, TL_stars.StarGiftAuctionState starGiftAuctionState, TL_stars.TL_StarGiftAuctionUserState tL_StarGiftAuctionUserState) {
        i05 d = d(starGift.id);
        h05 h05Var = d.b;
        if (h05Var == null) {
            h05 h05Var2 = new h05(this.currentAccount, starGift, starGiftAuctionState, tL_StarGiftAuctionUserState);
            d.b = h05Var2;
            h05Var2.h = d.c;
        } else {
            h05Var.d = starGift;
            h05Var.a(starGiftAuctionState);
            h05 h05Var3 = d.b;
            h05Var3.e = tL_StarGiftAuctionUserState;
            h05Var3.h();
        }
        o();
        g(starGift.id);
    }

    public final h05 b(long j) {
        i05 i05Var = (i05) this.b.get(j);
        if (i05Var != null) {
            return i05Var.b;
        }
        return null;
    }

    public final i05 d(long j) {
        LongSparseArray longSparseArray = this.b;
        i05 i05Var = (i05) longSparseArray.get(j);
        if (i05Var == null) {
            i05 i05Var2 = new i05(j);
            longSparseArray.put(j, i05Var2);
            return i05Var2;
        }
        return i05Var;
    }

    public final void e(long j, cqc cqcVar) {
        h05 h05Var;
        i05 i05Var = (i05) this.b.get(j);
        if (i05Var != null && (h05Var = i05Var.b) != null) {
            ArrayList arrayList = i05Var.g;
            if (arrayList != null && h05Var.e.acquired_count == arrayList.size()) {
                cqcVar.a(i05Var.g);
                return;
            }
            TLMethod_payments_getStarGiftAuctionAcquiredGifts tLMethod_payments_getStarGiftAuctionAcquiredGifts = new TLMethod_payments_getStarGiftAuctionAcquiredGifts();
            tLMethod_payments_getStarGiftAuctionAcquiredGifts.gift_id = j;
            getConnectionsManager().sendRequestTyped(tLMethod_payments_getStarGiftAuctionAcquiredGifts, new tc((byte) 0), new p(this, cqcVar, i05Var, (byte) 9));
            return;
        }
        cqcVar.a(null);
    }

    public final void f(long j, TL_payments.TL_StarGiftAuctionState tL_StarGiftAuctionState) {
        a(tL_StarGiftAuctionState.gift, tL_StarGiftAuctionState.state, tL_StarGiftAuctionState.user_state);
        i05 i05Var = (i05) this.b.get(j);
        if (i05Var != null && i05Var.e) {
            bh2 bh2Var = new bh2(this, i05Var, j, (byte) 22);
            i05Var.d = bh2Var;
            bm.h3(bh2Var, tL_StarGiftAuctionState.timeout * 1000);
        }
    }

    public final void g(long j) {
        Iterator it;
        h05 b = b(j);
        fn4 fn4Var = this.a;
        Long valueOf = Long.valueOf(j);
        synchronized (((HashMap) fn4Var.c)) {
            oj9 oj9Var = (oj9) ((HashMap) fn4Var.c).get(valueOf);
            if (oj9Var != null) {
                it = oj9Var.iterator();
            } else {
                it = null;
            }
        }
        if (b != null && it != null) {
            while (it.hasNext()) {
                ((k05) it.next()).q(b);
            }
        }
    }

    public final void h(TL_update.TL_updateStarGiftAuctionState tL_updateStarGiftAuctionState) {
        h05 h05Var;
        i05 i05Var = (i05) this.b.get(tL_updateStarGiftAuctionState.gift_id);
        if (i05Var != null && (h05Var = i05Var.b) != null && h05Var.a(tL_updateStarGiftAuctionState.state)) {
            o();
            g(i05Var.a);
        }
    }

    public final void i(TL_update.TL_updateStarGiftAuctionUserState tL_updateStarGiftAuctionUserState) {
        h05 h05Var;
        i05 i05Var = (i05) this.b.get(tL_updateStarGiftAuctionUserState.gift_id);
        if (i05Var != null && (h05Var = i05Var.b) != null) {
            h05Var.e = tL_updateStarGiftAuctionUserState.user_state;
            h05Var.h();
            o();
            g(i05Var.a);
        }
    }

    public final void j(long j, cqc cqcVar) {
        TLMethod_payments_getStarGiftUpgradeAttributes tLMethod_payments_getStarGiftUpgradeAttributes = new TLMethod_payments_getStarGiftUpgradeAttributes();
        tLMethod_payments_getStarGiftUpgradeAttributes.gift_id = j;
        getConnectionsManager().sendRequestTyped(tLMethod_payments_getStarGiftUpgradeAttributes, new tc((byte) 0), new g05(cqcVar, (byte) 0));
    }

    public final void k(long j, e00 e00Var, long j2, uz uzVar) {
        boolean z;
        i05 i05Var = (i05) this.b.get(j);
        if (i05Var != null && !i05Var.f) {
            if (!a9b.v(this.currentAccount, false).e) {
                a9b.v(this.currentAccount, false).o(new e05(this, uzVar, j, e00Var, j2));
                return;
            }
            h05 h05Var = i05Var.b;
            if (h05Var != null && h05Var.e.bid_amount > 0) {
                z = true;
            } else {
                z = false;
            }
            i05Var.f = true;
            TLMethod_payments_getPaymentForm tLMethod_payments_getPaymentForm = new TLMethod_payments_getPaymentForm();
            TLRPC.TL_inputInvoiceStarGiftAuctionBid tL_inputInvoiceStarGiftAuctionBid = new TLRPC.TL_inputInvoiceStarGiftAuctionBid();
            tL_inputInvoiceStarGiftAuctionBid.gift_id = j;
            tL_inputInvoiceStarGiftAuctionBid.bid_amount = j2;
            tL_inputInvoiceStarGiftAuctionBid.update_bid = z;
            if (e00Var != null) {
                long j3 = e00Var.a;
                if (j3 == 0) {
                    tL_inputInvoiceStarGiftAuctionBid.peer = new TLRPC.TL_inputPeerSelf();
                } else {
                    tL_inputInvoiceStarGiftAuctionBid.peer = getMessagesController().l1(j3);
                }
                tL_inputInvoiceStarGiftAuctionBid.message = e00Var.c;
                tL_inputInvoiceStarGiftAuctionBid.hide_name = e00Var.b;
            } else if (!z) {
                tL_inputInvoiceStarGiftAuctionBid.peer = new TLRPC.TL_inputPeerSelf();
                tL_inputInvoiceStarGiftAuctionBid.hide_name = false;
            }
            tLMethod_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftAuctionBid;
            getConnectionsManager().sendRequestTyped(tLMethod_payments_getPaymentForm, new tc((byte) 0), new sv0(this, uzVar, i05Var, tLMethod_payments_getPaymentForm, (byte) 1));
            return;
        }
        uzVar.a(Boolean.FALSE, null);
    }

    public final h05 l(long j, k05 k05Var) {
        fn4 fn4Var = this.a;
        Long valueOf = Long.valueOf(j);
        synchronized (((HashMap) fn4Var.c)) {
            oj9 oj9Var = (oj9) ((HashMap) fn4Var.c).get(valueOf);
            if (oj9Var == null) {
                oj9Var = (oj9) fn4Var.b;
                if (oj9Var != null) {
                    fn4Var.b = oj9Var.h;
                    oj9Var.h = null;
                } else {
                    oj9Var = new oj9(0, false);
                }
                ((HashMap) fn4Var.c).put(valueOf, oj9Var);
            }
            oj9Var.add(k05Var);
        }
        m(j);
        return b(j);
    }

    public final void m(long j) {
        int i;
        i05 d = d(j);
        d.e = true;
        bh2 bh2Var = d.d;
        if (bh2Var != null) {
            bm.r(bh2Var);
            d.d = null;
        }
        TLMethod_payments_getStarGiftAuctionState tLMethod_payments_getStarGiftAuctionState = new TLMethod_payments_getStarGiftAuctionState();
        TL_stars.TL_inputStarGiftAuction tL_inputStarGiftAuction = new TL_stars.TL_inputStarGiftAuction();
        tL_inputStarGiftAuction.gift_id = d.a;
        tLMethod_payments_getStarGiftAuctionState.auction = tL_inputStarGiftAuction;
        h05 h05Var = d.b;
        if (h05Var != null) {
            if (h05Var.f()) {
                i = Integer.MAX_VALUE;
            } else {
                TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = h05Var.f;
                if (tL_starGiftAuctionState != null) {
                    i = tL_starGiftAuctionState.version;
                }
            }
            tLMethod_payments_getStarGiftAuctionState.version = i;
            getConnectionsManager().sendRequestTyped(tLMethod_payments_getStarGiftAuctionState, new tc((byte) 0), new uz(this, j, (byte) 2));
        }
        i = 0;
        tLMethod_payments_getStarGiftAuctionState.version = i;
        getConnectionsManager().sendRequestTyped(tLMethod_payments_getStarGiftAuctionState, new tc((byte) 0), new uz(this, j, (byte) 2));
    }

    public final void n(long j, k05 k05Var) {
        fn4 fn4Var = this.a;
        Long valueOf = Long.valueOf(j);
        synchronized (((HashMap) fn4Var.c)) {
            oj9 oj9Var = (oj9) ((HashMap) fn4Var.c).get(valueOf);
            if (oj9Var != null) {
                oj9Var.remove(k05Var);
                if (oj9Var.isEmpty()) {
                    ((HashMap) fn4Var.c).remove(valueOf);
                    oj9Var.h = (oj9) fn4Var.b;
                    fn4Var.b = oj9Var;
                }
            }
        }
        i05 i05Var = (i05) this.b.get(j);
        if (i05Var != null) {
            i05Var.e = this.a.t(Long.valueOf(j));
            bh2 bh2Var = i05Var.d;
            if (bh2Var != null) {
                bm.r(bh2Var);
                i05Var.d = null;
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
            i05 i05Var = (i05) longSparseArray.valueAt(i);
            h05 h05Var = i05Var.b;
            if (h05Var != null && !h05Var.f()) {
                h05 h05Var2 = i05Var.b;
                if (h05Var2.e.bid_amount > 0) {
                    arrayList.add(h05Var2);
                }
            }
        }
        List.EL.sort(arrayList, Comparator$CC.comparingInt(new hn((byte) 5)));
        Iterator it = this.f.iterator();
        while (it.hasNext()) {
            ((j05) it.next()).c(arrayList);
        }
        xw7.f(this.currentAccount).k(xw7.X3, new Object[0]);
    }
}

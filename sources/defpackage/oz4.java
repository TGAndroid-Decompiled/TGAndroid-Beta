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
public final class oz4 extends zg0 {
    public static volatile oz4[] h = new oz4[4];
    public final it4 a;
    public final LongSparseArray b;
    public final ArrayList c;
    public boolean d;
    public final LongSparseArray e;
    public final lg9 f;

    public oz4(int i) {
        super(i);
        this.a = new it4((byte) 23);
        this.b = new LongSparseArray();
        this.c = new ArrayList();
        this.e = new LongSparseArray();
        this.f = new lg9(0, false);
    }

    public static oz4 c(int i) {
        oz4 oz4Var;
        oz4 oz4Var2 = h[i];
        if (oz4Var2 == null) {
            synchronized (oz4.class) {
                oz4Var = h[i];
                if (oz4Var == null) {
                    oz4[] oz4VarArr = h;
                    oz4 oz4Var3 = new oz4(i);
                    oz4VarArr[i] = oz4Var3;
                    oz4Var = oz4Var3;
                }
            }
            return oz4Var;
        }
        return oz4Var2;
    }

    public final void a(TL_stars.StarGift starGift, TL_stars.StarGiftAuctionState starGiftAuctionState, TL_stars.TL_StarGiftAuctionUserState tL_StarGiftAuctionUserState) {
        lz4 d = d(starGift.id);
        kz4 kz4Var = d.b;
        if (kz4Var == null) {
            kz4 kz4Var2 = new kz4(this.currentAccount, starGift, starGiftAuctionState, tL_StarGiftAuctionUserState);
            d.b = kz4Var2;
            kz4Var2.h = d.c;
        } else {
            kz4Var.d = starGift;
            kz4Var.a(starGiftAuctionState);
            kz4 kz4Var3 = d.b;
            kz4Var3.e = tL_StarGiftAuctionUserState;
            kz4Var3.h();
        }
        o();
        g(starGift.id);
    }

    public final kz4 b(long j) {
        lz4 lz4Var = (lz4) this.b.get(j);
        if (lz4Var != null) {
            return lz4Var.b;
        }
        return null;
    }

    public final lz4 d(long j) {
        LongSparseArray longSparseArray = this.b;
        lz4 lz4Var = (lz4) longSparseArray.get(j);
        if (lz4Var == null) {
            lz4 lz4Var2 = new lz4(j);
            longSparseArray.put(j, lz4Var2);
            return lz4Var2;
        }
        return lz4Var;
    }

    public final void e(long j, xkc xkcVar) {
        kz4 kz4Var;
        lz4 lz4Var = (lz4) this.b.get(j);
        if (lz4Var != null && (kz4Var = lz4Var.b) != null) {
            ArrayList arrayList = lz4Var.g;
            if (arrayList != null && kz4Var.e.acquired_count == arrayList.size()) {
                xkcVar.a(lz4Var.g);
                return;
            }
            TL_payments.TL_getStarGiftAuctionAcquiredGifts tL_getStarGiftAuctionAcquiredGifts = new TL_payments.TL_getStarGiftAuctionAcquiredGifts();
            tL_getStarGiftAuctionAcquiredGifts.gift_id = j;
            getConnectionsManager().sendRequestTyped(tL_getStarGiftAuctionAcquiredGifts, new sc((byte) 0), new p(this, xkcVar, lz4Var, (byte) 9));
            return;
        }
        xkcVar.a(null);
    }

    public final void f(long j, TL_payments.TL_StarGiftAuctionState tL_StarGiftAuctionState) {
        a(tL_StarGiftAuctionState.gift, tL_StarGiftAuctionState.state, tL_StarGiftAuctionState.user_state);
        lz4 lz4Var = (lz4) this.b.get(j);
        if (lz4Var != null && lz4Var.e) {
            sg2 sg2Var = new sg2(this, lz4Var, j, (byte) 22);
            lz4Var.d = sg2Var;
            am.g3(sg2Var, tL_StarGiftAuctionState.timeout * 1000);
        }
    }

    public final void g(long j) {
        Iterator it;
        kz4 b = b(j);
        it4 it4Var = this.a;
        Long valueOf = Long.valueOf(j);
        synchronized (((HashMap) it4Var.c)) {
            lg9 lg9Var = (lg9) ((HashMap) it4Var.c).get(valueOf);
            if (lg9Var != null) {
                it = lg9Var.iterator();
            } else {
                it = null;
            }
        }
        if (b != null && it != null) {
            while (it.hasNext()) {
                ((nz4) it.next()).r(b);
            }
        }
    }

    public final void h(TL_update.TL_updateStarGiftAuctionState tL_updateStarGiftAuctionState) {
        kz4 kz4Var;
        lz4 lz4Var = (lz4) this.b.get(tL_updateStarGiftAuctionState.gift_id);
        if (lz4Var != null && (kz4Var = lz4Var.b) != null && kz4Var.a(tL_updateStarGiftAuctionState.state)) {
            o();
            g(lz4Var.a);
        }
    }

    public final void i(TL_update.TL_updateStarGiftAuctionUserState tL_updateStarGiftAuctionUserState) {
        kz4 kz4Var;
        lz4 lz4Var = (lz4) this.b.get(tL_updateStarGiftAuctionUserState.gift_id);
        if (lz4Var != null && (kz4Var = lz4Var.b) != null) {
            kz4Var.e = tL_updateStarGiftAuctionUserState.user_state;
            kz4Var.h();
            o();
            g(lz4Var.a);
        }
    }

    public final void j(long j, xkc xkcVar) {
        TL_stars.getStarGiftUpgradeAttributes getstargiftupgradeattributes = new TL_stars.getStarGiftUpgradeAttributes();
        getstargiftupgradeattributes.gift_id = j;
        getConnectionsManager().sendRequestTyped(getstargiftupgradeattributes, new sc((byte) 0), new jz4(xkcVar, (byte) 0));
    }

    public final void k(long j, c00 c00Var, long j2, sz szVar) {
        boolean z;
        lz4 lz4Var = (lz4) this.b.get(j);
        if (lz4Var != null && !lz4Var.f) {
            if (!o5b.v(this.currentAccount, false).e) {
                o5b.v(this.currentAccount, false).o(new hz4(this, szVar, j, c00Var, j2));
                return;
            }
            kz4 kz4Var = lz4Var.b;
            if (kz4Var != null && kz4Var.e.bid_amount > 0) {
                z = true;
            } else {
                z = false;
            }
            lz4Var.f = true;
            TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
            TLRPC.TL_inputInvoiceStarGiftAuctionBid tL_inputInvoiceStarGiftAuctionBid = new TLRPC.TL_inputInvoiceStarGiftAuctionBid();
            tL_inputInvoiceStarGiftAuctionBid.gift_id = j;
            tL_inputInvoiceStarGiftAuctionBid.bid_amount = j2;
            tL_inputInvoiceStarGiftAuctionBid.update_bid = z;
            if (c00Var != null) {
                long j3 = c00Var.a;
                if (j3 == 0) {
                    tL_inputInvoiceStarGiftAuctionBid.peer = new TLRPC.TL_inputPeerSelf();
                } else {
                    tL_inputInvoiceStarGiftAuctionBid.peer = getMessagesController().j1(j3);
                }
                tL_inputInvoiceStarGiftAuctionBid.message = c00Var.c;
                tL_inputInvoiceStarGiftAuctionBid.hide_name = c00Var.b;
            } else if (!z) {
                tL_inputInvoiceStarGiftAuctionBid.peer = new TLRPC.TL_inputPeerSelf();
                tL_inputInvoiceStarGiftAuctionBid.hide_name = false;
            }
            tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftAuctionBid;
            getConnectionsManager().sendRequestTyped(tL_payments_getPaymentForm, new sc((byte) 0), new wv0(this, szVar, lz4Var, tL_payments_getPaymentForm, (byte) 1));
            return;
        }
        szVar.a(Boolean.FALSE, null);
    }

    public final kz4 l(long j, nz4 nz4Var) {
        it4 it4Var = this.a;
        Long valueOf = Long.valueOf(j);
        synchronized (((HashMap) it4Var.c)) {
            lg9 lg9Var = (lg9) ((HashMap) it4Var.c).get(valueOf);
            if (lg9Var == null) {
                lg9Var = (lg9) it4Var.b;
                if (lg9Var != null) {
                    it4Var.b = lg9Var.h;
                    lg9Var.h = null;
                } else {
                    lg9Var = new lg9(0, false);
                }
                ((HashMap) it4Var.c).put(valueOf, lg9Var);
            }
            lg9Var.add(nz4Var);
        }
        m(j);
        return b(j);
    }

    public final void m(long j) {
        int i;
        lz4 d = d(j);
        d.e = true;
        sg2 sg2Var = d.d;
        if (sg2Var != null) {
            am.r(sg2Var);
            d.d = null;
        }
        TL_payments.TL_getStarGiftAuctionState tL_getStarGiftAuctionState = new TL_payments.TL_getStarGiftAuctionState();
        TL_stars.TL_inputStarGiftAuction tL_inputStarGiftAuction = new TL_stars.TL_inputStarGiftAuction();
        tL_inputStarGiftAuction.gift_id = d.a;
        tL_getStarGiftAuctionState.auction = tL_inputStarGiftAuction;
        kz4 kz4Var = d.b;
        if (kz4Var != null) {
            if (kz4Var.f()) {
                i = Integer.MAX_VALUE;
            } else {
                TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = kz4Var.f;
                if (tL_starGiftAuctionState != null) {
                    i = tL_starGiftAuctionState.version;
                }
            }
            tL_getStarGiftAuctionState.version = i;
            getConnectionsManager().sendRequestTyped(tL_getStarGiftAuctionState, new sc((byte) 0), new sz(this, j, (byte) 2));
        }
        i = 0;
        tL_getStarGiftAuctionState.version = i;
        getConnectionsManager().sendRequestTyped(tL_getStarGiftAuctionState, new sc((byte) 0), new sz(this, j, (byte) 2));
    }

    public final void n(long j, nz4 nz4Var) {
        it4 it4Var = this.a;
        Long valueOf = Long.valueOf(j);
        synchronized (((HashMap) it4Var.c)) {
            lg9 lg9Var = (lg9) ((HashMap) it4Var.c).get(valueOf);
            if (lg9Var != null) {
                lg9Var.remove(nz4Var);
                if (lg9Var.isEmpty()) {
                    ((HashMap) it4Var.c).remove(valueOf);
                    lg9Var.h = (lg9) it4Var.b;
                    it4Var.b = lg9Var;
                }
            }
        }
        lz4 lz4Var = (lz4) this.b.get(j);
        if (lz4Var != null) {
            lz4Var.e = this.a.E(Long.valueOf(j));
            sg2 sg2Var = lz4Var.d;
            if (sg2Var != null) {
                am.r(sg2Var);
                lz4Var.d = null;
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
            lz4 lz4Var = (lz4) longSparseArray.valueAt(i);
            kz4 kz4Var = lz4Var.b;
            if (kz4Var != null && !kz4Var.f()) {
                kz4 kz4Var2 = lz4Var.b;
                if (kz4Var2.e.bid_amount > 0) {
                    arrayList.add(kz4Var2);
                }
            }
        }
        List.EL.sort(arrayList, Comparator$CC.comparingInt(new gn((byte) 5)));
        Iterator it = this.f.iterator();
        while (it.hasNext()) {
            ((mz4) it.next()).c(arrayList);
        }
        ru7.f(this.currentAccount).k(ru7.U3, new Object[0]);
    }
}

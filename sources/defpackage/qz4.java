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
public final class qz4 extends zg0 {
    public static volatile qz4[] h = new qz4[4];
    public final kt4 a;
    public final LongSparseArray b;
    public final ArrayList c;
    public boolean d;
    public final LongSparseArray e;
    public final ug9 f;

    public qz4(int i) {
        super(i);
        this.a = new kt4((byte) 23);
        this.b = new LongSparseArray();
        this.c = new ArrayList();
        this.e = new LongSparseArray();
        this.f = new ug9(0, false);
    }

    public static qz4 c(int i) {
        qz4 qz4Var;
        qz4 qz4Var2 = h[i];
        if (qz4Var2 == null) {
            synchronized (qz4.class) {
                qz4Var = h[i];
                if (qz4Var == null) {
                    qz4[] qz4VarArr = h;
                    qz4 qz4Var3 = new qz4(i);
                    qz4VarArr[i] = qz4Var3;
                    qz4Var = qz4Var3;
                }
            }
            return qz4Var;
        }
        return qz4Var2;
    }

    public final void a(TL_stars.StarGift starGift, TL_stars.StarGiftAuctionState starGiftAuctionState, TL_stars.TL_StarGiftAuctionUserState tL_StarGiftAuctionUserState) {
        nz4 d = d(starGift.id);
        mz4 mz4Var = d.b;
        if (mz4Var == null) {
            mz4 mz4Var2 = new mz4(this.currentAccount, starGift, starGiftAuctionState, tL_StarGiftAuctionUserState);
            d.b = mz4Var2;
            mz4Var2.h = d.c;
        } else {
            mz4Var.d = starGift;
            mz4Var.a(starGiftAuctionState);
            mz4 mz4Var3 = d.b;
            mz4Var3.e = tL_StarGiftAuctionUserState;
            mz4Var3.h();
        }
        o();
        g(starGift.id);
    }

    public final mz4 b(long j) {
        nz4 nz4Var = (nz4) this.b.get(j);
        if (nz4Var != null) {
            return nz4Var.b;
        }
        return null;
    }

    public final nz4 d(long j) {
        LongSparseArray longSparseArray = this.b;
        nz4 nz4Var = (nz4) longSparseArray.get(j);
        if (nz4Var == null) {
            nz4 nz4Var2 = new nz4(j);
            longSparseArray.put(j, nz4Var2);
            return nz4Var2;
        }
        return nz4Var;
    }

    public final void e(long j, glc glcVar) {
        mz4 mz4Var;
        nz4 nz4Var = (nz4) this.b.get(j);
        if (nz4Var != null && (mz4Var = nz4Var.b) != null) {
            ArrayList arrayList = nz4Var.g;
            if (arrayList != null && mz4Var.e.acquired_count == arrayList.size()) {
                glcVar.a(nz4Var.g);
                return;
            }
            TL_payments.TL_getStarGiftAuctionAcquiredGifts tL_getStarGiftAuctionAcquiredGifts = new TL_payments.TL_getStarGiftAuctionAcquiredGifts();
            tL_getStarGiftAuctionAcquiredGifts.gift_id = j;
            getConnectionsManager().sendRequestTyped(tL_getStarGiftAuctionAcquiredGifts, new tc((byte) 0), new p(this, glcVar, nz4Var, (byte) 9));
            return;
        }
        glcVar.a(null);
    }

    public final void f(long j, TL_payments.TL_StarGiftAuctionState tL_StarGiftAuctionState) {
        a(tL_StarGiftAuctionState.gift, tL_StarGiftAuctionState.state, tL_StarGiftAuctionState.user_state);
        nz4 nz4Var = (nz4) this.b.get(j);
        if (nz4Var != null && nz4Var.e) {
            tg2 tg2Var = new tg2(this, nz4Var, j, (byte) 22);
            nz4Var.d = tg2Var;
            bm.g3(tg2Var, tL_StarGiftAuctionState.timeout * 1000);
        }
    }

    public final void g(long j) {
        Iterator it;
        mz4 b = b(j);
        kt4 kt4Var = this.a;
        Long valueOf = Long.valueOf(j);
        synchronized (((HashMap) kt4Var.c)) {
            ug9 ug9Var = (ug9) ((HashMap) kt4Var.c).get(valueOf);
            if (ug9Var != null) {
                it = ug9Var.iterator();
            } else {
                it = null;
            }
        }
        if (b != null && it != null) {
            while (it.hasNext()) {
                ((pz4) it.next()).q(b);
            }
        }
    }

    public final void h(TL_update.TL_updateStarGiftAuctionState tL_updateStarGiftAuctionState) {
        mz4 mz4Var;
        nz4 nz4Var = (nz4) this.b.get(tL_updateStarGiftAuctionState.gift_id);
        if (nz4Var != null && (mz4Var = nz4Var.b) != null && mz4Var.a(tL_updateStarGiftAuctionState.state)) {
            o();
            g(nz4Var.a);
        }
    }

    public final void i(TL_update.TL_updateStarGiftAuctionUserState tL_updateStarGiftAuctionUserState) {
        mz4 mz4Var;
        nz4 nz4Var = (nz4) this.b.get(tL_updateStarGiftAuctionUserState.gift_id);
        if (nz4Var != null && (mz4Var = nz4Var.b) != null) {
            mz4Var.e = tL_updateStarGiftAuctionUserState.user_state;
            mz4Var.h();
            o();
            g(nz4Var.a);
        }
    }

    public final void j(long j, glc glcVar) {
        TL_stars.getStarGiftUpgradeAttributes getstargiftupgradeattributes = new TL_stars.getStarGiftUpgradeAttributes();
        getstargiftupgradeattributes.gift_id = j;
        getConnectionsManager().sendRequestTyped(getstargiftupgradeattributes, new tc((byte) 0), new lz4(glcVar, (byte) 0));
    }

    public final void k(long j, d00 d00Var, long j2, uz uzVar) {
        boolean z;
        nz4 nz4Var = (nz4) this.b.get(j);
        if (nz4Var != null && !nz4Var.f) {
            if (!s5b.v(this.currentAccount, false).e) {
                s5b.v(this.currentAccount, false).o(new jz4(this, uzVar, j, d00Var, j2));
                return;
            }
            mz4 mz4Var = nz4Var.b;
            if (mz4Var != null && mz4Var.e.bid_amount > 0) {
                z = true;
            } else {
                z = false;
            }
            nz4Var.f = true;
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
            getConnectionsManager().sendRequestTyped(tL_payments_getPaymentForm, new tc((byte) 0), new wv0(this, uzVar, nz4Var, tL_payments_getPaymentForm, (byte) 1));
            return;
        }
        uzVar.a(Boolean.FALSE, null);
    }

    public final mz4 l(long j, pz4 pz4Var) {
        kt4 kt4Var = this.a;
        Long valueOf = Long.valueOf(j);
        synchronized (((HashMap) kt4Var.c)) {
            ug9 ug9Var = (ug9) ((HashMap) kt4Var.c).get(valueOf);
            if (ug9Var == null) {
                ug9Var = (ug9) kt4Var.b;
                if (ug9Var != null) {
                    kt4Var.b = ug9Var.h;
                    ug9Var.h = null;
                } else {
                    ug9Var = new ug9(0, false);
                }
                ((HashMap) kt4Var.c).put(valueOf, ug9Var);
            }
            ug9Var.add(pz4Var);
        }
        m(j);
        return b(j);
    }

    public final void m(long j) {
        int i;
        nz4 d = d(j);
        d.e = true;
        tg2 tg2Var = d.d;
        if (tg2Var != null) {
            bm.r(tg2Var);
            d.d = null;
        }
        TL_payments.TL_getStarGiftAuctionState tL_getStarGiftAuctionState = new TL_payments.TL_getStarGiftAuctionState();
        TL_stars.TL_inputStarGiftAuction tL_inputStarGiftAuction = new TL_stars.TL_inputStarGiftAuction();
        tL_inputStarGiftAuction.gift_id = d.a;
        tL_getStarGiftAuctionState.auction = tL_inputStarGiftAuction;
        mz4 mz4Var = d.b;
        if (mz4Var != null) {
            if (mz4Var.f()) {
                i = Integer.MAX_VALUE;
            } else {
                TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = mz4Var.f;
                if (tL_starGiftAuctionState != null) {
                    i = tL_starGiftAuctionState.version;
                }
            }
            tL_getStarGiftAuctionState.version = i;
            getConnectionsManager().sendRequestTyped(tL_getStarGiftAuctionState, new tc((byte) 0), new uz(this, j, (byte) 2));
        }
        i = 0;
        tL_getStarGiftAuctionState.version = i;
        getConnectionsManager().sendRequestTyped(tL_getStarGiftAuctionState, new tc((byte) 0), new uz(this, j, (byte) 2));
    }

    public final void n(long j, pz4 pz4Var) {
        kt4 kt4Var = this.a;
        Long valueOf = Long.valueOf(j);
        synchronized (((HashMap) kt4Var.c)) {
            ug9 ug9Var = (ug9) ((HashMap) kt4Var.c).get(valueOf);
            if (ug9Var != null) {
                ug9Var.remove(pz4Var);
                if (ug9Var.isEmpty()) {
                    ((HashMap) kt4Var.c).remove(valueOf);
                    ug9Var.h = (ug9) kt4Var.b;
                    kt4Var.b = ug9Var;
                }
            }
        }
        nz4 nz4Var = (nz4) this.b.get(j);
        if (nz4Var != null) {
            nz4Var.e = this.a.E(Long.valueOf(j));
            tg2 tg2Var = nz4Var.d;
            if (tg2Var != null) {
                bm.r(tg2Var);
                nz4Var.d = null;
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
            nz4 nz4Var = (nz4) longSparseArray.valueAt(i);
            mz4 mz4Var = nz4Var.b;
            if (mz4Var != null && !mz4Var.f()) {
                mz4 mz4Var2 = nz4Var.b;
                if (mz4Var2.e.bid_amount > 0) {
                    arrayList.add(mz4Var2);
                }
            }
        }
        List.EL.sort(arrayList, Comparator$CC.comparingInt(new hn((byte) 5)));
        Iterator it = this.f.iterator();
        while (it.hasNext()) {
            ((oz4) it.next()).c(arrayList);
        }
        dv7.f(this.currentAccount).k(dv7.U3, new Object[0]);
    }
}

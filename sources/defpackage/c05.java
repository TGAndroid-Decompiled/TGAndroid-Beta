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
public final class c05 extends zg0 {
    public static volatile c05[] h = new c05[4];
    public final vt4 a;
    public final LongSparseArray b;
    public final ArrayList c;
    public boolean d;
    public final LongSparseArray e;
    public final nh9 f;

    public c05(int i) {
        super(i);
        this.a = new vt4((byte) 23);
        this.b = new LongSparseArray();
        this.c = new ArrayList();
        this.e = new LongSparseArray();
        this.f = new nh9(0, false);
    }

    public static c05 c(int i) {
        c05 c05Var;
        c05 c05Var2 = h[i];
        if (c05Var2 == null) {
            synchronized (c05.class) {
                c05Var = h[i];
                if (c05Var == null) {
                    c05[] c05VarArr = h;
                    c05 c05Var3 = new c05(i);
                    c05VarArr[i] = c05Var3;
                    c05Var = c05Var3;
                }
            }
            return c05Var;
        }
        return c05Var2;
    }

    public final void a(TL_stars.StarGift starGift, TL_stars.StarGiftAuctionState starGiftAuctionState, TL_stars.TL_StarGiftAuctionUserState tL_StarGiftAuctionUserState) {
        zz4 d = d(starGift.id);
        yz4 yz4Var = d.b;
        if (yz4Var == null) {
            yz4 yz4Var2 = new yz4(this.currentAccount, starGift, starGiftAuctionState, tL_StarGiftAuctionUserState);
            d.b = yz4Var2;
            yz4Var2.h = d.c;
        } else {
            yz4Var.d = starGift;
            yz4Var.a(starGiftAuctionState);
            yz4 yz4Var3 = d.b;
            yz4Var3.e = tL_StarGiftAuctionUserState;
            yz4Var3.h();
        }
        o();
        g(starGift.id);
    }

    public final yz4 b(long j) {
        zz4 zz4Var = (zz4) this.b.get(j);
        if (zz4Var != null) {
            return zz4Var.b;
        }
        return null;
    }

    public final zz4 d(long j) {
        LongSparseArray longSparseArray = this.b;
        zz4 zz4Var = (zz4) longSparseArray.get(j);
        if (zz4Var == null) {
            zz4 zz4Var2 = new zz4(j);
            longSparseArray.put(j, zz4Var2);
            return zz4Var2;
        }
        return zz4Var;
    }

    public final void e(long j, qmc qmcVar) {
        yz4 yz4Var;
        zz4 zz4Var = (zz4) this.b.get(j);
        if (zz4Var != null && (yz4Var = zz4Var.b) != null) {
            ArrayList arrayList = zz4Var.g;
            if (arrayList != null && yz4Var.e.acquired_count == arrayList.size()) {
                qmcVar.a(zz4Var.g);
                return;
            }
            TL_payments.TL_getStarGiftAuctionAcquiredGifts tL_getStarGiftAuctionAcquiredGifts = new TL_payments.TL_getStarGiftAuctionAcquiredGifts();
            tL_getStarGiftAuctionAcquiredGifts.gift_id = j;
            getConnectionsManager().sendRequestTyped(tL_getStarGiftAuctionAcquiredGifts, new tc((byte) 0), new p(this, qmcVar, zz4Var, (byte) 9));
            return;
        }
        qmcVar.a(null);
    }

    public final void f(long j, TL_payments.TL_StarGiftAuctionState tL_StarGiftAuctionState) {
        a(tL_StarGiftAuctionState.gift, tL_StarGiftAuctionState.state, tL_StarGiftAuctionState.user_state);
        zz4 zz4Var = (zz4) this.b.get(j);
        if (zz4Var != null && zz4Var.e) {
            bh2 bh2Var = new bh2(this, zz4Var, j, (byte) 22);
            zz4Var.d = bh2Var;
            bm.g3(bh2Var, tL_StarGiftAuctionState.timeout * 1000);
        }
    }

    public final void g(long j) {
        Iterator it;
        yz4 b = b(j);
        vt4 vt4Var = this.a;
        Long valueOf = Long.valueOf(j);
        synchronized (((HashMap) vt4Var.c)) {
            nh9 nh9Var = (nh9) ((HashMap) vt4Var.c).get(valueOf);
            if (nh9Var != null) {
                it = nh9Var.iterator();
            } else {
                it = null;
            }
        }
        if (b != null && it != null) {
            while (it.hasNext()) {
                ((b05) it.next()).q(b);
            }
        }
    }

    public final void h(TL_update.TL_updateStarGiftAuctionState tL_updateStarGiftAuctionState) {
        yz4 yz4Var;
        zz4 zz4Var = (zz4) this.b.get(tL_updateStarGiftAuctionState.gift_id);
        if (zz4Var != null && (yz4Var = zz4Var.b) != null && yz4Var.a(tL_updateStarGiftAuctionState.state)) {
            o();
            g(zz4Var.a);
        }
    }

    public final void i(TL_update.TL_updateStarGiftAuctionUserState tL_updateStarGiftAuctionUserState) {
        yz4 yz4Var;
        zz4 zz4Var = (zz4) this.b.get(tL_updateStarGiftAuctionUserState.gift_id);
        if (zz4Var != null && (yz4Var = zz4Var.b) != null) {
            yz4Var.e = tL_updateStarGiftAuctionUserState.user_state;
            yz4Var.h();
            o();
            g(zz4Var.a);
        }
    }

    public final void j(long j, qmc qmcVar) {
        TL_stars.getStarGiftUpgradeAttributes getstargiftupgradeattributes = new TL_stars.getStarGiftUpgradeAttributes();
        getstargiftupgradeattributes.gift_id = j;
        getConnectionsManager().sendRequestTyped(getstargiftupgradeattributes, new tc((byte) 0), new xz4(qmcVar, (byte) 0));
    }

    public final void k(long j, d00 d00Var, long j2, tz tzVar) {
        boolean z;
        zz4 zz4Var = (zz4) this.b.get(j);
        if (zz4Var != null && !zz4Var.f) {
            if (!a7b.v(this.currentAccount, false).e) {
                a7b.v(this.currentAccount, false).o(new vz4(this, tzVar, j, d00Var, j2));
                return;
            }
            yz4 yz4Var = zz4Var.b;
            if (yz4Var != null && yz4Var.e.bid_amount > 0) {
                z = true;
            } else {
                z = false;
            }
            zz4Var.f = true;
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
            getConnectionsManager().sendRequestTyped(tL_payments_getPaymentForm, new tc((byte) 0), new wv0(this, tzVar, zz4Var, tL_payments_getPaymentForm, (byte) 1));
            return;
        }
        tzVar.a(Boolean.FALSE, null);
    }

    public final yz4 l(long j, b05 b05Var) {
        vt4 vt4Var = this.a;
        Long valueOf = Long.valueOf(j);
        synchronized (((HashMap) vt4Var.c)) {
            nh9 nh9Var = (nh9) ((HashMap) vt4Var.c).get(valueOf);
            if (nh9Var == null) {
                nh9Var = (nh9) vt4Var.b;
                if (nh9Var != null) {
                    vt4Var.b = nh9Var.h;
                    nh9Var.h = null;
                } else {
                    nh9Var = new nh9(0, false);
                }
                ((HashMap) vt4Var.c).put(valueOf, nh9Var);
            }
            nh9Var.add(b05Var);
        }
        m(j);
        return b(j);
    }

    public final void m(long j) {
        int i;
        zz4 d = d(j);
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
        yz4 yz4Var = d.b;
        if (yz4Var != null) {
            if (yz4Var.f()) {
                i = Integer.MAX_VALUE;
            } else {
                TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = yz4Var.f;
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

    public final void n(long j, b05 b05Var) {
        vt4 vt4Var = this.a;
        Long valueOf = Long.valueOf(j);
        synchronized (((HashMap) vt4Var.c)) {
            nh9 nh9Var = (nh9) ((HashMap) vt4Var.c).get(valueOf);
            if (nh9Var != null) {
                nh9Var.remove(b05Var);
                if (nh9Var.isEmpty()) {
                    ((HashMap) vt4Var.c).remove(valueOf);
                    nh9Var.h = (nh9) vt4Var.b;
                    vt4Var.b = nh9Var;
                }
            }
        }
        zz4 zz4Var = (zz4) this.b.get(j);
        if (zz4Var != null) {
            zz4Var.e = this.a.O(Long.valueOf(j));
            bh2 bh2Var = zz4Var.d;
            if (bh2Var != null) {
                bm.r(bh2Var);
                zz4Var.d = null;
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
            zz4 zz4Var = (zz4) longSparseArray.valueAt(i);
            yz4 yz4Var = zz4Var.b;
            if (yz4Var != null && !yz4Var.f()) {
                yz4 yz4Var2 = zz4Var.b;
                if (yz4Var2.e.bid_amount > 0) {
                    arrayList.add(yz4Var2);
                }
            }
        }
        List.EL.sort(arrayList, Comparator$CC.comparingInt(new hn((byte) 5)));
        Iterator it = this.f.iterator();
        while (it.hasNext()) {
            ((a05) it.next()).c(arrayList);
        }
        ov7.f(this.currentAccount).k(ov7.U3, new Object[0]);
    }
}

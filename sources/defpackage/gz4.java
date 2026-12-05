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
public final class gz4 extends pg0 {
    public static volatile gz4[] h = new gz4[4];
    public final nm4 a;
    public final LongSparseArray b;
    public final ArrayList c;
    public boolean d;
    public final LongSparseArray e;
    public final gf9 f;

    public gz4(int i) {
        super(i);
        this.a = new nm4((byte) 21);
        this.b = new LongSparseArray();
        this.c = new ArrayList();
        this.e = new LongSparseArray();
        this.f = new gf9(0, false);
    }

    public static gz4 c(int i) {
        gz4 gz4Var;
        gz4 gz4Var2 = h[i];
        if (gz4Var2 == null) {
            synchronized (gz4.class) {
                gz4Var = h[i];
                if (gz4Var == null) {
                    gz4[] gz4VarArr = h;
                    gz4 gz4Var3 = new gz4(i);
                    gz4VarArr[i] = gz4Var3;
                    gz4Var = gz4Var3;
                }
            }
            return gz4Var;
        }
        return gz4Var2;
    }

    public final void a(TL_stars.StarGift starGift, TL_stars.StarGiftAuctionState starGiftAuctionState, TL_stars.TL_StarGiftAuctionUserState tL_StarGiftAuctionUserState) {
        dz4 d = d(starGift.id);
        cz4 cz4Var = d.b;
        if (cz4Var == null) {
            cz4 cz4Var2 = new cz4(this.currentAccount, starGift, starGiftAuctionState, tL_StarGiftAuctionUserState);
            d.b = cz4Var2;
            cz4Var2.h = d.c;
        } else {
            cz4Var.d = starGift;
            cz4Var.a(starGiftAuctionState);
            cz4 cz4Var3 = d.b;
            cz4Var3.e = tL_StarGiftAuctionUserState;
            cz4Var3.h();
        }
        o();
        g(starGift.id);
    }

    public final cz4 b(long j) {
        dz4 dz4Var = (dz4) this.b.get(j);
        if (dz4Var != null) {
            return dz4Var.b;
        }
        return null;
    }

    public final dz4 d(long j) {
        LongSparseArray longSparseArray = this.b;
        dz4 dz4Var = (dz4) longSparseArray.get(j);
        if (dz4Var == null) {
            dz4 dz4Var2 = new dz4(j);
            longSparseArray.put(j, dz4Var2);
            return dz4Var2;
        }
        return dz4Var;
    }

    public final void e(long j, fkc fkcVar) {
        cz4 cz4Var;
        dz4 dz4Var = (dz4) this.b.get(j);
        if (dz4Var != null && (cz4Var = dz4Var.b) != null) {
            ArrayList arrayList = dz4Var.g;
            if (arrayList != null && cz4Var.e.acquired_count == arrayList.size()) {
                fkcVar.a(dz4Var.g);
                return;
            }
            TL_payments.TL_getStarGiftAuctionAcquiredGifts tL_getStarGiftAuctionAcquiredGifts = new TL_payments.TL_getStarGiftAuctionAcquiredGifts();
            tL_getStarGiftAuctionAcquiredGifts.gift_id = j;
            getConnectionsManager().sendRequestTyped(tL_getStarGiftAuctionAcquiredGifts, new qc((byte) 0), new p(this, fkcVar, dz4Var, (byte) 9));
            return;
        }
        fkcVar.a(null);
    }

    public final void f(long j, TL_payments.TL_StarGiftAuctionState tL_StarGiftAuctionState) {
        a(tL_StarGiftAuctionState.gift, tL_StarGiftAuctionState.state, tL_StarGiftAuctionState.user_state);
        dz4 dz4Var = (dz4) this.b.get(j);
        if (dz4Var != null && dz4Var.e) {
            kg2 kg2Var = new kg2(this, dz4Var, j, (byte) 22);
            dz4Var.d = kg2Var;
            pl.f3(kg2Var, tL_StarGiftAuctionState.timeout * 1000);
        }
    }

    public final void g(long j) {
        Iterator it;
        cz4 b = b(j);
        nm4 nm4Var = this.a;
        Long valueOf = Long.valueOf(j);
        synchronized (((HashMap) nm4Var.c)) {
            gf9 gf9Var = (gf9) ((HashMap) nm4Var.c).get(valueOf);
            if (gf9Var != null) {
                it = gf9Var.iterator();
            } else {
                it = null;
            }
        }
        if (b != null && it != null) {
            while (it.hasNext()) {
                ((fz4) it.next()).q(b);
            }
        }
    }

    public final void h(TL_update.TL_updateStarGiftAuctionState tL_updateStarGiftAuctionState) {
        cz4 cz4Var;
        dz4 dz4Var = (dz4) this.b.get(tL_updateStarGiftAuctionState.gift_id);
        if (dz4Var != null && (cz4Var = dz4Var.b) != null && cz4Var.a(tL_updateStarGiftAuctionState.state)) {
            o();
            g(dz4Var.a);
        }
    }

    public final void i(TL_update.TL_updateStarGiftAuctionUserState tL_updateStarGiftAuctionUserState) {
        cz4 cz4Var;
        dz4 dz4Var = (dz4) this.b.get(tL_updateStarGiftAuctionUserState.gift_id);
        if (dz4Var != null && (cz4Var = dz4Var.b) != null) {
            cz4Var.e = tL_updateStarGiftAuctionUserState.user_state;
            cz4Var.h();
            o();
            g(dz4Var.a);
        }
    }

    public final void j(long j, fkc fkcVar) {
        TL_stars.getStarGiftUpgradeAttributes getstargiftupgradeattributes = new TL_stars.getStarGiftUpgradeAttributes();
        getstargiftupgradeattributes.gift_id = j;
        getConnectionsManager().sendRequestTyped(getstargiftupgradeattributes, new qc((byte) 0), new bz4(fkcVar, (byte) 0));
    }

    public final void k(long j, sz szVar, long j2, jz jzVar) {
        boolean z;
        dz4 dz4Var = (dz4) this.b.get(j);
        if (dz4Var != null && !dz4Var.f) {
            if (!o4b.v(this.currentAccount, false).e) {
                o4b.v(this.currentAccount, false).o(new zy4(this, jzVar, j, szVar, j2));
                return;
            }
            cz4 cz4Var = dz4Var.b;
            if (cz4Var != null && cz4Var.e.bid_amount > 0) {
                z = true;
            } else {
                z = false;
            }
            dz4Var.f = true;
            TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
            TLRPC.TL_inputInvoiceStarGiftAuctionBid tL_inputInvoiceStarGiftAuctionBid = new TLRPC.TL_inputInvoiceStarGiftAuctionBid();
            tL_inputInvoiceStarGiftAuctionBid.gift_id = j;
            tL_inputInvoiceStarGiftAuctionBid.bid_amount = j2;
            tL_inputInvoiceStarGiftAuctionBid.update_bid = z;
            if (szVar != null) {
                long j3 = szVar.a;
                if (j3 == 0) {
                    tL_inputInvoiceStarGiftAuctionBid.peer = new TLRPC.TL_inputPeerSelf();
                } else {
                    tL_inputInvoiceStarGiftAuctionBid.peer = getMessagesController().j1(j3);
                }
                tL_inputInvoiceStarGiftAuctionBid.message = szVar.c;
                tL_inputInvoiceStarGiftAuctionBid.hide_name = szVar.b;
            } else if (!z) {
                tL_inputInvoiceStarGiftAuctionBid.peer = new TLRPC.TL_inputPeerSelf();
                tL_inputInvoiceStarGiftAuctionBid.hide_name = false;
            }
            tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftAuctionBid;
            getConnectionsManager().sendRequestTyped(tL_payments_getPaymentForm, new qc((byte) 0), new mv0(this, jzVar, dz4Var, tL_payments_getPaymentForm, (byte) 1));
            return;
        }
        jzVar.a(Boolean.FALSE, null);
    }

    public final cz4 l(long j, fz4 fz4Var) {
        nm4 nm4Var = this.a;
        Long valueOf = Long.valueOf(j);
        synchronized (((HashMap) nm4Var.c)) {
            gf9 gf9Var = (gf9) ((HashMap) nm4Var.c).get(valueOf);
            if (gf9Var == null) {
                gf9Var = (gf9) nm4Var.b;
                if (gf9Var != null) {
                    nm4Var.b = gf9Var.h;
                    gf9Var.h = null;
                } else {
                    gf9Var = new gf9(0, false);
                }
                ((HashMap) nm4Var.c).put(valueOf, gf9Var);
            }
            gf9Var.add(fz4Var);
        }
        m(j);
        return b(j);
    }

    public final void m(long j) {
        int i;
        dz4 d = d(j);
        d.e = true;
        kg2 kg2Var = d.d;
        if (kg2Var != null) {
            pl.r(kg2Var);
            d.d = null;
        }
        TL_payments.TL_getStarGiftAuctionState tL_getStarGiftAuctionState = new TL_payments.TL_getStarGiftAuctionState();
        TL_stars.TL_inputStarGiftAuction tL_inputStarGiftAuction = new TL_stars.TL_inputStarGiftAuction();
        tL_inputStarGiftAuction.gift_id = d.a;
        tL_getStarGiftAuctionState.auction = tL_inputStarGiftAuction;
        cz4 cz4Var = d.b;
        if (cz4Var != null) {
            if (cz4Var.f()) {
                i = Integer.MAX_VALUE;
            } else {
                TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = cz4Var.f;
                if (tL_starGiftAuctionState != null) {
                    i = tL_starGiftAuctionState.version;
                }
            }
            tL_getStarGiftAuctionState.version = i;
            getConnectionsManager().sendRequestTyped(tL_getStarGiftAuctionState, new qc((byte) 0), new jz(this, j, (byte) 2));
        }
        i = 0;
        tL_getStarGiftAuctionState.version = i;
        getConnectionsManager().sendRequestTyped(tL_getStarGiftAuctionState, new qc((byte) 0), new jz(this, j, (byte) 2));
    }

    public final void n(long j, fz4 fz4Var) {
        nm4 nm4Var = this.a;
        Long valueOf = Long.valueOf(j);
        synchronized (((HashMap) nm4Var.c)) {
            gf9 gf9Var = (gf9) ((HashMap) nm4Var.c).get(valueOf);
            if (gf9Var != null) {
                gf9Var.remove(fz4Var);
                if (gf9Var.isEmpty()) {
                    ((HashMap) nm4Var.c).remove(valueOf);
                    gf9Var.h = (gf9) nm4Var.b;
                    nm4Var.b = gf9Var;
                }
            }
        }
        dz4 dz4Var = (dz4) this.b.get(j);
        if (dz4Var != null) {
            dz4Var.e = this.a.q(Long.valueOf(j));
            kg2 kg2Var = dz4Var.d;
            if (kg2Var != null) {
                pl.r(kg2Var);
                dz4Var.d = null;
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
            dz4 dz4Var = (dz4) longSparseArray.valueAt(i);
            cz4 cz4Var = dz4Var.b;
            if (cz4Var != null && !cz4Var.f()) {
                cz4 cz4Var2 = dz4Var.b;
                if (cz4Var2.e.bid_amount > 0) {
                    arrayList.add(cz4Var2);
                }
            }
        }
        List.EL.sort(arrayList, Comparator$CC.comparingInt(new vm((byte) 5)));
        Iterator it = this.f.iterator();
        while (it.hasNext()) {
            ((ez4) it.next()).c(arrayList);
        }
        rt7.f(this.currentAccount).k(rt7.U3, new Object[0]);
    }
}

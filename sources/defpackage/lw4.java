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
public final class lw4 extends rf0 {
    public static volatile lw4[] h = new lw4[4];
    public final vn4 a;
    public final LongSparseArray b;
    public final ArrayList c;
    public boolean d;
    public final LongSparseArray e;
    public final za9 f;

    public lw4(int i) {
        super(i);
        this.a = new vn4((byte) 19);
        this.b = new LongSparseArray();
        this.c = new ArrayList();
        this.e = new LongSparseArray();
        this.f = new za9(0, false);
    }

    public static lw4 c(int i) {
        lw4 lw4Var;
        lw4 lw4Var2 = h[i];
        if (lw4Var2 == null) {
            synchronized (lw4.class) {
                lw4Var = h[i];
                if (lw4Var == null) {
                    lw4[] lw4VarArr = h;
                    lw4 lw4Var3 = new lw4(i);
                    lw4VarArr[i] = lw4Var3;
                    lw4Var = lw4Var3;
                }
            }
            return lw4Var;
        }
        return lw4Var2;
    }

    public final void a(TL_stars.StarGift starGift, TL_stars.StarGiftAuctionState starGiftAuctionState, TL_stars.TL_StarGiftAuctionUserState tL_StarGiftAuctionUserState) {
        iw4 d = d(starGift.id);
        hw4 hw4Var = d.b;
        if (hw4Var == null) {
            hw4 hw4Var2 = new hw4(this.currentAccount, starGift, starGiftAuctionState, tL_StarGiftAuctionUserState);
            d.b = hw4Var2;
            hw4Var2.h = d.c;
        } else {
            hw4Var.d = starGift;
            hw4Var.a(starGiftAuctionState);
            hw4 hw4Var3 = d.b;
            hw4Var3.e = tL_StarGiftAuctionUserState;
            hw4Var3.h();
        }
        o();
        g(starGift.id);
    }

    public final hw4 b(long j) {
        iw4 iw4Var = (iw4) this.b.get(j);
        if (iw4Var != null) {
            return iw4Var.b;
        }
        return null;
    }

    public final iw4 d(long j) {
        LongSparseArray longSparseArray = this.b;
        iw4 iw4Var = (iw4) longSparseArray.get(j);
        if (iw4Var == null) {
            iw4 iw4Var2 = new iw4(j);
            longSparseArray.put(j, iw4Var2);
            return iw4Var2;
        }
        return iw4Var;
    }

    public final void e(long j, gfc gfcVar) {
        hw4 hw4Var;
        iw4 iw4Var = (iw4) this.b.get(j);
        if (iw4Var != null && (hw4Var = iw4Var.b) != null) {
            ArrayList arrayList = iw4Var.g;
            if (arrayList != null && hw4Var.e.acquired_count == arrayList.size()) {
                gfcVar.a(iw4Var.g);
                return;
            }
            TL_payments.TL_getStarGiftAuctionAcquiredGifts tL_getStarGiftAuctionAcquiredGifts = new TL_payments.TL_getStarGiftAuctionAcquiredGifts();
            tL_getStarGiftAuctionAcquiredGifts.gift_id = j;
            getConnectionsManager().sendRequestTyped(tL_getStarGiftAuctionAcquiredGifts, new hc((byte) 0), new p(this, gfcVar, iw4Var, (byte) 9));
            return;
        }
        gfcVar.a(null);
    }

    public final void f(long j, TL_payments.TL_StarGiftAuctionState tL_StarGiftAuctionState) {
        a(tL_StarGiftAuctionState.gift, tL_StarGiftAuctionState.state, tL_StarGiftAuctionState.user_state);
        iw4 iw4Var = (iw4) this.b.get(j);
        if (iw4Var != null && iw4Var.e) {
            df2 df2Var = new df2(this, iw4Var, j, (byte) 22);
            iw4Var.d = df2Var;
            gl.e3(df2Var, tL_StarGiftAuctionState.timeout * 1000);
        }
    }

    public final void g(long j) {
        Iterator it;
        hw4 b = b(j);
        vn4 vn4Var = this.a;
        Long valueOf = Long.valueOf(j);
        synchronized (((HashMap) vn4Var.c)) {
            za9 za9Var = (za9) ((HashMap) vn4Var.c).get(valueOf);
            if (za9Var != null) {
                it = za9Var.iterator();
            } else {
                it = null;
            }
        }
        if (b != null && it != null) {
            while (it.hasNext()) {
                ((kw4) it.next()).q(b);
            }
        }
    }

    public final void h(TL_update.TL_updateStarGiftAuctionState tL_updateStarGiftAuctionState) {
        hw4 hw4Var;
        iw4 iw4Var = (iw4) this.b.get(tL_updateStarGiftAuctionState.gift_id);
        if (iw4Var != null && (hw4Var = iw4Var.b) != null && hw4Var.a(tL_updateStarGiftAuctionState.state)) {
            o();
            g(iw4Var.a);
        }
    }

    public final void i(TL_update.TL_updateStarGiftAuctionUserState tL_updateStarGiftAuctionUserState) {
        hw4 hw4Var;
        iw4 iw4Var = (iw4) this.b.get(tL_updateStarGiftAuctionUserState.gift_id);
        if (iw4Var != null && (hw4Var = iw4Var.b) != null) {
            hw4Var.e = tL_updateStarGiftAuctionUserState.user_state;
            hw4Var.h();
            o();
            g(iw4Var.a);
        }
    }

    public final void j(long j, gfc gfcVar) {
        TL_stars.getStarGiftUpgradeAttributes getstargiftupgradeattributes = new TL_stars.getStarGiftUpgradeAttributes();
        getstargiftupgradeattributes.gift_id = j;
        getConnectionsManager().sendRequestTyped(getstargiftupgradeattributes, new hc((byte) 0), new gw4(gfcVar, (byte) 0));
    }

    public final void k(long j, sy syVar, long j2, jy jyVar) {
        boolean z;
        iw4 iw4Var = (iw4) this.b.get(j);
        if (iw4Var != null && !iw4Var.f) {
            if (!wza.v(this.currentAccount, false).e) {
                wza.v(this.currentAccount, false).o(new ew4(this, jyVar, j, syVar, j2));
                return;
            }
            hw4 hw4Var = iw4Var.b;
            if (hw4Var != null && hw4Var.e.bid_amount > 0) {
                z = true;
            } else {
                z = false;
            }
            iw4Var.f = true;
            TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
            TLRPC.TL_inputInvoiceStarGiftAuctionBid tL_inputInvoiceStarGiftAuctionBid = new TLRPC.TL_inputInvoiceStarGiftAuctionBid();
            tL_inputInvoiceStarGiftAuctionBid.gift_id = j;
            tL_inputInvoiceStarGiftAuctionBid.bid_amount = j2;
            tL_inputInvoiceStarGiftAuctionBid.update_bid = z;
            if (syVar != null) {
                long j3 = syVar.a;
                if (j3 == 0) {
                    tL_inputInvoiceStarGiftAuctionBid.peer = new TLRPC.TL_inputPeerSelf();
                } else {
                    tL_inputInvoiceStarGiftAuctionBid.peer = getMessagesController().j1(j3);
                }
                tL_inputInvoiceStarGiftAuctionBid.message = syVar.c;
                tL_inputInvoiceStarGiftAuctionBid.hide_name = syVar.b;
            } else if (!z) {
                tL_inputInvoiceStarGiftAuctionBid.peer = new TLRPC.TL_inputPeerSelf();
                tL_inputInvoiceStarGiftAuctionBid.hide_name = false;
            }
            tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftAuctionBid;
            getConnectionsManager().sendRequestTyped(tL_payments_getPaymentForm, new hc((byte) 0), new nu0(this, jyVar, iw4Var, tL_payments_getPaymentForm, (byte) 1));
            return;
        }
        jyVar.a(Boolean.FALSE, null);
    }

    public final hw4 l(long j, kw4 kw4Var) {
        vn4 vn4Var = this.a;
        Long valueOf = Long.valueOf(j);
        synchronized (((HashMap) vn4Var.c)) {
            za9 za9Var = (za9) ((HashMap) vn4Var.c).get(valueOf);
            if (za9Var == null) {
                za9Var = (za9) vn4Var.b;
                if (za9Var != null) {
                    vn4Var.b = za9Var.h;
                    za9Var.h = null;
                } else {
                    za9Var = new za9(0, false);
                }
                ((HashMap) vn4Var.c).put(valueOf, za9Var);
            }
            za9Var.add(kw4Var);
        }
        m(j);
        return b(j);
    }

    public final void m(long j) {
        int i;
        iw4 d = d(j);
        d.e = true;
        df2 df2Var = d.d;
        if (df2Var != null) {
            gl.r(df2Var);
            d.d = null;
        }
        TL_payments.TL_getStarGiftAuctionState tL_getStarGiftAuctionState = new TL_payments.TL_getStarGiftAuctionState();
        TL_stars.TL_inputStarGiftAuction tL_inputStarGiftAuction = new TL_stars.TL_inputStarGiftAuction();
        tL_inputStarGiftAuction.gift_id = d.a;
        tL_getStarGiftAuctionState.auction = tL_inputStarGiftAuction;
        hw4 hw4Var = d.b;
        if (hw4Var != null) {
            if (hw4Var.f()) {
                i = Integer.MAX_VALUE;
            } else {
                TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = hw4Var.f;
                if (tL_starGiftAuctionState != null) {
                    i = tL_starGiftAuctionState.version;
                }
            }
            tL_getStarGiftAuctionState.version = i;
            getConnectionsManager().sendRequestTyped(tL_getStarGiftAuctionState, new hc((byte) 0), new jy(this, j, (byte) 2));
        }
        i = 0;
        tL_getStarGiftAuctionState.version = i;
        getConnectionsManager().sendRequestTyped(tL_getStarGiftAuctionState, new hc((byte) 0), new jy(this, j, (byte) 2));
    }

    public final void n(long j, kw4 kw4Var) {
        vn4 vn4Var = this.a;
        Long valueOf = Long.valueOf(j);
        synchronized (((HashMap) vn4Var.c)) {
            za9 za9Var = (za9) ((HashMap) vn4Var.c).get(valueOf);
            if (za9Var != null) {
                za9Var.remove(kw4Var);
                if (za9Var.isEmpty()) {
                    ((HashMap) vn4Var.c).remove(valueOf);
                    za9Var.h = (za9) vn4Var.b;
                    vn4Var.b = za9Var;
                }
            }
        }
        iw4 iw4Var = (iw4) this.b.get(j);
        if (iw4Var != null) {
            iw4Var.e = this.a.I(Long.valueOf(j));
            df2 df2Var = iw4Var.d;
            if (df2Var != null) {
                gl.r(df2Var);
                iw4Var.d = null;
            }
        }
    }

    public final void o() {
        SharedPreferences sharedPreferences = getMessagesController().Y3;
        if (sharedPreferences != null) {
            sharedPreferences.edit().putLong("lastGiftAuctionTimeUpdate", System.currentTimeMillis()).apply();
        }
        ArrayList arrayList = this.c;
        arrayList.clear();
        LongSparseArray longSparseArray = this.b;
        int size = longSparseArray.size();
        for (int i = 0; i < size; i++) {
            iw4 iw4Var = (iw4) longSparseArray.valueAt(i);
            hw4 hw4Var = iw4Var.b;
            if (hw4Var != null && !hw4Var.f()) {
                hw4 hw4Var2 = iw4Var.b;
                if (hw4Var2.e.bid_amount > 0) {
                    arrayList.add(hw4Var2);
                }
            }
        }
        List.EL.sort(arrayList, Comparator$CC.comparingInt(new mm((byte) 5)));
        Iterator it = this.f.iterator();
        while (it.hasNext()) {
            ((jw4) it.next()).c(arrayList);
        }
        ep7.f(this.currentAccount).k(ep7.T3, new Object[0]);
    }
}

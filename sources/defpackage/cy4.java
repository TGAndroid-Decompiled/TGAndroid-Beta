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
public final class cy4 extends bg0 {
    public static volatile cy4[] h = new cy4[4];
    public final jl4 a;
    public final LongSparseArray b;
    public final ArrayList c;
    public boolean d;
    public final LongSparseArray e;
    public final hd9 f;

    public cy4(int i) {
        super(i);
        this.a = new jl4((byte) 21);
        this.b = new LongSparseArray();
        this.c = new ArrayList();
        this.e = new LongSparseArray();
        this.f = new hd9(0, false);
    }

    public static cy4 c(int i) {
        cy4 cy4Var;
        cy4 cy4Var2 = h[i];
        if (cy4Var2 == null) {
            synchronized (cy4.class) {
                cy4Var = h[i];
                if (cy4Var == null) {
                    cy4[] cy4VarArr = h;
                    cy4 cy4Var3 = new cy4(i);
                    cy4VarArr[i] = cy4Var3;
                    cy4Var = cy4Var3;
                }
            }
            return cy4Var;
        }
        return cy4Var2;
    }

    public final void a(TL_stars.StarGift starGift, TL_stars.StarGiftAuctionState starGiftAuctionState, TL_stars.TL_StarGiftAuctionUserState tL_StarGiftAuctionUserState) {
        zx4 d = d(starGift.id);
        yx4 yx4Var = d.b;
        if (yx4Var == null) {
            yx4 yx4Var2 = new yx4(this.currentAccount, starGift, starGiftAuctionState, tL_StarGiftAuctionUserState);
            d.b = yx4Var2;
            yx4Var2.h = d.c;
        } else {
            yx4Var.d = starGift;
            yx4Var.a(starGiftAuctionState);
            yx4 yx4Var3 = d.b;
            yx4Var3.e = tL_StarGiftAuctionUserState;
            yx4Var3.h();
        }
        o();
        g(starGift.id);
    }

    public final yx4 b(long j) {
        zx4 zx4Var = (zx4) this.b.get(j);
        if (zx4Var != null) {
            return zx4Var.b;
        }
        return null;
    }

    public final zx4 d(long j) {
        LongSparseArray longSparseArray = this.b;
        zx4 zx4Var = (zx4) longSparseArray.get(j);
        if (zx4Var == null) {
            zx4 zx4Var2 = new zx4(j);
            longSparseArray.put(j, zx4Var2);
            return zx4Var2;
        }
        return zx4Var;
    }

    public final void e(long j, phc phcVar) {
        yx4 yx4Var;
        zx4 zx4Var = (zx4) this.b.get(j);
        if (zx4Var != null && (yx4Var = zx4Var.b) != null) {
            ArrayList arrayList = zx4Var.g;
            if (arrayList != null && yx4Var.e.acquired_count == arrayList.size()) {
                phcVar.a(zx4Var.g);
                return;
            }
            TL_payments.TL_getStarGiftAuctionAcquiredGifts tL_getStarGiftAuctionAcquiredGifts = new TL_payments.TL_getStarGiftAuctionAcquiredGifts();
            tL_getStarGiftAuctionAcquiredGifts.gift_id = j;
            getConnectionsManager().sendRequestTyped(tL_getStarGiftAuctionAcquiredGifts, new hc((byte) 0), new p(this, phcVar, zx4Var, (byte) 9));
            return;
        }
        phcVar.a(null);
    }

    public final void f(long j, TL_payments.TL_StarGiftAuctionState tL_StarGiftAuctionState) {
        a(tL_StarGiftAuctionState.gift, tL_StarGiftAuctionState.state, tL_StarGiftAuctionState.user_state);
        zx4 zx4Var = (zx4) this.b.get(j);
        if (zx4Var != null && zx4Var.e) {
            xf2 xf2Var = new xf2(this, zx4Var, j, (byte) 22);
            zx4Var.d = xf2Var;
            gl.e3(xf2Var, tL_StarGiftAuctionState.timeout * 1000);
        }
    }

    public final void g(long j) {
        Iterator it;
        yx4 b = b(j);
        jl4 jl4Var = this.a;
        Long valueOf = Long.valueOf(j);
        synchronized (((HashMap) jl4Var.c)) {
            hd9 hd9Var = (hd9) ((HashMap) jl4Var.c).get(valueOf);
            if (hd9Var != null) {
                it = hd9Var.iterator();
            } else {
                it = null;
            }
        }
        if (b != null && it != null) {
            while (it.hasNext()) {
                ((by4) it.next()).q(b);
            }
        }
    }

    public final void h(TL_update.TL_updateStarGiftAuctionState tL_updateStarGiftAuctionState) {
        yx4 yx4Var;
        zx4 zx4Var = (zx4) this.b.get(tL_updateStarGiftAuctionState.gift_id);
        if (zx4Var != null && (yx4Var = zx4Var.b) != null && yx4Var.a(tL_updateStarGiftAuctionState.state)) {
            o();
            g(zx4Var.a);
        }
    }

    public final void i(TL_update.TL_updateStarGiftAuctionUserState tL_updateStarGiftAuctionUserState) {
        yx4 yx4Var;
        zx4 zx4Var = (zx4) this.b.get(tL_updateStarGiftAuctionUserState.gift_id);
        if (zx4Var != null && (yx4Var = zx4Var.b) != null) {
            yx4Var.e = tL_updateStarGiftAuctionUserState.user_state;
            yx4Var.h();
            o();
            g(zx4Var.a);
        }
    }

    public final void j(long j, phc phcVar) {
        TL_stars.getStarGiftUpgradeAttributes getstargiftupgradeattributes = new TL_stars.getStarGiftUpgradeAttributes();
        getstargiftupgradeattributes.gift_id = j;
        getConnectionsManager().sendRequestTyped(getstargiftupgradeattributes, new hc((byte) 0), new xx4(phcVar, (byte) 0));
    }

    public final void k(long j, ez ezVar, long j2, vy vyVar) {
        boolean z;
        zx4 zx4Var = (zx4) this.b.get(j);
        if (zx4Var != null && !zx4Var.f) {
            if (!f2b.v(this.currentAccount, false).e) {
                f2b.v(this.currentAccount, false).o(new vx4(this, vyVar, j, ezVar, j2));
                return;
            }
            yx4 yx4Var = zx4Var.b;
            if (yx4Var != null && yx4Var.e.bid_amount > 0) {
                z = true;
            } else {
                z = false;
            }
            zx4Var.f = true;
            TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
            TLRPC.TL_inputInvoiceStarGiftAuctionBid tL_inputInvoiceStarGiftAuctionBid = new TLRPC.TL_inputInvoiceStarGiftAuctionBid();
            tL_inputInvoiceStarGiftAuctionBid.gift_id = j;
            tL_inputInvoiceStarGiftAuctionBid.bid_amount = j2;
            tL_inputInvoiceStarGiftAuctionBid.update_bid = z;
            if (ezVar != null) {
                long j3 = ezVar.a;
                if (j3 == 0) {
                    tL_inputInvoiceStarGiftAuctionBid.peer = new TLRPC.TL_inputPeerSelf();
                } else {
                    tL_inputInvoiceStarGiftAuctionBid.peer = getMessagesController().j1(j3);
                }
                tL_inputInvoiceStarGiftAuctionBid.message = ezVar.c;
                tL_inputInvoiceStarGiftAuctionBid.hide_name = ezVar.b;
            } else if (!z) {
                tL_inputInvoiceStarGiftAuctionBid.peer = new TLRPC.TL_inputPeerSelf();
                tL_inputInvoiceStarGiftAuctionBid.hide_name = false;
            }
            tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftAuctionBid;
            getConnectionsManager().sendRequestTyped(tL_payments_getPaymentForm, new hc((byte) 0), new zu0(this, vyVar, zx4Var, tL_payments_getPaymentForm, (byte) 1));
            return;
        }
        vyVar.a(Boolean.FALSE, null);
    }

    public final yx4 l(long j, by4 by4Var) {
        jl4 jl4Var = this.a;
        Long valueOf = Long.valueOf(j);
        synchronized (((HashMap) jl4Var.c)) {
            hd9 hd9Var = (hd9) ((HashMap) jl4Var.c).get(valueOf);
            if (hd9Var == null) {
                hd9Var = (hd9) jl4Var.b;
                if (hd9Var != null) {
                    jl4Var.b = hd9Var.h;
                    hd9Var.h = null;
                } else {
                    hd9Var = new hd9(0, false);
                }
                ((HashMap) jl4Var.c).put(valueOf, hd9Var);
            }
            hd9Var.add(by4Var);
        }
        m(j);
        return b(j);
    }

    public final void m(long j) {
        int i;
        zx4 d = d(j);
        d.e = true;
        xf2 xf2Var = d.d;
        if (xf2Var != null) {
            gl.r(xf2Var);
            d.d = null;
        }
        TL_payments.TL_getStarGiftAuctionState tL_getStarGiftAuctionState = new TL_payments.TL_getStarGiftAuctionState();
        TL_stars.TL_inputStarGiftAuction tL_inputStarGiftAuction = new TL_stars.TL_inputStarGiftAuction();
        tL_inputStarGiftAuction.gift_id = d.a;
        tL_getStarGiftAuctionState.auction = tL_inputStarGiftAuction;
        yx4 yx4Var = d.b;
        if (yx4Var != null) {
            if (yx4Var.f()) {
                i = Integer.MAX_VALUE;
            } else {
                TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = yx4Var.f;
                if (tL_starGiftAuctionState != null) {
                    i = tL_starGiftAuctionState.version;
                }
            }
            tL_getStarGiftAuctionState.version = i;
            getConnectionsManager().sendRequestTyped(tL_getStarGiftAuctionState, new hc((byte) 0), new vy(this, j, (byte) 2));
        }
        i = 0;
        tL_getStarGiftAuctionState.version = i;
        getConnectionsManager().sendRequestTyped(tL_getStarGiftAuctionState, new hc((byte) 0), new vy(this, j, (byte) 2));
    }

    public final void n(long j, by4 by4Var) {
        jl4 jl4Var = this.a;
        Long valueOf = Long.valueOf(j);
        synchronized (((HashMap) jl4Var.c)) {
            hd9 hd9Var = (hd9) ((HashMap) jl4Var.c).get(valueOf);
            if (hd9Var != null) {
                hd9Var.remove(by4Var);
                if (hd9Var.isEmpty()) {
                    ((HashMap) jl4Var.c).remove(valueOf);
                    hd9Var.h = (hd9) jl4Var.b;
                    jl4Var.b = hd9Var;
                }
            }
        }
        zx4 zx4Var = (zx4) this.b.get(j);
        if (zx4Var != null) {
            zx4Var.e = this.a.m(Long.valueOf(j));
            xf2 xf2Var = zx4Var.d;
            if (xf2Var != null) {
                gl.r(xf2Var);
                zx4Var.d = null;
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
            zx4 zx4Var = (zx4) longSparseArray.valueAt(i);
            yx4 yx4Var = zx4Var.b;
            if (yx4Var != null && !yx4Var.f()) {
                yx4 yx4Var2 = zx4Var.b;
                if (yx4Var2.e.bid_amount > 0) {
                    arrayList.add(yx4Var2);
                }
            }
        }
        List.EL.sort(arrayList, Comparator$CC.comparingInt(new mm((byte) 5)));
        Iterator it = this.f.iterator();
        while (it.hasNext()) {
            ((ay4) it.next()).c(arrayList);
        }
        kr7.f(this.currentAccount).k(kr7.S3, new Object[0]);
    }
}

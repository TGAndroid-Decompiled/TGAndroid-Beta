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
public final class dy4 extends bg0 {
    public static volatile dy4[] h = new dy4[4];
    public final jl4 a;
    public final LongSparseArray b;
    public final ArrayList c;
    public boolean d;
    public final LongSparseArray e;
    public final kd9 f;

    public dy4(int i) {
        super(i);
        this.a = new jl4((byte) 21);
        this.b = new LongSparseArray();
        this.c = new ArrayList();
        this.e = new LongSparseArray();
        this.f = new kd9(0, false);
    }

    public static dy4 c(int i) {
        dy4 dy4Var;
        dy4 dy4Var2 = h[i];
        if (dy4Var2 == null) {
            synchronized (dy4.class) {
                dy4Var = h[i];
                if (dy4Var == null) {
                    dy4[] dy4VarArr = h;
                    dy4 dy4Var3 = new dy4(i);
                    dy4VarArr[i] = dy4Var3;
                    dy4Var = dy4Var3;
                }
            }
            return dy4Var;
        }
        return dy4Var2;
    }

    public final void a(TL_stars.StarGift starGift, TL_stars.StarGiftAuctionState starGiftAuctionState, TL_stars.TL_StarGiftAuctionUserState tL_StarGiftAuctionUserState) {
        ay4 d = d(starGift.id);
        zx4 zx4Var = d.b;
        if (zx4Var == null) {
            zx4 zx4Var2 = new zx4(this.currentAccount, starGift, starGiftAuctionState, tL_StarGiftAuctionUserState);
            d.b = zx4Var2;
            zx4Var2.h = d.c;
        } else {
            zx4Var.d = starGift;
            zx4Var.a(starGiftAuctionState);
            zx4 zx4Var3 = d.b;
            zx4Var3.e = tL_StarGiftAuctionUserState;
            zx4Var3.h();
        }
        o();
        g(starGift.id);
    }

    public final zx4 b(long j) {
        ay4 ay4Var = (ay4) this.b.get(j);
        if (ay4Var != null) {
            return ay4Var.b;
        }
        return null;
    }

    public final ay4 d(long j) {
        LongSparseArray longSparseArray = this.b;
        ay4 ay4Var = (ay4) longSparseArray.get(j);
        if (ay4Var == null) {
            ay4 ay4Var2 = new ay4(j);
            longSparseArray.put(j, ay4Var2);
            return ay4Var2;
        }
        return ay4Var;
    }

    public final void e(long j, shc shcVar) {
        zx4 zx4Var;
        ay4 ay4Var = (ay4) this.b.get(j);
        if (ay4Var != null && (zx4Var = ay4Var.b) != null) {
            ArrayList arrayList = ay4Var.g;
            if (arrayList != null && zx4Var.e.acquired_count == arrayList.size()) {
                shcVar.a(ay4Var.g);
                return;
            }
            TL_payments.TL_getStarGiftAuctionAcquiredGifts tL_getStarGiftAuctionAcquiredGifts = new TL_payments.TL_getStarGiftAuctionAcquiredGifts();
            tL_getStarGiftAuctionAcquiredGifts.gift_id = j;
            getConnectionsManager().sendRequestTyped(tL_getStarGiftAuctionAcquiredGifts, new hc((byte) 0), new p(this, shcVar, ay4Var, (byte) 9));
            return;
        }
        shcVar.a(null);
    }

    public final void f(long j, TL_payments.TL_StarGiftAuctionState tL_StarGiftAuctionState) {
        a(tL_StarGiftAuctionState.gift, tL_StarGiftAuctionState.state, tL_StarGiftAuctionState.user_state);
        ay4 ay4Var = (ay4) this.b.get(j);
        if (ay4Var != null && ay4Var.e) {
            xf2 xf2Var = new xf2(this, ay4Var, j, (byte) 22);
            ay4Var.d = xf2Var;
            gl.e3(xf2Var, tL_StarGiftAuctionState.timeout * 1000);
        }
    }

    public final void g(long j) {
        Iterator it;
        zx4 b = b(j);
        jl4 jl4Var = this.a;
        Long valueOf = Long.valueOf(j);
        synchronized (((HashMap) jl4Var.c)) {
            kd9 kd9Var = (kd9) ((HashMap) jl4Var.c).get(valueOf);
            if (kd9Var != null) {
                it = kd9Var.iterator();
            } else {
                it = null;
            }
        }
        if (b != null && it != null) {
            while (it.hasNext()) {
                ((cy4) it.next()).q(b);
            }
        }
    }

    public final void h(TL_update.TL_updateStarGiftAuctionState tL_updateStarGiftAuctionState) {
        zx4 zx4Var;
        ay4 ay4Var = (ay4) this.b.get(tL_updateStarGiftAuctionState.gift_id);
        if (ay4Var != null && (zx4Var = ay4Var.b) != null && zx4Var.a(tL_updateStarGiftAuctionState.state)) {
            o();
            g(ay4Var.a);
        }
    }

    public final void i(TL_update.TL_updateStarGiftAuctionUserState tL_updateStarGiftAuctionUserState) {
        zx4 zx4Var;
        ay4 ay4Var = (ay4) this.b.get(tL_updateStarGiftAuctionUserState.gift_id);
        if (ay4Var != null && (zx4Var = ay4Var.b) != null) {
            zx4Var.e = tL_updateStarGiftAuctionUserState.user_state;
            zx4Var.h();
            o();
            g(ay4Var.a);
        }
    }

    public final void j(long j, shc shcVar) {
        TL_stars.getStarGiftUpgradeAttributes getstargiftupgradeattributes = new TL_stars.getStarGiftUpgradeAttributes();
        getstargiftupgradeattributes.gift_id = j;
        getConnectionsManager().sendRequestTyped(getstargiftupgradeattributes, new hc((byte) 0), new yx4(shcVar, (byte) 0));
    }

    public final void k(long j, ez ezVar, long j2, vy vyVar) {
        boolean z;
        ay4 ay4Var = (ay4) this.b.get(j);
        if (ay4Var != null && !ay4Var.f) {
            if (!i2b.v(this.currentAccount, false).e) {
                i2b.v(this.currentAccount, false).o(new wx4(this, vyVar, j, ezVar, j2));
                return;
            }
            zx4 zx4Var = ay4Var.b;
            if (zx4Var != null && zx4Var.e.bid_amount > 0) {
                z = true;
            } else {
                z = false;
            }
            ay4Var.f = true;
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
            getConnectionsManager().sendRequestTyped(tL_payments_getPaymentForm, new hc((byte) 0), new zu0(this, vyVar, ay4Var, tL_payments_getPaymentForm, (byte) 1));
            return;
        }
        vyVar.a(Boolean.FALSE, null);
    }

    public final zx4 l(long j, cy4 cy4Var) {
        jl4 jl4Var = this.a;
        Long valueOf = Long.valueOf(j);
        synchronized (((HashMap) jl4Var.c)) {
            kd9 kd9Var = (kd9) ((HashMap) jl4Var.c).get(valueOf);
            if (kd9Var == null) {
                kd9Var = (kd9) jl4Var.b;
                if (kd9Var != null) {
                    jl4Var.b = kd9Var.h;
                    kd9Var.h = null;
                } else {
                    kd9Var = new kd9(0, false);
                }
                ((HashMap) jl4Var.c).put(valueOf, kd9Var);
            }
            kd9Var.add(cy4Var);
        }
        m(j);
        return b(j);
    }

    public final void m(long j) {
        int i;
        ay4 d = d(j);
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
        zx4 zx4Var = d.b;
        if (zx4Var != null) {
            if (zx4Var.f()) {
                i = Integer.MAX_VALUE;
            } else {
                TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = zx4Var.f;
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

    public final void n(long j, cy4 cy4Var) {
        jl4 jl4Var = this.a;
        Long valueOf = Long.valueOf(j);
        synchronized (((HashMap) jl4Var.c)) {
            kd9 kd9Var = (kd9) ((HashMap) jl4Var.c).get(valueOf);
            if (kd9Var != null) {
                kd9Var.remove(cy4Var);
                if (kd9Var.isEmpty()) {
                    ((HashMap) jl4Var.c).remove(valueOf);
                    kd9Var.h = (kd9) jl4Var.b;
                    jl4Var.b = kd9Var;
                }
            }
        }
        ay4 ay4Var = (ay4) this.b.get(j);
        if (ay4Var != null) {
            ay4Var.e = this.a.m(Long.valueOf(j));
            xf2 xf2Var = ay4Var.d;
            if (xf2Var != null) {
                gl.r(xf2Var);
                ay4Var.d = null;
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
            ay4 ay4Var = (ay4) longSparseArray.valueAt(i);
            zx4 zx4Var = ay4Var.b;
            if (zx4Var != null && !zx4Var.f()) {
                zx4 zx4Var2 = ay4Var.b;
                if (zx4Var2.e.bid_amount > 0) {
                    arrayList.add(zx4Var2);
                }
            }
        }
        List.EL.sort(arrayList, Comparator$CC.comparingInt(new mm((byte) 5)));
        Iterator it = this.f.iterator();
        while (it.hasNext()) {
            ((by4) it.next()).c(arrayList);
        }
        nr7.f(this.currentAccount).k(nr7.S3, new Object[0]);
    }
}

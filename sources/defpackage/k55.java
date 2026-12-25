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
public final class k55 extends li0 {
    public static volatile k55[] h = new k55[4];
    public final yi4 a;
    public final LongSparseArray b;
    public final ArrayList c;
    public boolean d;
    public final LongSparseArray e;
    public final hp9 f;

    public k55(int i) {
        super(i);
        this.a = new yi4((byte) 24);
        this.b = new LongSparseArray();
        this.c = new ArrayList();
        this.e = new LongSparseArray();
        this.f = new hp9(0, false);
    }

    public static k55 c(int i) {
        k55 k55Var;
        k55 k55Var2 = h[i];
        if (k55Var2 == null) {
            synchronized (k55.class) {
                k55Var = h[i];
                if (k55Var == null) {
                    k55[] k55VarArr = h;
                    k55 k55Var3 = new k55(i);
                    k55VarArr[i] = k55Var3;
                    k55Var = k55Var3;
                }
            }
            return k55Var;
        }
        return k55Var2;
    }

    public final void a(TL_stars.StarGift starGift, TL_stars.StarGiftAuctionState starGiftAuctionState, TL_stars.TL_StarGiftAuctionUserState tL_StarGiftAuctionUserState) {
        h55 d = d(starGift.id);
        g55 g55Var = d.b;
        if (g55Var == null) {
            g55 g55Var2 = new g55(this.currentAccount, starGift, starGiftAuctionState, tL_StarGiftAuctionUserState);
            d.b = g55Var2;
            g55Var2.h = d.c;
        } else {
            g55Var.d = starGift;
            g55Var.a(starGiftAuctionState);
            g55 g55Var3 = d.b;
            g55Var3.e = tL_StarGiftAuctionUserState;
            g55Var3.h();
        }
        o();
        g(starGift.id);
    }

    public final g55 b(long j) {
        h55 h55Var = (h55) this.b.get(j);
        if (h55Var != null) {
            return h55Var.b;
        }
        return null;
    }

    public final h55 d(long j) {
        LongSparseArray longSparseArray = this.b;
        h55 h55Var = (h55) longSparseArray.get(j);
        if (h55Var == null) {
            h55 h55Var2 = new h55(j);
            longSparseArray.put(j, h55Var2);
            return h55Var2;
        }
        return h55Var;
    }

    public final void e(long j, cxc cxcVar) {
        g55 g55Var;
        h55 h55Var = (h55) this.b.get(j);
        if (h55Var != null && (g55Var = h55Var.b) != null) {
            ArrayList arrayList = h55Var.g;
            if (arrayList != null && g55Var.e.acquired_count == arrayList.size()) {
                cxcVar.a(h55Var.g);
                return;
            }
            TLMethod_payments_getStarGiftAuctionAcquiredGifts tLMethod_payments_getStarGiftAuctionAcquiredGifts = new TLMethod_payments_getStarGiftAuctionAcquiredGifts();
            tLMethod_payments_getStarGiftAuctionAcquiredGifts.gift_id = j;
            getConnectionsManager().sendRequestTyped(tLMethod_payments_getStarGiftAuctionAcquiredGifts, new oc((byte) 0), new o(this, cxcVar, h55Var, (byte) 9));
            return;
        }
        cxcVar.a(null);
    }

    public final void f(long j, TL_payments.TL_StarGiftAuctionState tL_StarGiftAuctionState) {
        a(tL_StarGiftAuctionState.gift, tL_StarGiftAuctionState.state, tL_StarGiftAuctionState.user_state);
        h55 h55Var = (h55) this.b.get(j);
        if (h55Var != null && h55Var.e) {
            gj2 gj2Var = new gj2(this, h55Var, j, (byte) 24);
            h55Var.d = gj2Var;
            cn.h3(gj2Var, tL_StarGiftAuctionState.timeout * 1000);
        }
    }

    public final void g(long j) {
        Iterator it;
        g55 b = b(j);
        yi4 yi4Var = this.a;
        Long valueOf = Long.valueOf(j);
        synchronized (((HashMap) yi4Var.c)) {
            hp9 hp9Var = (hp9) ((HashMap) yi4Var.c).get(valueOf);
            if (hp9Var != null) {
                it = hp9Var.iterator();
            } else {
                it = null;
            }
        }
        if (b != null && it != null) {
            while (it.hasNext()) {
                ((j55) it.next()).q(b);
            }
        }
    }

    public final void h(TL_update.TL_updateStarGiftAuctionState tL_updateStarGiftAuctionState) {
        g55 g55Var;
        h55 h55Var = (h55) this.b.get(tL_updateStarGiftAuctionState.gift_id);
        if (h55Var != null && (g55Var = h55Var.b) != null && g55Var.a(tL_updateStarGiftAuctionState.state)) {
            o();
            g(h55Var.a);
        }
    }

    public final void i(TL_update.TL_updateStarGiftAuctionUserState tL_updateStarGiftAuctionUserState) {
        g55 g55Var;
        h55 h55Var = (h55) this.b.get(tL_updateStarGiftAuctionUserState.gift_id);
        if (h55Var != null && (g55Var = h55Var.b) != null) {
            g55Var.e = tL_updateStarGiftAuctionUserState.user_state;
            g55Var.h();
            o();
            g(h55Var.a);
        }
    }

    public final void j(long j, cxc cxcVar) {
        TLMethod_payments_getStarGiftUpgradeAttributes tLMethod_payments_getStarGiftUpgradeAttributes = new TLMethod_payments_getStarGiftUpgradeAttributes();
        tLMethod_payments_getStarGiftUpgradeAttributes.gift_id = j;
        getConnectionsManager().sendRequestTyped(tLMethod_payments_getStarGiftUpgradeAttributes, new oc((byte) 0), new f55(cxcVar, (byte) 0));
    }

    public final void k(long j, j10 j10Var, long j2, a10 a10Var) {
        boolean z;
        h55 h55Var = (h55) this.b.get(j);
        if (h55Var != null && !h55Var.f) {
            if (!zfb.v(this.currentAccount, false).e) {
                zfb.v(this.currentAccount, false).o(new d55(this, a10Var, j, j10Var, j2));
                return;
            }
            g55 g55Var = h55Var.b;
            if (g55Var != null && g55Var.e.bid_amount > 0) {
                z = true;
            } else {
                z = false;
            }
            h55Var.f = true;
            TLMethod_payments_getPaymentForm tLMethod_payments_getPaymentForm = new TLMethod_payments_getPaymentForm();
            TLRPC.TL_inputInvoiceStarGiftAuctionBid tL_inputInvoiceStarGiftAuctionBid = new TLRPC.TL_inputInvoiceStarGiftAuctionBid();
            tL_inputInvoiceStarGiftAuctionBid.gift_id = j;
            tL_inputInvoiceStarGiftAuctionBid.bid_amount = j2;
            tL_inputInvoiceStarGiftAuctionBid.update_bid = z;
            if (j10Var != null) {
                long j3 = j10Var.a;
                if (j3 == 0) {
                    tL_inputInvoiceStarGiftAuctionBid.peer = new TLRPC.TL_inputPeerSelf();
                } else {
                    tL_inputInvoiceStarGiftAuctionBid.peer = getMessagesController().n1(j3);
                }
                tL_inputInvoiceStarGiftAuctionBid.message = j10Var.c;
                tL_inputInvoiceStarGiftAuctionBid.hide_name = j10Var.b;
            } else if (!z) {
                tL_inputInvoiceStarGiftAuctionBid.peer = new TLRPC.TL_inputPeerSelf();
                tL_inputInvoiceStarGiftAuctionBid.hide_name = false;
            }
            tLMethod_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftAuctionBid;
            getConnectionsManager().sendRequestTyped(tLMethod_payments_getPaymentForm, new oc((byte) 0), new ix0(this, a10Var, h55Var, tLMethod_payments_getPaymentForm, (byte) 1));
            return;
        }
        a10Var.a(Boolean.FALSE, null);
    }

    public final g55 l(long j, j55 j55Var) {
        yi4 yi4Var = this.a;
        Long valueOf = Long.valueOf(j);
        synchronized (((HashMap) yi4Var.c)) {
            hp9 hp9Var = (hp9) ((HashMap) yi4Var.c).get(valueOf);
            if (hp9Var == null) {
                hp9Var = (hp9) yi4Var.b;
                if (hp9Var != null) {
                    yi4Var.b = hp9Var.h;
                    hp9Var.h = null;
                } else {
                    hp9Var = new hp9(0, false);
                }
                ((HashMap) yi4Var.c).put(valueOf, hp9Var);
            }
            hp9Var.add(j55Var);
        }
        m(j);
        return b(j);
    }

    public final void m(long j) {
        int i;
        h55 d = d(j);
        d.e = true;
        gj2 gj2Var = d.d;
        if (gj2Var != null) {
            cn.r(gj2Var);
            d.d = null;
        }
        TLMethod_payments_getStarGiftAuctionState tLMethod_payments_getStarGiftAuctionState = new TLMethod_payments_getStarGiftAuctionState();
        TL_stars.TL_inputStarGiftAuction tL_inputStarGiftAuction = new TL_stars.TL_inputStarGiftAuction();
        tL_inputStarGiftAuction.gift_id = d.a;
        tLMethod_payments_getStarGiftAuctionState.auction = tL_inputStarGiftAuction;
        g55 g55Var = d.b;
        if (g55Var != null) {
            if (g55Var.f()) {
                i = Integer.MAX_VALUE;
            } else {
                TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = g55Var.f;
                if (tL_starGiftAuctionState != null) {
                    i = tL_starGiftAuctionState.version;
                }
            }
            tLMethod_payments_getStarGiftAuctionState.version = i;
            getConnectionsManager().sendRequestTyped(tLMethod_payments_getStarGiftAuctionState, new oc((byte) 0), new a10(this, j, (byte) 2));
        }
        i = 0;
        tLMethod_payments_getStarGiftAuctionState.version = i;
        getConnectionsManager().sendRequestTyped(tLMethod_payments_getStarGiftAuctionState, new oc((byte) 0), new a10(this, j, (byte) 2));
    }

    public final void n(long j, j55 j55Var) {
        yi4 yi4Var = this.a;
        Long valueOf = Long.valueOf(j);
        synchronized (((HashMap) yi4Var.c)) {
            hp9 hp9Var = (hp9) ((HashMap) yi4Var.c).get(valueOf);
            if (hp9Var != null) {
                hp9Var.remove(j55Var);
                if (hp9Var.isEmpty()) {
                    ((HashMap) yi4Var.c).remove(valueOf);
                    hp9Var.h = (hp9) yi4Var.b;
                    yi4Var.b = hp9Var;
                }
            }
        }
        h55 h55Var = (h55) this.b.get(j);
        if (h55Var != null) {
            h55Var.e = this.a.p(Long.valueOf(j));
            gj2 gj2Var = h55Var.d;
            if (gj2Var != null) {
                cn.r(gj2Var);
                h55Var.d = null;
            }
        }
    }

    public final void o() {
        SharedPreferences sharedPreferences = getMessagesController().d4;
        if (sharedPreferences != null) {
            sharedPreferences.edit().putLong("lastGiftAuctionTimeUpdate", System.currentTimeMillis()).apply();
        }
        ArrayList arrayList = this.c;
        arrayList.clear();
        LongSparseArray longSparseArray = this.b;
        int size = longSparseArray.size();
        for (int i = 0; i < size; i++) {
            h55 h55Var = (h55) longSparseArray.valueAt(i);
            g55 g55Var = h55Var.b;
            if (g55Var != null && !g55Var.f()) {
                g55 g55Var2 = h55Var.b;
                if (g55Var2.e.bid_amount > 0) {
                    arrayList.add(g55Var2);
                }
            }
        }
        List.EL.sort(arrayList, Comparator$CC.comparingInt(new jo((byte) 5)));
        Iterator it = this.f.iterator();
        while (it.hasNext()) {
            ((i55) it.next()).c(arrayList);
        }
        v28.f(this.currentAccount).k(v28.X3, new Object[0]);
    }
}

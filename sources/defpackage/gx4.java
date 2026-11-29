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
public final class gx4 extends rg0 {
    public static volatile gx4[] h = new gx4[4];
    public final pk4 a;
    public final LongSparseArray b;
    public final ArrayList c;
    public boolean d;
    public final LongSparseArray e;
    public final jb9 f;

    public gx4(int i) {
        super(i);
        this.a = new pk4((byte) 21);
        this.b = new LongSparseArray();
        this.c = new ArrayList();
        this.e = new LongSparseArray();
        this.f = new jb9(0, false);
    }

    public static gx4 c(int i) {
        gx4 gx4Var;
        gx4 gx4Var2 = h[i];
        if (gx4Var2 == null) {
            synchronized (gx4.class) {
                gx4Var = h[i];
                if (gx4Var == null) {
                    gx4[] gx4VarArr = h;
                    gx4 gx4Var3 = new gx4(i);
                    gx4VarArr[i] = gx4Var3;
                    gx4Var = gx4Var3;
                }
            }
            return gx4Var;
        }
        return gx4Var2;
    }

    public final void a(TL_stars.StarGift starGift, TL_stars.StarGiftAuctionState starGiftAuctionState, TL_stars.TL_StarGiftAuctionUserState tL_StarGiftAuctionUserState) {
        dx4 d = d(starGift.id);
        cx4 cx4Var = d.b;
        if (cx4Var == null) {
            cx4 cx4Var2 = new cx4(this.currentAccount, starGift, starGiftAuctionState, tL_StarGiftAuctionUserState);
            d.b = cx4Var2;
            cx4Var2.h = d.c;
        } else {
            cx4Var.d = starGift;
            cx4Var.a(starGiftAuctionState);
            cx4 cx4Var3 = d.b;
            cx4Var3.e = tL_StarGiftAuctionUserState;
            cx4Var3.h();
        }
        o();
        g(starGift.id);
    }

    public final cx4 b(long j) {
        dx4 dx4Var = (dx4) this.b.get(j);
        if (dx4Var != null) {
            return dx4Var.b;
        }
        return null;
    }

    public final dx4 d(long j) {
        LongSparseArray longSparseArray = this.b;
        dx4 dx4Var = (dx4) longSparseArray.get(j);
        if (dx4Var == null) {
            dx4 dx4Var2 = new dx4(j);
            longSparseArray.put(j, dx4Var2);
            return dx4Var2;
        }
        return dx4Var;
    }

    public final void e(long j, rfc rfcVar) {
        cx4 cx4Var;
        dx4 dx4Var = (dx4) this.b.get(j);
        if (dx4Var != null && (cx4Var = dx4Var.b) != null) {
            ArrayList arrayList = dx4Var.g;
            if (arrayList != null && cx4Var.e.acquired_count == arrayList.size()) {
                rfcVar.a(dx4Var.g);
                return;
            }
            TL_payments.TL_getStarGiftAuctionAcquiredGifts tL_getStarGiftAuctionAcquiredGifts = new TL_payments.TL_getStarGiftAuctionAcquiredGifts();
            tL_getStarGiftAuctionAcquiredGifts.gift_id = j;
            getConnectionsManager().sendRequestTyped(tL_getStarGiftAuctionAcquiredGifts, new lc((byte) 0), new p(this, rfcVar, dx4Var, (byte) 9));
            return;
        }
        rfcVar.a(null);
    }

    public final void f(long j, TL_payments.TL_StarGiftAuctionState tL_StarGiftAuctionState) {
        a(tL_StarGiftAuctionState.gift, tL_StarGiftAuctionState.state, tL_StarGiftAuctionState.user_state);
        dx4 dx4Var = (dx4) this.b.get(j);
        if (dx4Var != null && dx4Var.e) {
            ag2 ag2Var = new ag2(this, dx4Var, j, (byte) 22);
            dx4Var.d = ag2Var;
            hm.d3(ag2Var, tL_StarGiftAuctionState.timeout * 1000);
        }
    }

    public final void g(long j) {
        Iterator it;
        cx4 b = b(j);
        pk4 pk4Var = this.a;
        Long valueOf = Long.valueOf(j);
        synchronized (((HashMap) pk4Var.c)) {
            jb9 jb9Var = (jb9) ((HashMap) pk4Var.c).get(valueOf);
            if (jb9Var != null) {
                it = jb9Var.iterator();
            } else {
                it = null;
            }
        }
        if (b != null && it != null) {
            while (it.hasNext()) {
                ((fx4) it.next()).q(b);
            }
        }
    }

    public final void h(TL_update.TL_updateStarGiftAuctionState tL_updateStarGiftAuctionState) {
        cx4 cx4Var;
        dx4 dx4Var = (dx4) this.b.get(tL_updateStarGiftAuctionState.gift_id);
        if (dx4Var != null && (cx4Var = dx4Var.b) != null && cx4Var.a(tL_updateStarGiftAuctionState.state)) {
            o();
            g(dx4Var.a);
        }
    }

    public final void i(TL_update.TL_updateStarGiftAuctionUserState tL_updateStarGiftAuctionUserState) {
        cx4 cx4Var;
        dx4 dx4Var = (dx4) this.b.get(tL_updateStarGiftAuctionUserState.gift_id);
        if (dx4Var != null && (cx4Var = dx4Var.b) != null) {
            cx4Var.e = tL_updateStarGiftAuctionUserState.user_state;
            cx4Var.h();
            o();
            g(dx4Var.a);
        }
    }

    public final void j(long j, rfc rfcVar) {
        TL_stars.getStarGiftUpgradeAttributes getstargiftupgradeattributes = new TL_stars.getStarGiftUpgradeAttributes();
        getstargiftupgradeattributes.gift_id = j;
        getConnectionsManager().sendRequestTyped(getstargiftupgradeattributes, new lc((byte) 0), new bx4(rfcVar, (byte) 0));
    }

    public final void k(long j, sz szVar, long j2, jz jzVar) {
        boolean z;
        dx4 dx4Var = (dx4) this.b.get(j);
        if (dx4Var != null && !dx4Var.f) {
            if (!e0b.v(this.currentAccount, false).e) {
                e0b.v(this.currentAccount, false).o(new zw4(this, jzVar, j, szVar, j2));
                return;
            }
            cx4 cx4Var = dx4Var.b;
            if (cx4Var != null && cx4Var.e.bid_amount > 0) {
                z = true;
            } else {
                z = false;
            }
            dx4Var.f = true;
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
                    tL_inputInvoiceStarGiftAuctionBid.peer = getMessagesController().k1(j3);
                }
                tL_inputInvoiceStarGiftAuctionBid.message = szVar.c;
                tL_inputInvoiceStarGiftAuctionBid.hide_name = szVar.b;
            } else if (!z) {
                tL_inputInvoiceStarGiftAuctionBid.peer = new TLRPC.TL_inputPeerSelf();
                tL_inputInvoiceStarGiftAuctionBid.hide_name = false;
            }
            tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftAuctionBid;
            getConnectionsManager().sendRequestTyped(tL_payments_getPaymentForm, new lc((byte) 0), new nv0(this, jzVar, dx4Var, tL_payments_getPaymentForm, (byte) 1));
            return;
        }
        jzVar.a(Boolean.FALSE, null);
    }

    public final cx4 l(long j, fx4 fx4Var) {
        pk4 pk4Var = this.a;
        Long valueOf = Long.valueOf(j);
        synchronized (((HashMap) pk4Var.c)) {
            jb9 jb9Var = (jb9) ((HashMap) pk4Var.c).get(valueOf);
            if (jb9Var == null) {
                jb9Var = (jb9) pk4Var.b;
                if (jb9Var != null) {
                    pk4Var.b = jb9Var.h;
                    jb9Var.h = null;
                } else {
                    jb9Var = new jb9(0, false);
                }
                ((HashMap) pk4Var.c).put(valueOf, jb9Var);
            }
            jb9Var.add(fx4Var);
        }
        m(j);
        return b(j);
    }

    public final void m(long j) {
        int i;
        dx4 d = d(j);
        d.e = true;
        ag2 ag2Var = d.d;
        if (ag2Var != null) {
            hm.r(ag2Var);
            d.d = null;
        }
        TL_payments.TL_getStarGiftAuctionState tL_getStarGiftAuctionState = new TL_payments.TL_getStarGiftAuctionState();
        TL_stars.TL_inputStarGiftAuction tL_inputStarGiftAuction = new TL_stars.TL_inputStarGiftAuction();
        tL_inputStarGiftAuction.gift_id = d.a;
        tL_getStarGiftAuctionState.auction = tL_inputStarGiftAuction;
        cx4 cx4Var = d.b;
        if (cx4Var != null) {
            if (cx4Var.f()) {
                i = Integer.MAX_VALUE;
            } else {
                TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = cx4Var.f;
                if (tL_starGiftAuctionState != null) {
                    i = tL_starGiftAuctionState.version;
                }
            }
            tL_getStarGiftAuctionState.version = i;
            getConnectionsManager().sendRequestTyped(tL_getStarGiftAuctionState, new lc((byte) 0), new jz(this, j, (byte) 2));
        }
        i = 0;
        tL_getStarGiftAuctionState.version = i;
        getConnectionsManager().sendRequestTyped(tL_getStarGiftAuctionState, new lc((byte) 0), new jz(this, j, (byte) 2));
    }

    public final void n(long j, fx4 fx4Var) {
        pk4 pk4Var = this.a;
        Long valueOf = Long.valueOf(j);
        synchronized (((HashMap) pk4Var.c)) {
            jb9 jb9Var = (jb9) ((HashMap) pk4Var.c).get(valueOf);
            if (jb9Var != null) {
                jb9Var.remove(fx4Var);
                if (jb9Var.isEmpty()) {
                    ((HashMap) pk4Var.c).remove(valueOf);
                    jb9Var.h = (jb9) pk4Var.b;
                    pk4Var.b = jb9Var;
                }
            }
        }
        dx4 dx4Var = (dx4) this.b.get(j);
        if (dx4Var != null) {
            dx4Var.e = this.a.p(Long.valueOf(j));
            ag2 ag2Var = dx4Var.d;
            if (ag2Var != null) {
                hm.r(ag2Var);
                dx4Var.d = null;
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
            dx4 dx4Var = (dx4) longSparseArray.valueAt(i);
            cx4 cx4Var = dx4Var.b;
            if (cx4Var != null && !cx4Var.f()) {
                cx4 cx4Var2 = dx4Var.b;
                if (cx4Var2.e.bid_amount > 0) {
                    arrayList.add(cx4Var2);
                }
            }
        }
        List.EL.sort(arrayList, Comparator$CC.comparingInt(new nn((byte) 5)));
        Iterator it = this.f.iterator();
        while (it.hasNext()) {
            ((ex4) it.next()).c(arrayList);
        }
        op7.f(this.currentAccount).k(op7.S3, new Object[0]);
    }
}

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
public final class i45 extends kh0 {
    public static volatile i45[] h = new i45[4];
    public final lu4 a;
    public final LongSparseArray b;
    public final ArrayList c;
    public boolean d;
    public final LongSparseArray e;
    public final oo9 f;

    public i45(int i) {
        super(i);
        this.a = new lu4((byte) 26);
        this.b = new LongSparseArray();
        this.c = new ArrayList();
        this.e = new LongSparseArray();
        this.f = new oo9(0, false);
    }

    public static i45 c(int i) {
        i45 i45Var;
        i45 i45Var2 = h[i];
        if (i45Var2 == null) {
            synchronized (i45.class) {
                i45Var = h[i];
                if (i45Var == null) {
                    i45[] i45VarArr = h;
                    i45 i45Var3 = new i45(i);
                    i45VarArr[i] = i45Var3;
                    i45Var = i45Var3;
                }
            }
            return i45Var;
        }
        return i45Var2;
    }

    public final void a(TL_stars.StarGift starGift, TL_stars.StarGiftAuctionState starGiftAuctionState, TL_stars.TL_StarGiftAuctionUserState tL_StarGiftAuctionUserState) {
        f45 d = d(starGift.id);
        e45 e45Var = d.b;
        if (e45Var == null) {
            e45 e45Var2 = new e45(this.currentAccount, starGift, starGiftAuctionState, tL_StarGiftAuctionUserState);
            d.b = e45Var2;
            e45Var2.h = d.c;
        } else {
            e45Var.d = starGift;
            e45Var.a(starGiftAuctionState);
            e45 e45Var3 = d.b;
            e45Var3.e = tL_StarGiftAuctionUserState;
            e45Var3.h();
        }
        o();
        g(starGift.id);
    }

    public final e45 b(long j) {
        f45 f45Var = (f45) this.b.get(j);
        if (f45Var != null) {
            return f45Var.b;
        }
        return null;
    }

    public final f45 d(long j) {
        LongSparseArray longSparseArray = this.b;
        f45 f45Var = (f45) longSparseArray.get(j);
        if (f45Var == null) {
            f45 f45Var2 = new f45(j);
            longSparseArray.put(j, f45Var2);
            return f45Var2;
        }
        return f45Var;
    }

    public final void e(long j, yvc yvcVar) {
        e45 e45Var;
        f45 f45Var = (f45) this.b.get(j);
        if (f45Var != null && (e45Var = f45Var.b) != null) {
            ArrayList arrayList = f45Var.g;
            if (arrayList != null && e45Var.e.acquired_count == arrayList.size()) {
                yvcVar.a(f45Var.g);
                return;
            }
            TL_payments.TL_getStarGiftAuctionAcquiredGifts tL_getStarGiftAuctionAcquiredGifts = new TL_payments.TL_getStarGiftAuctionAcquiredGifts();
            tL_getStarGiftAuctionAcquiredGifts.gift_id = j;
            getConnectionsManager().sendRequestTyped(tL_getStarGiftAuctionAcquiredGifts, new tc((byte) 0), new o(this, yvcVar, f45Var, (byte) 9));
            return;
        }
        yvcVar.a(null);
    }

    public final void f(long j, TL_payments.TL_StarGiftAuctionState tL_StarGiftAuctionState) {
        a(tL_StarGiftAuctionState.gift, tL_StarGiftAuctionState.state, tL_StarGiftAuctionState.user_state);
        f45 f45Var = (f45) this.b.get(j);
        if (f45Var != null && f45Var.e) {
            ei2 ei2Var = new ei2(this, f45Var, j, (byte) 24);
            f45Var.d = ei2Var;
            cm.g3(ei2Var, tL_StarGiftAuctionState.timeout * 1000);
        }
    }

    public final void g(long j) {
        Iterator it;
        e45 b = b(j);
        lu4 lu4Var = this.a;
        Long valueOf = Long.valueOf(j);
        synchronized (((HashMap) lu4Var.c)) {
            oo9 oo9Var = (oo9) ((HashMap) lu4Var.c).get(valueOf);
            if (oo9Var != null) {
                it = oo9Var.iterator();
            } else {
                it = null;
            }
        }
        if (b != null && it != null) {
            while (it.hasNext()) {
                ((h45) it.next()).q(b);
            }
        }
    }

    public final void h(TL_update.TL_updateStarGiftAuctionState tL_updateStarGiftAuctionState) {
        e45 e45Var;
        f45 f45Var = (f45) this.b.get(tL_updateStarGiftAuctionState.gift_id);
        if (f45Var != null && (e45Var = f45Var.b) != null && e45Var.a(tL_updateStarGiftAuctionState.state)) {
            o();
            g(f45Var.a);
        }
    }

    public final void i(TL_update.TL_updateStarGiftAuctionUserState tL_updateStarGiftAuctionUserState) {
        e45 e45Var;
        f45 f45Var = (f45) this.b.get(tL_updateStarGiftAuctionUserState.gift_id);
        if (f45Var != null && (e45Var = f45Var.b) != null) {
            e45Var.e = tL_updateStarGiftAuctionUserState.user_state;
            e45Var.h();
            o();
            g(f45Var.a);
        }
    }

    public final void j(long j, yvc yvcVar) {
        TL_stars.getStarGiftUpgradeAttributes getstargiftupgradeattributes = new TL_stars.getStarGiftUpgradeAttributes();
        getstargiftupgradeattributes.gift_id = j;
        getConnectionsManager().sendRequestTyped(getstargiftupgradeattributes, new tc((byte) 0), new d45(yvcVar, (byte) 0));
    }

    public final void k(long j, j00 j00Var, long j2, zz zzVar) {
        boolean z;
        f45 f45Var = (f45) this.b.get(j);
        if (f45Var != null && !f45Var.f) {
            if (!afb.v(this.currentAccount, false).e) {
                afb.v(this.currentAccount, false).o(new b45(this, zzVar, j, j00Var, j2));
                return;
            }
            e45 e45Var = f45Var.b;
            if (e45Var != null && e45Var.e.bid_amount > 0) {
                z = true;
            } else {
                z = false;
            }
            f45Var.f = true;
            TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
            TLRPC.TL_inputInvoiceStarGiftAuctionBid tL_inputInvoiceStarGiftAuctionBid = new TLRPC.TL_inputInvoiceStarGiftAuctionBid();
            tL_inputInvoiceStarGiftAuctionBid.gift_id = j;
            tL_inputInvoiceStarGiftAuctionBid.bid_amount = j2;
            tL_inputInvoiceStarGiftAuctionBid.update_bid = z;
            if (j00Var != null) {
                long j3 = j00Var.a;
                if (j3 == 0) {
                    tL_inputInvoiceStarGiftAuctionBid.peer = new TLRPC.TL_inputPeerSelf();
                } else {
                    tL_inputInvoiceStarGiftAuctionBid.peer = getMessagesController().j1(j3);
                }
                tL_inputInvoiceStarGiftAuctionBid.message = j00Var.c;
                tL_inputInvoiceStarGiftAuctionBid.hide_name = j00Var.b;
            } else if (!z) {
                tL_inputInvoiceStarGiftAuctionBid.peer = new TLRPC.TL_inputPeerSelf();
                tL_inputInvoiceStarGiftAuctionBid.hide_name = false;
            }
            tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftAuctionBid;
            getConnectionsManager().sendRequestTyped(tL_payments_getPaymentForm, new tc((byte) 0), new kw0(this, zzVar, f45Var, tL_payments_getPaymentForm, (byte) 1));
            return;
        }
        zzVar.a(Boolean.FALSE, null);
    }

    public final e45 l(long j, h45 h45Var) {
        lu4 lu4Var = this.a;
        Long valueOf = Long.valueOf(j);
        synchronized (((HashMap) lu4Var.c)) {
            oo9 oo9Var = (oo9) ((HashMap) lu4Var.c).get(valueOf);
            if (oo9Var == null) {
                oo9Var = (oo9) lu4Var.b;
                if (oo9Var != null) {
                    lu4Var.b = oo9Var.h;
                    oo9Var.h = null;
                } else {
                    oo9Var = new oo9(0, false);
                }
                ((HashMap) lu4Var.c).put(valueOf, oo9Var);
            }
            oo9Var.add(h45Var);
        }
        m(j);
        return b(j);
    }

    public final void m(long j) {
        int i;
        f45 d = d(j);
        d.e = true;
        ei2 ei2Var = d.d;
        if (ei2Var != null) {
            cm.r(ei2Var);
            d.d = null;
        }
        TL_payments.TL_getStarGiftAuctionState tL_getStarGiftAuctionState = new TL_payments.TL_getStarGiftAuctionState();
        TL_stars.TL_inputStarGiftAuction tL_inputStarGiftAuction = new TL_stars.TL_inputStarGiftAuction();
        tL_inputStarGiftAuction.gift_id = d.a;
        tL_getStarGiftAuctionState.auction = tL_inputStarGiftAuction;
        e45 e45Var = d.b;
        if (e45Var != null) {
            if (e45Var.f()) {
                i = Integer.MAX_VALUE;
            } else {
                TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = e45Var.f;
                if (tL_starGiftAuctionState != null) {
                    i = tL_starGiftAuctionState.version;
                }
            }
            tL_getStarGiftAuctionState.version = i;
            getConnectionsManager().sendRequestTyped(tL_getStarGiftAuctionState, new tc((byte) 0), new zz(this, j, (byte) 2));
        }
        i = 0;
        tL_getStarGiftAuctionState.version = i;
        getConnectionsManager().sendRequestTyped(tL_getStarGiftAuctionState, new tc((byte) 0), new zz(this, j, (byte) 2));
    }

    public final void n(long j, h45 h45Var) {
        lu4 lu4Var = this.a;
        Long valueOf = Long.valueOf(j);
        synchronized (((HashMap) lu4Var.c)) {
            oo9 oo9Var = (oo9) ((HashMap) lu4Var.c).get(valueOf);
            if (oo9Var != null) {
                oo9Var.remove(h45Var);
                if (oo9Var.isEmpty()) {
                    ((HashMap) lu4Var.c).remove(valueOf);
                    oo9Var.h = (oo9) lu4Var.b;
                    lu4Var.b = oo9Var;
                }
            }
        }
        f45 f45Var = (f45) this.b.get(j);
        if (f45Var != null) {
            f45Var.e = this.a.O(Long.valueOf(j));
            ei2 ei2Var = f45Var.d;
            if (ei2Var != null) {
                cm.r(ei2Var);
                f45Var.d = null;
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
            f45 f45Var = (f45) longSparseArray.valueAt(i);
            e45 e45Var = f45Var.b;
            if (e45Var != null && !e45Var.f()) {
                e45 e45Var2 = f45Var.b;
                if (e45Var2.e.bid_amount > 0) {
                    arrayList.add(e45Var2);
                }
            }
        }
        List.EL.sort(arrayList, Comparator$CC.comparingInt(new in((byte) 5)));
        Iterator it = this.f.iterator();
        while (it.hasNext()) {
            ((g45) it.next()).c(arrayList);
        }
        v18.f(this.currentAccount).k(v18.U3, new Object[0]);
    }
}

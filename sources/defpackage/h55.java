package defpackage;

import android.content.SharedPreferences;
import android.util.LongSparseArray;
import j$.util.Comparator$CC;
import j$.util.List;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.tgnet.tl.TL_stars;
public final class h55 extends ii0 {
    public static volatile h55[] h = new h55[4];
    public final ti4 a;
    public final LongSparseArray b;
    public final ArrayList c;
    public boolean d;
    public final LongSparseArray e;
    public final bq9 f;

    public h55(int i) {
        super(i);
        this.a = new ti4((byte) 24);
        this.b = new LongSparseArray();
        this.c = new ArrayList();
        this.e = new LongSparseArray();
        this.f = new bq9(0, false);
    }

    public static h55 c(int i) {
        h55 h55Var;
        h55 h55Var2 = h[i];
        if (h55Var2 == null) {
            synchronized (h55.class) {
                h55Var = h[i];
                if (h55Var == null) {
                    h55[] h55VarArr = h;
                    h55 h55Var3 = new h55(i);
                    h55VarArr[i] = h55Var3;
                    h55Var = h55Var3;
                }
            }
            return h55Var;
        }
        return h55Var2;
    }

    public final void a(TL_stars.StarGift starGift, TL_stars.StarGiftAuctionState starGiftAuctionState, TL_stars.TL_StarGiftAuctionUserState tL_StarGiftAuctionUserState) {
        e55 d = d(starGift.id);
        d55 d55Var = d.b;
        if (d55Var == null) {
            d55 d55Var2 = new d55(this.currentAccount, starGift, starGiftAuctionState, tL_StarGiftAuctionUserState);
            d.b = d55Var2;
            d55Var2.h = d.c;
        } else {
            d55Var.d = starGift;
            d55Var.a(starGiftAuctionState);
            d55 d55Var3 = d.b;
            d55Var3.e = tL_StarGiftAuctionUserState;
            d55Var3.h();
        }
        o();
        g(starGift.id);
    }

    public final d55 b(long j) {
        e55 e55Var = (e55) this.b.get(j);
        if (e55Var != null) {
            return e55Var.b;
        }
        return null;
    }

    public final e55 d(long j) {
        LongSparseArray longSparseArray = this.b;
        e55 e55Var = (e55) longSparseArray.get(j);
        if (e55Var == null) {
            e55 e55Var2 = new e55(j);
            longSparseArray.put(j, e55Var2);
            return e55Var2;
        }
        return e55Var;
    }

    public final void e(long j, qhe qheVar) {
        d55 d55Var;
        e55 e55Var = (e55) this.b.get(j);
        if (e55Var != null && (d55Var = e55Var.b) != null) {
            ArrayList arrayList = e55Var.g;
            if (arrayList != null && d55Var.e.acquired_count == arrayList.size()) {
                qheVar.a(e55Var.g);
                return;
            }
            ?? tLMethod = new TLMethod();
            tLMethod.gift_id = j;
            getConnectionsManager().sendRequestTyped(tLMethod, new oc((byte) 0), new o(this, qheVar, e55Var, (byte) 9));
            return;
        }
        qheVar.a(null);
    }

    public final void f(long j, TL_payments.TL_StarGiftAuctionState tL_StarGiftAuctionState) {
        a(tL_StarGiftAuctionState.gift, tL_StarGiftAuctionState.state, tL_StarGiftAuctionState.user_state);
        e55 e55Var = (e55) this.b.get(j);
        if (e55Var != null && e55Var.e) {
            zi2 zi2Var = new zi2(this, e55Var, j, (byte) 24);
            e55Var.d = zi2Var;
            an.i3(zi2Var, tL_StarGiftAuctionState.timeout * 1000);
        }
    }

    public final void g(long j) {
        Iterator it;
        d55 b = b(j);
        ti4 ti4Var = this.a;
        Long valueOf = Long.valueOf(j);
        synchronized (((HashMap) ti4Var.c)) {
            bq9 bq9Var = (bq9) ((HashMap) ti4Var.c).get(valueOf);
            if (bq9Var != null) {
                it = bq9Var.iterator();
            } else {
                it = null;
            }
        }
        if (b != null && it != null) {
            while (it.hasNext()) {
                ((g55) it.next()).q(b);
            }
        }
    }

    public final void h(cfc cfcVar) {
        d55 d55Var;
        e55 e55Var = (e55) this.b.get(cfcVar.gift_id);
        if (e55Var != null && (d55Var = e55Var.b) != null && d55Var.a(cfcVar.state)) {
            o();
            g(e55Var.a);
        }
    }

    public final void i(dfc dfcVar) {
        d55 d55Var;
        e55 e55Var = (e55) this.b.get(dfcVar.gift_id);
        if (e55Var != null && (d55Var = e55Var.b) != null) {
            d55Var.e = dfcVar.user_state;
            d55Var.h();
            o();
            g(e55Var.a);
        }
    }

    public final void j(long j, qhe qheVar) {
        ?? tLMethod = new TLMethod();
        tLMethod.gift_id = j;
        getConnectionsManager().sendRequestTyped(tLMethod, new oc((byte) 0), new c55(qheVar, (byte) 0));
    }

    public final void k(long j, h10 h10Var, long j2, y00 y00Var) {
        boolean z;
        e55 e55Var = (e55) this.b.get(j);
        if (e55Var != null && !e55Var.f) {
            if (!sgb.v(this.currentAccount, false).e) {
                sgb.v(this.currentAccount, false).o(new a55(this, y00Var, j, h10Var, j2));
                return;
            }
            d55 d55Var = e55Var.b;
            if (d55Var != null && d55Var.e.bid_amount > 0) {
                z = true;
            } else {
                z = false;
            }
            e55Var.f = true;
            ?? tLMethod = new TLMethod();
            TLRPC.TL_inputInvoiceStarGiftAuctionBid tL_inputInvoiceStarGiftAuctionBid = new TLRPC.TL_inputInvoiceStarGiftAuctionBid();
            tL_inputInvoiceStarGiftAuctionBid.gift_id = j;
            tL_inputInvoiceStarGiftAuctionBid.bid_amount = j2;
            tL_inputInvoiceStarGiftAuctionBid.update_bid = z;
            if (h10Var != null) {
                long j3 = h10Var.a;
                if (j3 == 0) {
                    tL_inputInvoiceStarGiftAuctionBid.peer = new TLRPC.TL_inputPeerSelf();
                } else {
                    tL_inputInvoiceStarGiftAuctionBid.peer = getMessagesController().n1(j3);
                }
                tL_inputInvoiceStarGiftAuctionBid.message = h10Var.c;
                tL_inputInvoiceStarGiftAuctionBid.hide_name = h10Var.b;
            } else if (!z) {
                tL_inputInvoiceStarGiftAuctionBid.peer = new TLRPC.TL_inputPeerSelf();
                tL_inputInvoiceStarGiftAuctionBid.hide_name = false;
            }
            tLMethod.invoice = tL_inputInvoiceStarGiftAuctionBid;
            getConnectionsManager().sendRequestTyped(tLMethod, new oc((byte) 0), new ex0(this, y00Var, e55Var, (Object) tLMethod, (byte) 1));
            return;
        }
        y00Var.a(Boolean.FALSE, null);
    }

    public final d55 l(long j, g55 g55Var) {
        ti4 ti4Var = this.a;
        Long valueOf = Long.valueOf(j);
        synchronized (((HashMap) ti4Var.c)) {
            bq9 bq9Var = (bq9) ((HashMap) ti4Var.c).get(valueOf);
            if (bq9Var == null) {
                bq9Var = (bq9) ti4Var.b;
                if (bq9Var != null) {
                    ti4Var.b = bq9Var.h;
                    bq9Var.h = null;
                } else {
                    bq9Var = new bq9(0, false);
                }
                ((HashMap) ti4Var.c).put(valueOf, bq9Var);
            }
            bq9Var.add(g55Var);
        }
        m(j);
        return b(j);
    }

    public final void m(long j) {
        int i;
        e55 d = d(j);
        d.e = true;
        zi2 zi2Var = d.d;
        if (zi2Var != null) {
            an.r(zi2Var);
            d.d = null;
        }
        ?? tLMethod = new TLMethod();
        ?? tLObject = new TLObject();
        tLObject.gift_id = d.a;
        tLMethod.auction = tLObject;
        d55 d55Var = d.b;
        if (d55Var != null) {
            if (d55Var.f()) {
                i = Integer.MAX_VALUE;
            } else {
                TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = d55Var.f;
                if (tL_starGiftAuctionState != null) {
                    i = tL_starGiftAuctionState.version;
                }
            }
            tLMethod.version = i;
            getConnectionsManager().sendRequestTyped(tLMethod, new oc((byte) 0), new y00(this, j, (byte) 2));
        }
        i = 0;
        tLMethod.version = i;
        getConnectionsManager().sendRequestTyped(tLMethod, new oc((byte) 0), new y00(this, j, (byte) 2));
    }

    public final void n(long j, g55 g55Var) {
        ti4 ti4Var = this.a;
        Long valueOf = Long.valueOf(j);
        synchronized (((HashMap) ti4Var.c)) {
            bq9 bq9Var = (bq9) ((HashMap) ti4Var.c).get(valueOf);
            if (bq9Var != null) {
                bq9Var.remove(g55Var);
                if (bq9Var.isEmpty()) {
                    ((HashMap) ti4Var.c).remove(valueOf);
                    bq9Var.h = (bq9) ti4Var.b;
                    ti4Var.b = bq9Var;
                }
            }
        }
        e55 e55Var = (e55) this.b.get(j);
        if (e55Var != null) {
            e55Var.e = this.a.p(Long.valueOf(j));
            zi2 zi2Var = e55Var.d;
            if (zi2Var != null) {
                an.r(zi2Var);
                e55Var.d = null;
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
            e55 e55Var = (e55) longSparseArray.valueAt(i);
            d55 d55Var = e55Var.b;
            if (d55Var != null && !d55Var.f()) {
                d55 d55Var2 = e55Var.b;
                if (d55Var2.e.bid_amount > 0) {
                    arrayList.add(d55Var2);
                }
            }
        }
        List.EL.sort(arrayList, Comparator$CC.comparingInt(new ho((byte) 5)));
        Iterator it = this.f.iterator();
        while (it.hasNext()) {
            ((f55) it.next()).c(arrayList);
        }
        e38.f(this.currentAccount).k(e38.X3, new Object[0]);
    }
}

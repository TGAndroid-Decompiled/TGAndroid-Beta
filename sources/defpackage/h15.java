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
import org.telegram.tgnet.tl.TL_stars;
public final class h15 extends ph0 {
    public static volatile h15[] h = new h15[4];
    public final kf4 a;
    public final LongSparseArray b;
    public final ArrayList c;
    public boolean d;
    public final LongSparseArray e;
    public final oi9 f;

    public h15(int i) {
        super(i);
        this.a = new kf4((byte) 29);
        this.b = new LongSparseArray();
        this.c = new ArrayList();
        this.e = new LongSparseArray();
        this.f = new oi9(0, false);
    }

    public static h15 c(int i) {
        h15 h15Var;
        h15 h15Var2 = h[i];
        if (h15Var2 == null) {
            synchronized (h15.class) {
                h15Var = h[i];
                if (h15Var == null) {
                    h15[] h15VarArr = h;
                    h15 h15Var3 = new h15(i);
                    h15VarArr[i] = h15Var3;
                    h15Var = h15Var3;
                }
            }
            return h15Var;
        }
        return h15Var2;
    }

    public final void a(TL_stars.StarGift starGift, usc uscVar, ysc yscVar) {
        e15 d = d(starGift.id);
        d15 d15Var = d.b;
        if (d15Var == null) {
            d15 d15Var2 = new d15(this.currentAccount, starGift, uscVar, yscVar);
            d.b = d15Var2;
            d15Var2.h = d.c;
        } else {
            d15Var.d = starGift;
            d15Var.a(uscVar);
            d15 d15Var3 = d.b;
            d15Var3.e = yscVar;
            d15Var3.h();
        }
        o();
        g(starGift.id);
    }

    public final d15 b(long j) {
        e15 e15Var = (e15) this.b.get(j);
        if (e15Var != null) {
            return e15Var.b;
        }
        return null;
    }

    public final e15 d(long j) {
        LongSparseArray longSparseArray = this.b;
        e15 e15Var = (e15) longSparseArray.get(j);
        if (e15Var == null) {
            e15 e15Var2 = new e15(j);
            longSparseArray.put(j, e15Var2);
            return e15Var2;
        }
        return e15Var;
    }

    public final void e(long j, ubf ubfVar) {
        d15 d15Var;
        e15 e15Var = (e15) this.b.get(j);
        if (e15Var != null && (d15Var = e15Var.b) != null) {
            ArrayList arrayList = e15Var.g;
            if (arrayList != null && d15Var.e.acquired_count == arrayList.size()) {
                ubfVar.a(e15Var.g);
                return;
            }
            ?? tLMethod = new TLMethod();
            tLMethod.gift_id = j;
            getConnectionsManager().sendRequestTyped(tLMethod, new lc((byte) 0), new p(this, ubfVar, e15Var, (byte) 9));
            return;
        }
        ubfVar.a(null);
    }

    public final void f(long j, hid hidVar) {
        a(hidVar.gift, hidVar.state, hidVar.user_state);
        e15 e15Var = (e15) this.b.get(j);
        if (e15Var != null && e15Var.e) {
            og2 og2Var = new og2(this, e15Var, j, (byte) 24);
            e15Var.d = og2Var;
            nm.i3(og2Var, hidVar.timeout * 1000);
        }
    }

    public final void g(long j) {
        Iterator it;
        d15 b = b(j);
        kf4 kf4Var = this.a;
        Long valueOf = Long.valueOf(j);
        synchronized (((HashMap) kf4Var.c)) {
            oi9 oi9Var = (oi9) ((HashMap) kf4Var.c).get(valueOf);
            if (oi9Var != null) {
                it = oi9Var.iterator();
            } else {
                it = null;
            }
        }
        if (b != null && it != null) {
            while (it.hasNext()) {
                ((g15) it.next()).q(b);
            }
        }
    }

    public final void h(x0d x0dVar) {
        d15 d15Var;
        e15 e15Var = (e15) this.b.get(x0dVar.gift_id);
        if (e15Var != null && (d15Var = e15Var.b) != null && d15Var.a(x0dVar.state)) {
            o();
            g(e15Var.a);
        }
    }

    public final void i(y0d y0dVar) {
        d15 d15Var;
        e15 e15Var = (e15) this.b.get(y0dVar.gift_id);
        if (e15Var != null && (d15Var = e15Var.b) != null) {
            d15Var.e = y0dVar.user_state;
            d15Var.h();
            o();
            g(e15Var.a);
        }
    }

    public final void j(long j, ubf ubfVar) {
        ?? tLMethod = new TLMethod();
        tLMethod.gift_id = j;
        getConnectionsManager().sendRequestTyped(tLMethod, new lc((byte) 0), new c15(ubfVar, (byte) 0));
    }

    public final void k(long j, s00 s00Var, long j2, j00 j00Var) {
        boolean z;
        e15 e15Var = (e15) this.b.get(j);
        if (e15Var != null && !e15Var.f) {
            if (!h7b.v(this.currentAccount, false).e) {
                h7b.v(this.currentAccount, false).o(new a15(this, j00Var, j, s00Var, j2));
                return;
            }
            d15 d15Var = e15Var.b;
            if (d15Var != null && d15Var.e.bid_amount > 0) {
                z = true;
            } else {
                z = false;
            }
            e15Var.f = true;
            ?? tLMethod = new TLMethod();
            ?? tLObject = new TLObject();
            tLObject.gift_id = j;
            tLObject.bid_amount = j2;
            tLObject.update_bid = z;
            if (s00Var != null) {
                long j3 = s00Var.a;
                if (j3 == 0) {
                    tLObject.peer = new TLObject();
                } else {
                    tLObject.peer = getMessagesController().n1(j3);
                }
                tLObject.message = s00Var.c;
                tLObject.hide_name = s00Var.b;
            } else if (!z) {
                tLObject.peer = new TLObject();
                tLObject.hide_name = false;
            }
            tLMethod.invoice = tLObject;
            getConnectionsManager().sendRequestTyped(tLMethod, new lc((byte) 0), new ew0(this, j00Var, e15Var, (Object) tLMethod, (byte) 1));
            return;
        }
        j00Var.a(Boolean.FALSE, null);
    }

    public final d15 l(long j, g15 g15Var) {
        kf4 kf4Var = this.a;
        Long valueOf = Long.valueOf(j);
        synchronized (((HashMap) kf4Var.c)) {
            oi9 oi9Var = (oi9) ((HashMap) kf4Var.c).get(valueOf);
            if (oi9Var == null) {
                oi9Var = (oi9) kf4Var.b;
                if (oi9Var != null) {
                    kf4Var.b = oi9Var.h;
                    oi9Var.h = null;
                } else {
                    oi9Var = new oi9(0, false);
                }
                ((HashMap) kf4Var.c).put(valueOf, oi9Var);
            }
            oi9Var.add(g15Var);
        }
        m(j);
        return b(j);
    }

    public final void m(long j) {
        int i;
        e15 d = d(j);
        d.e = true;
        og2 og2Var = d.d;
        if (og2Var != null) {
            nm.r(og2Var);
            d.d = null;
        }
        ?? tLMethod = new TLMethod();
        ?? tLObject = new TLObject();
        tLObject.gift_id = d.a;
        tLMethod.auction = tLObject;
        d15 d15Var = d.b;
        if (d15Var != null) {
            if (d15Var.f()) {
                i = Integer.MAX_VALUE;
            } else {
                vsc vscVar = d15Var.f;
                if (vscVar != null) {
                    i = vscVar.version;
                }
            }
            tLMethod.version = i;
            getConnectionsManager().sendRequestTyped(tLMethod, new lc((byte) 0), new j00(this, j, (byte) 2));
        }
        i = 0;
        tLMethod.version = i;
        getConnectionsManager().sendRequestTyped(tLMethod, new lc((byte) 0), new j00(this, j, (byte) 2));
    }

    public final void n(long j, g15 g15Var) {
        kf4 kf4Var = this.a;
        Long valueOf = Long.valueOf(j);
        synchronized (((HashMap) kf4Var.c)) {
            oi9 oi9Var = (oi9) ((HashMap) kf4Var.c).get(valueOf);
            if (oi9Var != null) {
                oi9Var.remove(g15Var);
                if (oi9Var.isEmpty()) {
                    ((HashMap) kf4Var.c).remove(valueOf);
                    oi9Var.h = (oi9) kf4Var.b;
                    kf4Var.b = oi9Var;
                }
            }
        }
        e15 e15Var = (e15) this.b.get(j);
        if (e15Var != null) {
            e15Var.e = this.a.M(Long.valueOf(j));
            og2 og2Var = e15Var.d;
            if (og2Var != null) {
                nm.r(og2Var);
                e15Var.d = null;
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
            e15 e15Var = (e15) longSparseArray.valueAt(i);
            d15 d15Var = e15Var.b;
            if (d15Var != null && !d15Var.f()) {
                d15 d15Var2 = e15Var.b;
                if (d15Var2.e.bid_amount > 0) {
                    arrayList.add(d15Var2);
                }
            }
        }
        List.EL.sort(arrayList, Comparator$CC.comparingInt(new tn((byte) 5)));
        Iterator it = this.f.iterator();
        while (it.hasNext()) {
            ((f15) it.next()).c(arrayList);
        }
        ex7.f(this.currentAccount).k(ex7.X3, new Object[0]);
    }
}

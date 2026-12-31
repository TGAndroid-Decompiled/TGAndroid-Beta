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
public final class ry4 extends jh0 {
    public static volatile ry4[] h = new ry4[4];
    public final k49 a;
    public final LongSparseArray b;
    public final ArrayList c;
    public boolean d;
    public final LongSparseArray e;
    public final ed9 f;

    public ry4(int i) {
        super(i);
        this.a = new k49((byte) 2);
        this.b = new LongSparseArray();
        this.c = new ArrayList();
        this.e = new LongSparseArray();
        this.f = new ed9(0, false);
    }

    public static ry4 c(int i) {
        ry4 ry4Var;
        ry4 ry4Var2 = h[i];
        if (ry4Var2 == null) {
            synchronized (ry4.class) {
                ry4Var = h[i];
                if (ry4Var == null) {
                    ry4[] ry4VarArr = h;
                    ry4 ry4Var3 = new ry4(i);
                    ry4VarArr[i] = ry4Var3;
                    ry4Var = ry4Var3;
                }
            }
            return ry4Var;
        }
        return ry4Var2;
    }

    public final void a(fwc fwcVar, exc excVar, ixc ixcVar) {
        oy4 d = d(fwcVar.id);
        ny4 ny4Var = d.b;
        if (ny4Var == null) {
            ny4 ny4Var2 = new ny4(this.currentAccount, fwcVar, excVar, ixcVar);
            d.b = ny4Var2;
            ny4Var2.h = d.c;
        } else {
            ny4Var.d = fwcVar;
            ny4Var.a(excVar);
            ny4 ny4Var3 = d.b;
            ny4Var3.e = ixcVar;
            ny4Var3.h();
        }
        o();
        g(fwcVar.id);
    }

    public final ny4 b(long j) {
        oy4 oy4Var = (oy4) this.b.get(j);
        if (oy4Var != null) {
            return oy4Var.b;
        }
        return null;
    }

    public final oy4 d(long j) {
        LongSparseArray longSparseArray = this.b;
        oy4 oy4Var = (oy4) longSparseArray.get(j);
        if (oy4Var == null) {
            oy4 oy4Var2 = new oy4(j);
            longSparseArray.put(j, oy4Var2);
            return oy4Var2;
        }
        return oy4Var;
    }

    public final void e(long j, yjf yjfVar) {
        ny4 ny4Var;
        oy4 oy4Var = (oy4) this.b.get(j);
        if (oy4Var != null && (ny4Var = oy4Var.b) != null) {
            ArrayList arrayList = oy4Var.g;
            if (arrayList != null && ny4Var.e.acquired_count == arrayList.size()) {
                yjfVar.a(oy4Var.g);
                return;
            }
            ?? tLMethod = new TLMethod();
            tLMethod.gift_id = j;
            getConnectionsManager().sendRequestTyped(tLMethod, new mc((byte) 0), new p(this, yjfVar, oy4Var, (byte) 9));
            return;
        }
        yjfVar.a(null);
    }

    public final void f(long j, zqd zqdVar) {
        a(zqdVar.gift, zqdVar.state, zqdVar.user_state);
        oy4 oy4Var = (oy4) this.b.get(j);
        if (oy4Var != null && oy4Var.e) {
            bf2 bf2Var = new bf2(this, oy4Var, j, (byte) 24);
            oy4Var.d = bf2Var;
            pm.i3(bf2Var, zqdVar.timeout * 1000);
        }
    }

    public final void g(long j) {
        Iterator it;
        ny4 b = b(j);
        k49 k49Var = this.a;
        Long valueOf = Long.valueOf(j);
        synchronized (((HashMap) k49Var.c)) {
            ed9 ed9Var = (ed9) ((HashMap) k49Var.c).get(valueOf);
            if (ed9Var != null) {
                it = ed9Var.iterator();
            } else {
                it = null;
            }
        }
        if (b != null && it != null) {
            while (it.hasNext()) {
                ((qy4) it.next()).q(b);
            }
        }
    }

    public final void h(f7d f7dVar) {
        ny4 ny4Var;
        oy4 oy4Var = (oy4) this.b.get(f7dVar.gift_id);
        if (oy4Var != null && (ny4Var = oy4Var.b) != null && ny4Var.a(f7dVar.state)) {
            o();
            g(oy4Var.a);
        }
    }

    public final void i(g7d g7dVar) {
        ny4 ny4Var;
        oy4 oy4Var = (oy4) this.b.get(g7dVar.gift_id);
        if (oy4Var != null && (ny4Var = oy4Var.b) != null) {
            ny4Var.e = g7dVar.user_state;
            ny4Var.h();
            o();
            g(oy4Var.a);
        }
    }

    public final void j(long j, yjf yjfVar) {
        ?? tLMethod = new TLMethod();
        tLMethod.gift_id = j;
        getConnectionsManager().sendRequestTyped(tLMethod, new mc((byte) 0), new my4(yjfVar, (byte) 0));
    }

    public final void k(long j, o00 o00Var, long j2, f00 f00Var) {
        boolean z;
        oy4 oy4Var = (oy4) this.b.get(j);
        if (oy4Var != null && !oy4Var.f) {
            if (!l0b.v(this.currentAccount, false).e) {
                l0b.v(this.currentAccount, false).o(new ky4(this, f00Var, j, o00Var, j2));
                return;
            }
            ny4 ny4Var = oy4Var.b;
            if (ny4Var != null && ny4Var.e.bid_amount > 0) {
                z = true;
            } else {
                z = false;
            }
            oy4Var.f = true;
            ?? tLMethod = new TLMethod();
            ?? tLObject = new TLObject();
            tLObject.gift_id = j;
            tLObject.bid_amount = j2;
            tLObject.update_bid = z;
            if (o00Var != null) {
                long j3 = o00Var.a;
                if (j3 == 0) {
                    tLObject.peer = new TLObject();
                } else {
                    tLObject.peer = getMessagesController().n1(j3);
                }
                tLObject.message = o00Var.c;
                tLObject.hide_name = o00Var.b;
            } else if (!z) {
                tLObject.peer = new TLObject();
                tLObject.hide_name = false;
            }
            tLMethod.invoice = tLObject;
            getConnectionsManager().sendRequestTyped(tLMethod, new mc((byte) 0), new tv0(this, f00Var, oy4Var, (Object) tLMethod, (byte) 1));
            return;
        }
        f00Var.a(Boolean.FALSE, null);
    }

    public final ny4 l(long j, qy4 qy4Var) {
        k49 k49Var = this.a;
        Long valueOf = Long.valueOf(j);
        synchronized (((HashMap) k49Var.c)) {
            ed9 ed9Var = (ed9) ((HashMap) k49Var.c).get(valueOf);
            if (ed9Var == null) {
                ed9Var = (ed9) k49Var.b;
                if (ed9Var != null) {
                    k49Var.b = ed9Var.h;
                    ed9Var.h = null;
                } else {
                    ed9Var = new ed9(0, false);
                }
                ((HashMap) k49Var.c).put(valueOf, ed9Var);
            }
            ed9Var.add(qy4Var);
        }
        m(j);
        return b(j);
    }

    public final void m(long j) {
        int i;
        oy4 d = d(j);
        d.e = true;
        bf2 bf2Var = d.d;
        if (bf2Var != null) {
            pm.r(bf2Var);
            d.d = null;
        }
        ?? tLMethod = new TLMethod();
        ?? tLObject = new TLObject();
        tLObject.gift_id = d.a;
        tLMethod.auction = tLObject;
        ny4 ny4Var = d.b;
        if (ny4Var != null) {
            if (ny4Var.f()) {
                i = Integer.MAX_VALUE;
            } else {
                fxc fxcVar = ny4Var.f;
                if (fxcVar != null) {
                    i = fxcVar.version;
                }
            }
            tLMethod.version = i;
            getConnectionsManager().sendRequestTyped(tLMethod, new mc((byte) 0), new f00(this, j, (byte) 2));
        }
        i = 0;
        tLMethod.version = i;
        getConnectionsManager().sendRequestTyped(tLMethod, new mc((byte) 0), new f00(this, j, (byte) 2));
    }

    public final void n(long j, qy4 qy4Var) {
        k49 k49Var = this.a;
        Long valueOf = Long.valueOf(j);
        synchronized (((HashMap) k49Var.c)) {
            ed9 ed9Var = (ed9) ((HashMap) k49Var.c).get(valueOf);
            if (ed9Var != null) {
                ed9Var.remove(qy4Var);
                if (ed9Var.isEmpty()) {
                    ((HashMap) k49Var.c).remove(valueOf);
                    ed9Var.h = (ed9) k49Var.b;
                    k49Var.b = ed9Var;
                }
            }
        }
        oy4 oy4Var = (oy4) this.b.get(j);
        if (oy4Var != null) {
            oy4Var.e = this.a.E(Long.valueOf(j));
            bf2 bf2Var = oy4Var.d;
            if (bf2Var != null) {
                pm.r(bf2Var);
                oy4Var.d = null;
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
            oy4 oy4Var = (oy4) longSparseArray.valueAt(i);
            ny4 ny4Var = oy4Var.b;
            if (ny4Var != null && !ny4Var.f()) {
                ny4 ny4Var2 = oy4Var.b;
                if (ny4Var2.e.bid_amount > 0) {
                    arrayList.add(ny4Var2);
                }
            }
        }
        List.EL.sort(arrayList, Comparator$CC.comparingInt(new vn((byte) 5)));
        Iterator it = this.f.iterator();
        while (it.hasNext()) {
            ((py4) it.next()).c(arrayList);
        }
        ws7.f(this.currentAccount).k(ws7.X3, new Object[0]);
    }
}

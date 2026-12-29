package defpackage;

import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseIntArray;
import com.google.android.gms.cast.MediaError;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.DesugarCollections;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
public final class sj9 {
    public static final zl6 k = new zl6("RemoteMediaClient", null);
    public final bfg c;
    public final sbg d;
    public final h07 e;
    public alg f;
    public TaskCompletionSource g;
    public final CopyOnWriteArrayList h = new CopyOnWriteArrayList();
    public final CopyOnWriteArrayList i = new CopyOnWriteArrayList();
    public final ConcurrentHashMap j = new ConcurrentHashMap();
    public final Object a = new Object();
    public final yi9 b = new yi9(Looper.getMainLooper(), (byte) 3);

    static {
        String str = bfg.v;
    }

    public sj9(bfg bfgVar) {
        sbg sbgVar = new sbg(this);
        this.d = sbgVar;
        this.c = bfgVar;
        bfgVar.h = new ovf(this, (byte) 7);
        bfgVar.c = sbgVar;
        ?? obj = new Object();
        obj.m = DesugarCollections.synchronizedSet(new HashSet());
        obj.b = new zl6("MediaQueue", null);
        obj.c = this;
        obj.d = new ArrayList();
        obj.e = new SparseIntArray();
        obj.g = new ArrayList();
        obj.h = new ArrayDeque(20);
        obj.i = new yi9(Looper.getMainLooper(), (byte) 3);
        obj.j = new s04(obj, (byte) 4);
        p(new wgi(obj, (byte) 1));
        obj.f = new xgi(obj);
        obj.a = obj.e();
        obj.d();
        this.e = obj;
    }

    public static ybb t() {
        ybb ybbVar = new ybb(null, (byte) 1);
        ybbVar.a(new vig(new Status(17, null, null, null), (byte) 0));
        return ybbVar;
    }

    public static final void x(mjg mjgVar) {
        try {
            mjgVar.p();
        } catch (IllegalArgumentException e) {
            throw e;
        } catch (Throwable unused) {
            mjgVar.a(new vig(new Status(2100, null, null, null), (byte) 1));
        }
    }

    public final long a() {
        long o;
        synchronized (this.a) {
            ryh.e("Must be called from the main thread.");
            o = this.c.o();
        }
        return o;
    }

    public final int b() {
        int i;
        synchronized (this.a) {
            ryh.e("Must be called from the main thread.");
            v77 e = e();
            if (e != null) {
                i = e.f;
            } else {
                i = 0;
            }
        }
        return i;
    }

    public final s17 c() {
        ryh.e("Must be called from the main thread.");
        v77 e = e();
        if (e == null) {
            return null;
        }
        Integer num = (Integer) e.R.get(e.x);
        if (num == null) {
            return null;
        }
        return (s17) e.K.get(num.intValue());
    }

    public final MediaInfo d() {
        MediaInfo mediaInfo;
        synchronized (this.a) {
            ryh.e("Must be called from the main thread.");
            v77 v77Var = this.c.f;
            if (v77Var == null) {
                mediaInfo = null;
            } else {
                mediaInfo = v77Var.a;
            }
        }
        return mediaInfo;
    }

    public final v77 e() {
        v77 v77Var;
        synchronized (this.a) {
            ryh.e("Must be called from the main thread.");
            v77Var = this.c.f;
        }
        return v77Var;
    }

    public final int f() {
        int i;
        synchronized (this.a) {
            ryh.e("Must be called from the main thread.");
            v77 e = e();
            if (e != null) {
                i = e.e;
            } else {
                i = 1;
            }
        }
        return i;
    }

    public final long g() {
        MediaInfo mediaInfo;
        long j;
        synchronized (this.a) {
            ryh.e("Must be called from the main thread.");
            v77 v77Var = this.c.f;
            if (v77Var == null) {
                mediaInfo = null;
            } else {
                mediaInfo = v77Var.a;
            }
            if (mediaInfo != null) {
                j = mediaInfo.e;
            } else {
                j = 0;
            }
        }
        return j;
    }

    public final boolean h() {
        ryh.e("Must be called from the main thread.");
        if (!i()) {
            ryh.e("Must be called from the main thread.");
            v77 e = e();
            if ((e == null || e.e != 5) && !m() && !l() && !k()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final boolean i() {
        ryh.e("Must be called from the main thread.");
        v77 e = e();
        if (e != null && e.e == 4) {
            return true;
        }
        return false;
    }

    public final boolean j() {
        ryh.e("Must be called from the main thread.");
        MediaInfo d = d();
        if (d != null && d.b == 2) {
            return true;
        }
        return false;
    }

    public final boolean k() {
        ryh.e("Must be called from the main thread.");
        v77 e = e();
        if (e != null && e.x != 0) {
            return true;
        }
        return false;
    }

    public final boolean l() {
        ryh.e("Must be called from the main thread.");
        v77 e = e();
        if (e == null) {
            return false;
        }
        if (e.e == 3) {
            return true;
        }
        if (!j() || b() != 2) {
            return false;
        }
        return true;
    }

    public final boolean m() {
        ryh.e("Must be called from the main thread.");
        v77 e = e();
        if (e != null && e.e == 2) {
            return true;
        }
        return false;
    }

    public final boolean n() {
        ryh.e("Must be called from the main thread.");
        v77 e = e();
        if (e != null && e.L) {
            return true;
        }
        return false;
    }

    public final void o(String str) {
        char c;
        int i;
        int i2;
        v77 v77Var;
        int[] j;
        bfg bfgVar = this.c;
        xfg xfgVar = bfgVar.o;
        xfg xfgVar2 = bfgVar.n;
        xfg xfgVar3 = bfgVar.j;
        List<xfg> list = bfgVar.d;
        zl6 zl6Var = bfgVar.a;
        zl6Var.b("message received: %s", str);
        String str2 = zl6Var.a;
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString("type");
            long optLong = jSONObject.optLong("requestId", -1L);
            c = 1;
            try {
                switch (string.hashCode()) {
                    case -1830647528:
                        if (string.equals("LOAD_CANCELLED")) {
                            xfgVar3.b(optLong, 2101, bfg.c(jSONObject));
                            return;
                        }
                        return;
                    case -1790231854:
                        if (string.equals("QUEUE_ITEMS")) {
                            bfgVar.s.b(optLong, 0, null);
                            bfgVar.e("QUEUE_ITEMS", jSONObject);
                            if (bfgVar.h != null) {
                                JSONArray jSONArray = jSONObject.getJSONArray("items");
                                s17[] s17VarArr = new s17[jSONArray.length()];
                                for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                                    s17VarArr[i3] = new cf3(jSONArray.getJSONObject(i3)).e();
                                }
                                Iterator it = ((sj9) bfgVar.h.b).i.iterator();
                                while (it.hasNext()) {
                                    ((rj9) it.next()).k(s17VarArr);
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    case -1125000185:
                        if (string.equals("INVALID_REQUEST")) {
                            Log.w(str2, zl6Var.d("received unexpected error: Invalid Request.", new Object[0]));
                            for (xfg xfgVar4 : list) {
                                xfgVar4.b(optLong, 2001, bfg.c(jSONObject));
                            }
                            return;
                        }
                        return;
                    case -262628938:
                        if (string.equals("LOAD_FAILED")) {
                            xfgVar3.b(optLong, 2100, bfg.c(jSONObject));
                            return;
                        }
                        return;
                    case 66247144:
                        if (string.equals("ERROR")) {
                            for (xfg xfgVar5 : list) {
                                xfgVar5.b(optLong, 2100, bfg.c(jSONObject));
                            }
                            if (bfgVar.h != null) {
                                MediaError b = MediaError.b(jSONObject);
                                Iterator it2 = ((sj9) bfgVar.h.b).i.iterator();
                                while (it2.hasNext()) {
                                    ((rj9) it2.next()).b(b);
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    case 154411710:
                        if (string.equals("QUEUE_CHANGE")) {
                            bfgVar.t.b(optLong, 0, null);
                            bfgVar.e("QUEUE_CHANGE", jSONObject);
                            if (bfgVar.h != null) {
                                String string2 = jSONObject.getString("changeType");
                                int[] j2 = bfg.j(jSONObject.getJSONArray("itemIds"));
                                int optInt = jSONObject.optInt("insertBefore", 0);
                                if (j2 != null) {
                                    switch (string2.hashCode()) {
                                        case -2130463047:
                                            if (string2.equals("INSERT")) {
                                                Iterator it3 = ((sj9) bfgVar.h.b).i.iterator();
                                                while (it3.hasNext()) {
                                                    ((rj9) it3.next()).j(j2, optInt);
                                                }
                                                return;
                                            }
                                            return;
                                        case -1881281404:
                                            if (string2.equals("REMOVE")) {
                                                Iterator it4 = ((sj9) bfgVar.h.b).i.iterator();
                                                while (it4.hasNext()) {
                                                    ((rj9) it4.next()).l(j2);
                                                }
                                                return;
                                            }
                                            return;
                                        case -1785516855:
                                            if (string2.equals("UPDATE")) {
                                                int[] j3 = bfg.j(jSONObject.getJSONArray("itemIds"));
                                                ryh.i(j3, "A list of item IDs is expected in a QUEUE UPDATE message.");
                                                JSONArray optJSONArray = jSONObject.optJSONArray("reorderItemIds");
                                                if (optJSONArray != null) {
                                                    ArrayList c2 = hf1.c(j3);
                                                    int optInt2 = jSONObject.optInt("insertBefore", 0);
                                                    int[] j4 = bfg.j(optJSONArray);
                                                    ryh.h(j4);
                                                    ArrayList c3 = hf1.c(j4);
                                                    Iterator it5 = ((sj9) bfgVar.h.b).i.iterator();
                                                    while (it5.hasNext()) {
                                                        ((rj9) it5.next()).m(c2, c3, optInt2);
                                                    }
                                                    return;
                                                }
                                                Iterator it6 = ((sj9) bfgVar.h.b).i.iterator();
                                                while (it6.hasNext()) {
                                                    ((rj9) it6.next()).i(j3);
                                                }
                                                return;
                                            }
                                            return;
                                        case 1122976047:
                                            if (string2.equals("ITEMS_CHANGE")) {
                                                Iterator it7 = ((sj9) bfgVar.h.b).i.iterator();
                                                while (it7.hasNext()) {
                                                    ((rj9) it7.next()).n(j2);
                                                }
                                                return;
                                            }
                                            return;
                                        default:
                                            return;
                                    }
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    case 431600379:
                        if (string.equals("INVALID_PLAYER_STATE")) {
                            Log.w(str2, zl6Var.d("received unexpected error: Invalid Player State.", new Object[0]));
                            for (xfg xfgVar6 : list) {
                                xfgVar6.b(optLong, 2100, bfg.c(jSONObject));
                            }
                            return;
                        }
                        return;
                    case 823510221:
                        if (string.equals("MEDIA_STATUS")) {
                            JSONArray jSONArray2 = jSONObject.getJSONArray("status");
                            if (jSONArray2.length() > 0) {
                                JSONObject jSONObject2 = jSONArray2.getJSONObject(0);
                                boolean c4 = xfgVar3.c(optLong);
                                if ((xfgVar2.d() && !xfgVar2.c(optLong)) || (xfgVar.d() && !xfgVar.c(optLong))) {
                                    i = 1;
                                } else {
                                    i = 0;
                                }
                                if (!c4 && (v77Var = bfgVar.f) != null) {
                                    i2 = v77Var.b(jSONObject2, i);
                                } else {
                                    v77 v77Var2 = new v77(null, 0L, 0, 0.0d, 0, 0, 0L, 0L, 0.0d, false, null, 0, 0, null, 0, null, false, null, null, null, null);
                                    v77Var2.b(jSONObject2, 0);
                                    bfgVar.f = v77Var2;
                                    bfgVar.e = SystemClock.elapsedRealtime();
                                    i2 = 127;
                                }
                                if ((i2 & 1) != 0) {
                                    bfgVar.e = SystemClock.elapsedRealtime();
                                    bfgVar.i = -1;
                                    bfgVar.i();
                                }
                                if ((i2 & 2) != 0) {
                                    bfgVar.e = SystemClock.elapsedRealtime();
                                    bfgVar.i();
                                }
                                if ((i2 & 128) != 0) {
                                    bfgVar.e = SystemClock.elapsedRealtime();
                                }
                                if ((i2 & 4) != 0) {
                                    bfgVar.f();
                                }
                                if ((i2 & 8) != 0) {
                                    bfgVar.h();
                                }
                                if ((i2 & 16) != 0) {
                                    bfgVar.g();
                                }
                                if ((i2 & 32) != 0) {
                                    bfgVar.e = SystemClock.elapsedRealtime();
                                    ovf ovfVar = bfgVar.h;
                                    if (ovfVar != null) {
                                        sj9 sj9Var = (sj9) ovfVar.b;
                                        Iterator it8 = sj9Var.h.iterator();
                                        if (!it8.hasNext()) {
                                            Iterator it9 = sj9Var.i.iterator();
                                            while (it9.hasNext()) {
                                                ((rj9) it9.next()).a();
                                            }
                                        } else {
                                            throw zt6.l(it8);
                                        }
                                    }
                                }
                                if ((i2 & 64) != 0) {
                                    bfgVar.e = SystemClock.elapsedRealtime();
                                    bfgVar.i();
                                }
                            } else {
                                bfgVar.f = null;
                                bfgVar.i();
                                bfgVar.f();
                                bfgVar.h();
                                bfgVar.g();
                            }
                            for (xfg xfgVar7 : list) {
                                xfgVar7.b(optLong, 0, null);
                            }
                            return;
                        }
                        return;
                    case 2107149050:
                        if (string.equals("QUEUE_ITEM_IDS")) {
                            bfgVar.r.b(optLong, 0, null);
                            bfgVar.e("QUEUE_ITEM_IDS", jSONObject);
                            if (bfgVar.h != null && (j = bfg.j(jSONObject.getJSONArray("itemIds"))) != null) {
                                Iterator it10 = ((sj9) bfgVar.h.b).i.iterator();
                                while (it10.hasNext()) {
                                    ((rj9) it10.next()).i(j);
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        return;
                }
            } catch (JSONException e) {
                e = e;
                Object[] objArr = new Object[2];
                objArr[0] = e.getMessage();
                objArr[c] = str;
                Log.w(str2, zl6Var.d("Message is malformed (%s); ignoring: %s", objArr));
            }
        } catch (JSONException e2) {
            e = e2;
            c = 1;
        }
    }

    public final void p(rj9 rj9Var) {
        ryh.e("Must be called from the main thread.");
        if (rj9Var != null) {
            this.i.add(rj9Var);
        }
    }

    public final BasePendingResult q(e47 e47Var) {
        ryh.e("Must be called from the main thread.");
        if (!w()) {
            return t();
        }
        rfg rfgVar = new rfg(this, e47Var, (byte) 2);
        x(rfgVar);
        return rfgVar;
    }

    public final void r() {
        ryh.e("Must be called from the main thread.");
        int f = f();
        if (f != 4 && f != 2) {
            ryh.e("Must be called from the main thread.");
            if (!w()) {
                t();
                return;
            } else {
                x(new dcg(this, (byte) 6));
                return;
            }
        }
        ryh.e("Must be called from the main thread.");
        if (!w()) {
            t();
        } else {
            x(new dcg(this, (byte) 5));
        }
    }

    public final int s() {
        s17 c;
        if (d() != null && h()) {
            if (i()) {
                return 6;
            }
            if (m()) {
                return 3;
            }
            if (l()) {
                return 2;
            }
            if (k() && (c = c()) != null && c.a != null) {
                return 6;
            }
        }
        return 0;
    }

    public final void u() {
        alg algVar = this.f;
        if (algVar == null) {
            return;
        }
        ryh.e("Must be called from the main thread.");
        String str = this.c.b;
        hf1.b(str);
        synchronized (algVar.D) {
            algVar.D.put(str, this);
        }
        the b = uhe.b();
        b.a = new aig(algVar, str, this);
        b.d = (char) 8413;
        algVar.e(1, b.a());
        ryh.e("Must be called from the main thread.");
        if (!w()) {
            t();
        } else {
            x(new dcg(this, (byte) 0));
        }
    }

    public final void v(alg algVar) {
        sj9 sj9Var;
        alg algVar2 = this.f;
        if (algVar2 != algVar) {
            if (algVar2 != null) {
                this.c.m();
                this.e.c();
                ryh.e("Must be called from the main thread.");
                String str = this.c.b;
                if (!TextUtils.isEmpty(str)) {
                    synchronized (algVar2.D) {
                        sj9Var = (sj9) algVar2.D.remove(str);
                    }
                    the b = uhe.b();
                    b.a = new aig(algVar2, sj9Var, str);
                    b.d = (char) 8414;
                    algVar2.e(1, b.a());
                    this.d.b = null;
                    this.b.removeCallbacksAndMessages(null);
                } else {
                    ej6.j("Channel namespace cannot be null or empty");
                    return;
                }
            }
            this.f = algVar;
            if (algVar != null) {
                this.d.b = algVar;
            }
        }
    }

    public final boolean w() {
        if (this.f != null) {
            return true;
        }
        return false;
    }
}

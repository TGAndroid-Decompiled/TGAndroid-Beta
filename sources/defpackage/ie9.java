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
public final class ie9 {
    public static final ii6 k = new ii6("RemoteMediaClient", null);
    public final qmg c;
    public final qqf d;
    public final kw6 e;
    public psg f;
    public TaskCompletionSource g;
    public final CopyOnWriteArrayList h = new CopyOnWriteArrayList();
    public final CopyOnWriteArrayList i = new CopyOnWriteArrayList();
    public final ConcurrentHashMap j = new ConcurrentHashMap();
    public final Object a = new Object();
    public final od9 b = new od9(Looper.getMainLooper(), (byte) 3);

    static {
        String str = qmg.v;
    }

    public ie9(qmg qmgVar) {
        qqf qqfVar = new qqf(this);
        this.d = qqfVar;
        this.c = qmgVar;
        qmgVar.h = new w6b(this, (byte) 15);
        qmgVar.c = qqfVar;
        ?? obj = new Object();
        obj.m = DesugarCollections.synchronizedSet(new HashSet());
        obj.b = new ii6("MediaQueue", null);
        obj.c = this;
        obj.d = new ArrayList();
        obj.e = new SparseIntArray();
        obj.g = new ArrayList();
        obj.h = new ArrayDeque(20);
        obj.i = new od9(Looper.getMainLooper(), (byte) 3);
        obj.j = new bz3(obj, (byte) 3);
        p(new hoi(obj, (byte) 1));
        obj.f = new ioi(obj);
        obj.a = obj.e();
        obj.d();
        this.e = obj;
    }

    public static y4b t() {
        y4b y4bVar = new y4b(null, (byte) 1);
        y4bVar.a(new lqg(new Status(17, null, null, null), (byte) 0));
        return y4bVar;
    }

    public static final void x(drg drgVar) {
        try {
            drgVar.p();
        } catch (IllegalArgumentException e) {
            throw e;
        } catch (Throwable unused) {
            drgVar.a(new lqg(new Status(2100, null, null, null), (byte) 1));
        }
    }

    public final long a() {
        long o;
        synchronized (this.a) {
            z6i.e("Must be called from the main thread.");
            o = this.c.o();
        }
        return o;
    }

    public final int b() {
        int i;
        synchronized (this.a) {
            z6i.e("Must be called from the main thread.");
            y37 e = e();
            if (e != null) {
                i = e.f;
            } else {
                i = 0;
            }
        }
        return i;
    }

    public final vx6 c() {
        z6i.e("Must be called from the main thread.");
        y37 e = e();
        if (e == null) {
            return null;
        }
        Integer num = (Integer) e.R.get(e.x);
        if (num == null) {
            return null;
        }
        return (vx6) e.K.get(num.intValue());
    }

    public final MediaInfo d() {
        MediaInfo mediaInfo;
        synchronized (this.a) {
            z6i.e("Must be called from the main thread.");
            y37 y37Var = this.c.f;
            if (y37Var == null) {
                mediaInfo = null;
            } else {
                mediaInfo = y37Var.a;
            }
        }
        return mediaInfo;
    }

    public final y37 e() {
        y37 y37Var;
        synchronized (this.a) {
            z6i.e("Must be called from the main thread.");
            y37Var = this.c.f;
        }
        return y37Var;
    }

    public final int f() {
        int i;
        synchronized (this.a) {
            z6i.e("Must be called from the main thread.");
            y37 e = e();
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
            z6i.e("Must be called from the main thread.");
            y37 y37Var = this.c.f;
            if (y37Var == null) {
                mediaInfo = null;
            } else {
                mediaInfo = y37Var.a;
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
        z6i.e("Must be called from the main thread.");
        if (!i()) {
            z6i.e("Must be called from the main thread.");
            y37 e = e();
            if ((e == null || e.e != 5) && !m() && !l() && !k()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final boolean i() {
        z6i.e("Must be called from the main thread.");
        y37 e = e();
        if (e != null && e.e == 4) {
            return true;
        }
        return false;
    }

    public final boolean j() {
        z6i.e("Must be called from the main thread.");
        MediaInfo d = d();
        if (d != null && d.b == 2) {
            return true;
        }
        return false;
    }

    public final boolean k() {
        z6i.e("Must be called from the main thread.");
        y37 e = e();
        if (e != null && e.x != 0) {
            return true;
        }
        return false;
    }

    public final boolean l() {
        z6i.e("Must be called from the main thread.");
        y37 e = e();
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
        z6i.e("Must be called from the main thread.");
        y37 e = e();
        if (e != null && e.e == 2) {
            return true;
        }
        return false;
    }

    public final boolean n() {
        z6i.e("Must be called from the main thread.");
        y37 e = e();
        if (e != null && e.L) {
            return true;
        }
        return false;
    }

    public final void o(String str) {
        char c;
        int i;
        int i2;
        y37 y37Var;
        int[] j;
        qmg qmgVar = this.c;
        mng mngVar = qmgVar.o;
        mng mngVar2 = qmgVar.n;
        mng mngVar3 = qmgVar.j;
        List<mng> list = qmgVar.d;
        ii6 ii6Var = qmgVar.a;
        ii6Var.b("message received: %s", str);
        String str2 = ii6Var.a;
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString("type");
            long optLong = jSONObject.optLong("requestId", -1L);
            c = 1;
            try {
                switch (string.hashCode()) {
                    case -1830647528:
                        if (string.equals("LOAD_CANCELLED")) {
                            mngVar3.b(optLong, 2101, qmg.c(jSONObject));
                            return;
                        }
                        return;
                    case -1790231854:
                        if (string.equals("QUEUE_ITEMS")) {
                            qmgVar.s.b(optLong, 0, null);
                            qmgVar.e("QUEUE_ITEMS", jSONObject);
                            if (qmgVar.h != null) {
                                JSONArray jSONArray = jSONObject.getJSONArray("items");
                                vx6[] vx6VarArr = new vx6[jSONArray.length()];
                                for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                                    vx6VarArr[i3] = new bn3(jSONArray.getJSONObject(i3)).h();
                                }
                                Iterator it = ((ie9) qmgVar.h.b).i.iterator();
                                while (it.hasNext()) {
                                    ((he9) it.next()).k(vx6VarArr);
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    case -1125000185:
                        if (string.equals("INVALID_REQUEST")) {
                            Log.w(str2, ii6Var.d("received unexpected error: Invalid Request.", new Object[0]));
                            for (mng mngVar4 : list) {
                                mngVar4.b(optLong, 2001, qmg.c(jSONObject));
                            }
                            return;
                        }
                        return;
                    case -262628938:
                        if (string.equals("LOAD_FAILED")) {
                            mngVar3.b(optLong, 2100, qmg.c(jSONObject));
                            return;
                        }
                        return;
                    case 66247144:
                        if (string.equals("ERROR")) {
                            for (mng mngVar5 : list) {
                                mngVar5.b(optLong, 2100, qmg.c(jSONObject));
                            }
                            if (qmgVar.h != null) {
                                MediaError b = MediaError.b(jSONObject);
                                Iterator it2 = ((ie9) qmgVar.h.b).i.iterator();
                                while (it2.hasNext()) {
                                    ((he9) it2.next()).b(b);
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    case 154411710:
                        if (string.equals("QUEUE_CHANGE")) {
                            qmgVar.t.b(optLong, 0, null);
                            qmgVar.e("QUEUE_CHANGE", jSONObject);
                            if (qmgVar.h != null) {
                                String string2 = jSONObject.getString("changeType");
                                int[] j2 = qmg.j(jSONObject.getJSONArray("itemIds"));
                                int optInt = jSONObject.optInt("insertBefore", 0);
                                if (j2 != null) {
                                    switch (string2.hashCode()) {
                                        case -2130463047:
                                            if (string2.equals("INSERT")) {
                                                Iterator it3 = ((ie9) qmgVar.h.b).i.iterator();
                                                while (it3.hasNext()) {
                                                    ((he9) it3.next()).j(j2, optInt);
                                                }
                                                return;
                                            }
                                            return;
                                        case -1881281404:
                                            if (string2.equals("REMOVE")) {
                                                Iterator it4 = ((ie9) qmgVar.h.b).i.iterator();
                                                while (it4.hasNext()) {
                                                    ((he9) it4.next()).l(j2);
                                                }
                                                return;
                                            }
                                            return;
                                        case -1785516855:
                                            if (string2.equals("UPDATE")) {
                                                int[] j3 = qmg.j(jSONObject.getJSONArray("itemIds"));
                                                z6i.i(j3, "A list of item IDs is expected in a QUEUE UPDATE message.");
                                                JSONArray optJSONArray = jSONObject.optJSONArray("reorderItemIds");
                                                if (optJSONArray != null) {
                                                    ArrayList c2 = se1.c(j3);
                                                    int optInt2 = jSONObject.optInt("insertBefore", 0);
                                                    int[] j4 = qmg.j(optJSONArray);
                                                    z6i.h(j4);
                                                    ArrayList c3 = se1.c(j4);
                                                    Iterator it5 = ((ie9) qmgVar.h.b).i.iterator();
                                                    while (it5.hasNext()) {
                                                        ((he9) it5.next()).m(c2, c3, optInt2);
                                                    }
                                                    return;
                                                }
                                                Iterator it6 = ((ie9) qmgVar.h.b).i.iterator();
                                                while (it6.hasNext()) {
                                                    ((he9) it6.next()).i(j3);
                                                }
                                                return;
                                            }
                                            return;
                                        case 1122976047:
                                            if (string2.equals("ITEMS_CHANGE")) {
                                                Iterator it7 = ((ie9) qmgVar.h.b).i.iterator();
                                                while (it7.hasNext()) {
                                                    ((he9) it7.next()).n(j2);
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
                            Log.w(str2, ii6Var.d("received unexpected error: Invalid Player State.", new Object[0]));
                            for (mng mngVar6 : list) {
                                mngVar6.b(optLong, 2100, qmg.c(jSONObject));
                            }
                            return;
                        }
                        return;
                    case 823510221:
                        if (string.equals("MEDIA_STATUS")) {
                            JSONArray jSONArray2 = jSONObject.getJSONArray("status");
                            if (jSONArray2.length() > 0) {
                                JSONObject jSONObject2 = jSONArray2.getJSONObject(0);
                                boolean c4 = mngVar3.c(optLong);
                                if ((mngVar2.d() && !mngVar2.c(optLong)) || (mngVar.d() && !mngVar.c(optLong))) {
                                    i = 1;
                                } else {
                                    i = 0;
                                }
                                if (!c4 && (y37Var = qmgVar.f) != null) {
                                    i2 = y37Var.b(jSONObject2, i);
                                } else {
                                    y37 y37Var2 = new y37(null, 0L, 0, 0.0d, 0, 0, 0L, 0L, 0.0d, false, null, 0, 0, null, 0, null, false, null, null, null, null);
                                    y37Var2.b(jSONObject2, 0);
                                    qmgVar.f = y37Var2;
                                    qmgVar.e = SystemClock.elapsedRealtime();
                                    i2 = 127;
                                }
                                if ((i2 & 1) != 0) {
                                    qmgVar.e = SystemClock.elapsedRealtime();
                                    qmgVar.i = -1;
                                    qmgVar.i();
                                }
                                if ((i2 & 2) != 0) {
                                    qmgVar.e = SystemClock.elapsedRealtime();
                                    qmgVar.i();
                                }
                                if ((i2 & 128) != 0) {
                                    qmgVar.e = SystemClock.elapsedRealtime();
                                }
                                if ((i2 & 4) != 0) {
                                    qmgVar.f();
                                }
                                if ((i2 & 8) != 0) {
                                    qmgVar.h();
                                }
                                if ((i2 & 16) != 0) {
                                    qmgVar.g();
                                }
                                if ((i2 & 32) != 0) {
                                    qmgVar.e = SystemClock.elapsedRealtime();
                                    w6b w6bVar = qmgVar.h;
                                    if (w6bVar != null) {
                                        ie9 ie9Var = (ie9) w6bVar.b;
                                        Iterator it8 = ie9Var.h.iterator();
                                        if (!it8.hasNext()) {
                                            Iterator it9 = ie9Var.i.iterator();
                                            while (it9.hasNext()) {
                                                ((he9) it9.next()).a();
                                            }
                                        } else {
                                            throw zo6.l(it8);
                                        }
                                    }
                                }
                                if ((i2 & 64) != 0) {
                                    qmgVar.e = SystemClock.elapsedRealtime();
                                    qmgVar.i();
                                }
                            } else {
                                qmgVar.f = null;
                                qmgVar.i();
                                qmgVar.f();
                                qmgVar.h();
                                qmgVar.g();
                            }
                            for (mng mngVar7 : list) {
                                mngVar7.b(optLong, 0, null);
                            }
                            return;
                        }
                        return;
                    case 2107149050:
                        if (string.equals("QUEUE_ITEM_IDS")) {
                            qmgVar.r.b(optLong, 0, null);
                            qmgVar.e("QUEUE_ITEM_IDS", jSONObject);
                            if (qmgVar.h != null && (j = qmg.j(jSONObject.getJSONArray("itemIds"))) != null) {
                                Iterator it10 = ((ie9) qmgVar.h.b).i.iterator();
                                while (it10.hasNext()) {
                                    ((he9) it10.next()).i(j);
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
                Log.w(str2, ii6Var.d("Message is malformed (%s); ignoring: %s", objArr));
            }
        } catch (JSONException e2) {
            e = e2;
            c = 1;
        }
    }

    public final void p(he9 he9Var) {
        z6i.e("Must be called from the main thread.");
        if (he9Var != null) {
            this.i.add(he9Var);
        }
    }

    public final BasePendingResult q(g07 g07Var) {
        z6i.e("Must be called from the main thread.");
        if (!w()) {
            return t();
        }
        gng gngVar = new gng(this, g07Var, (byte) 2);
        x(gngVar);
        return gngVar;
    }

    public final void r() {
        z6i.e("Must be called from the main thread.");
        int f = f();
        if (f != 4 && f != 2) {
            z6i.e("Must be called from the main thread.");
            if (!w()) {
                t();
                return;
            } else {
                x(new sjg(this, (byte) 6));
                return;
            }
        }
        z6i.e("Must be called from the main thread.");
        if (!w()) {
            t();
        } else {
            x(new sjg(this, (byte) 5));
        }
    }

    public final int s() {
        vx6 c;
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
        psg psgVar = this.f;
        if (psgVar == null) {
            return;
        }
        z6i.e("Must be called from the main thread.");
        String str = this.c.b;
        se1.b(str);
        synchronized (psgVar.D) {
            psgVar.D.put(str, this);
        }
        wqe b = xqe.b();
        b.a = new ppg(psgVar, str, this);
        b.d = (char) 8413;
        psgVar.e(1, b.a());
        z6i.e("Must be called from the main thread.");
        if (!w()) {
            t();
        } else {
            x(new sjg(this, (byte) 0));
        }
    }

    public final void v(psg psgVar) {
        ie9 ie9Var;
        psg psgVar2 = this.f;
        if (psgVar2 != psgVar) {
            if (psgVar2 != null) {
                this.c.m();
                this.e.c();
                z6i.e("Must be called from the main thread.");
                String str = this.c.b;
                if (!TextUtils.isEmpty(str)) {
                    synchronized (psgVar2.D) {
                        ie9Var = (ie9) psgVar2.D.remove(str);
                    }
                    wqe b = xqe.b();
                    b.a = new ppg(psgVar2, ie9Var, str);
                    b.d = (char) 8414;
                    psgVar2.e(1, b.a());
                    this.d.b = null;
                    this.b.removeCallbacksAndMessages(null);
                } else {
                    qf6.j("Channel namespace cannot be null or empty");
                    return;
                }
            }
            this.f = psgVar;
            if (psgVar != null) {
                this.d.b = psgVar;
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

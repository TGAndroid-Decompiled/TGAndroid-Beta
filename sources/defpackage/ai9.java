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
public final class ai9 {
    public static final el6 k = new el6("RemoteMediaClient", null);
    public final hbg c;
    public final y7g d;
    public final az6 e;
    public ghg f;
    public TaskCompletionSource g;
    public final CopyOnWriteArrayList h = new CopyOnWriteArrayList();
    public final CopyOnWriteArrayList i = new CopyOnWriteArrayList();
    public final ConcurrentHashMap j = new ConcurrentHashMap();
    public final Object a = new Object();
    public final gh9 b = new gh9(Looper.getMainLooper(), (byte) 3);

    static {
        String str = hbg.v;
    }

    public ai9(hbg hbgVar) {
        y7g y7gVar = new y7g(this);
        this.d = y7gVar;
        this.c = hbgVar;
        hbgVar.h = new vrf(this, (byte) 7);
        hbgVar.c = y7gVar;
        ?? obj = new Object();
        obj.m = DesugarCollections.synchronizedSet(new HashSet());
        obj.b = new el6("MediaQueue", null);
        obj.c = this;
        obj.d = new ArrayList();
        obj.e = new SparseIntArray();
        obj.g = new ArrayList();
        obj.h = new ArrayDeque(20);
        obj.i = new gh9(Looper.getMainLooper(), (byte) 3);
        obj.j = new r04(obj, (byte) 4);
        p(new cdi(obj, (byte) 1));
        obj.f = new ddi(obj);
        obj.a = obj.e();
        obj.d();
        this.e = obj;
    }

    public static fab t() {
        fab fabVar = new fab(null, (byte) 1);
        fabVar.a(new bfg(new Status(17, null, null, null), (byte) 0));
        return fabVar;
    }

    public static final void x(sfg sfgVar) {
        try {
            sfgVar.p();
        } catch (IllegalArgumentException e) {
            throw e;
        } catch (Throwable unused) {
            sfgVar.a(new bfg(new Status(2100, null, null, null), (byte) 1));
        }
    }

    public final long a() {
        long o;
        synchronized (this.a) {
            dvh.e("Must be called from the main thread.");
            o = this.c.o();
        }
        return o;
    }

    public final int b() {
        int i;
        synchronized (this.a) {
            dvh.e("Must be called from the main thread.");
            o67 e = e();
            if (e != null) {
                i = e.f;
            } else {
                i = 0;
            }
        }
        return i;
    }

    public final l07 c() {
        dvh.e("Must be called from the main thread.");
        o67 e = e();
        if (e == null) {
            return null;
        }
        Integer num = (Integer) e.R.get(e.x);
        if (num == null) {
            return null;
        }
        return (l07) e.K.get(num.intValue());
    }

    public final MediaInfo d() {
        MediaInfo mediaInfo;
        synchronized (this.a) {
            dvh.e("Must be called from the main thread.");
            o67 o67Var = this.c.f;
            if (o67Var == null) {
                mediaInfo = null;
            } else {
                mediaInfo = o67Var.a;
            }
        }
        return mediaInfo;
    }

    public final o67 e() {
        o67 o67Var;
        synchronized (this.a) {
            dvh.e("Must be called from the main thread.");
            o67Var = this.c.f;
        }
        return o67Var;
    }

    public final int f() {
        int i;
        synchronized (this.a) {
            dvh.e("Must be called from the main thread.");
            o67 e = e();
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
            dvh.e("Must be called from the main thread.");
            o67 o67Var = this.c.f;
            if (o67Var == null) {
                mediaInfo = null;
            } else {
                mediaInfo = o67Var.a;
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
        dvh.e("Must be called from the main thread.");
        if (!i()) {
            dvh.e("Must be called from the main thread.");
            o67 e = e();
            if ((e == null || e.e != 5) && !m() && !l() && !k()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final boolean i() {
        dvh.e("Must be called from the main thread.");
        o67 e = e();
        if (e != null && e.e == 4) {
            return true;
        }
        return false;
    }

    public final boolean j() {
        dvh.e("Must be called from the main thread.");
        MediaInfo d = d();
        if (d != null && d.b == 2) {
            return true;
        }
        return false;
    }

    public final boolean k() {
        dvh.e("Must be called from the main thread.");
        o67 e = e();
        if (e != null && e.x != 0) {
            return true;
        }
        return false;
    }

    public final boolean l() {
        dvh.e("Must be called from the main thread.");
        o67 e = e();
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
        dvh.e("Must be called from the main thread.");
        o67 e = e();
        if (e != null && e.e == 2) {
            return true;
        }
        return false;
    }

    public final boolean n() {
        dvh.e("Must be called from the main thread.");
        o67 e = e();
        if (e != null && e.L) {
            return true;
        }
        return false;
    }

    public final void o(String str) {
        char c;
        int i;
        int i2;
        o67 o67Var;
        int[] j;
        hbg hbgVar = this.c;
        dcg dcgVar = hbgVar.o;
        dcg dcgVar2 = hbgVar.n;
        dcg dcgVar3 = hbgVar.j;
        List<dcg> list = hbgVar.d;
        el6 el6Var = hbgVar.a;
        el6Var.b("message received: %s", str);
        String str2 = el6Var.a;
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString("type");
            long optLong = jSONObject.optLong("requestId", -1L);
            c = 1;
            try {
                switch (string.hashCode()) {
                    case -1830647528:
                        if (string.equals("LOAD_CANCELLED")) {
                            dcgVar3.b(optLong, 2101, hbg.c(jSONObject));
                            return;
                        }
                        return;
                    case -1790231854:
                        if (string.equals("QUEUE_ITEMS")) {
                            hbgVar.s.b(optLong, 0, null);
                            hbgVar.e("QUEUE_ITEMS", jSONObject);
                            if (hbgVar.h != null) {
                                JSONArray jSONArray = jSONObject.getJSONArray("items");
                                l07[] l07VarArr = new l07[jSONArray.length()];
                                for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                                    l07VarArr[i3] = new bf3(jSONArray.getJSONObject(i3)).n();
                                }
                                Iterator it = ((ai9) hbgVar.h.b).i.iterator();
                                while (it.hasNext()) {
                                    ((zh9) it.next()).k(l07VarArr);
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    case -1125000185:
                        if (string.equals("INVALID_REQUEST")) {
                            Log.w(str2, el6Var.d("received unexpected error: Invalid Request.", new Object[0]));
                            for (dcg dcgVar4 : list) {
                                dcgVar4.b(optLong, 2001, hbg.c(jSONObject));
                            }
                            return;
                        }
                        return;
                    case -262628938:
                        if (string.equals("LOAD_FAILED")) {
                            dcgVar3.b(optLong, 2100, hbg.c(jSONObject));
                            return;
                        }
                        return;
                    case 66247144:
                        if (string.equals("ERROR")) {
                            for (dcg dcgVar5 : list) {
                                dcgVar5.b(optLong, 2100, hbg.c(jSONObject));
                            }
                            if (hbgVar.h != null) {
                                MediaError b = MediaError.b(jSONObject);
                                Iterator it2 = ((ai9) hbgVar.h.b).i.iterator();
                                while (it2.hasNext()) {
                                    ((zh9) it2.next()).b(b);
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    case 154411710:
                        if (string.equals("QUEUE_CHANGE")) {
                            hbgVar.t.b(optLong, 0, null);
                            hbgVar.e("QUEUE_CHANGE", jSONObject);
                            if (hbgVar.h != null) {
                                String string2 = jSONObject.getString("changeType");
                                int[] j2 = hbg.j(jSONObject.getJSONArray("itemIds"));
                                int optInt = jSONObject.optInt("insertBefore", 0);
                                if (j2 != null) {
                                    switch (string2.hashCode()) {
                                        case -2130463047:
                                            if (string2.equals("INSERT")) {
                                                Iterator it3 = ((ai9) hbgVar.h.b).i.iterator();
                                                while (it3.hasNext()) {
                                                    ((zh9) it3.next()).j(j2, optInt);
                                                }
                                                return;
                                            }
                                            return;
                                        case -1881281404:
                                            if (string2.equals("REMOVE")) {
                                                Iterator it4 = ((ai9) hbgVar.h.b).i.iterator();
                                                while (it4.hasNext()) {
                                                    ((zh9) it4.next()).l(j2);
                                                }
                                                return;
                                            }
                                            return;
                                        case -1785516855:
                                            if (string2.equals("UPDATE")) {
                                                int[] j3 = hbg.j(jSONObject.getJSONArray("itemIds"));
                                                dvh.i(j3, "A list of item IDs is expected in a QUEUE UPDATE message.");
                                                JSONArray optJSONArray = jSONObject.optJSONArray("reorderItemIds");
                                                if (optJSONArray != null) {
                                                    ArrayList c2 = gf1.c(j3);
                                                    int optInt2 = jSONObject.optInt("insertBefore", 0);
                                                    int[] j4 = hbg.j(optJSONArray);
                                                    dvh.h(j4);
                                                    ArrayList c3 = gf1.c(j4);
                                                    Iterator it5 = ((ai9) hbgVar.h.b).i.iterator();
                                                    while (it5.hasNext()) {
                                                        ((zh9) it5.next()).m(c2, c3, optInt2);
                                                    }
                                                    return;
                                                }
                                                Iterator it6 = ((ai9) hbgVar.h.b).i.iterator();
                                                while (it6.hasNext()) {
                                                    ((zh9) it6.next()).i(j3);
                                                }
                                                return;
                                            }
                                            return;
                                        case 1122976047:
                                            if (string2.equals("ITEMS_CHANGE")) {
                                                Iterator it7 = ((ai9) hbgVar.h.b).i.iterator();
                                                while (it7.hasNext()) {
                                                    ((zh9) it7.next()).n(j2);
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
                            Log.w(str2, el6Var.d("received unexpected error: Invalid Player State.", new Object[0]));
                            for (dcg dcgVar6 : list) {
                                dcgVar6.b(optLong, 2100, hbg.c(jSONObject));
                            }
                            return;
                        }
                        return;
                    case 823510221:
                        if (string.equals("MEDIA_STATUS")) {
                            JSONArray jSONArray2 = jSONObject.getJSONArray("status");
                            if (jSONArray2.length() > 0) {
                                JSONObject jSONObject2 = jSONArray2.getJSONObject(0);
                                boolean c4 = dcgVar3.c(optLong);
                                if ((dcgVar2.d() && !dcgVar2.c(optLong)) || (dcgVar.d() && !dcgVar.c(optLong))) {
                                    i = 1;
                                } else {
                                    i = 0;
                                }
                                if (!c4 && (o67Var = hbgVar.f) != null) {
                                    i2 = o67Var.b(jSONObject2, i);
                                } else {
                                    o67 o67Var2 = new o67(null, 0L, 0, 0.0d, 0, 0, 0L, 0L, 0.0d, false, null, 0, 0, null, 0, null, false, null, null, null, null);
                                    o67Var2.b(jSONObject2, 0);
                                    hbgVar.f = o67Var2;
                                    hbgVar.e = SystemClock.elapsedRealtime();
                                    i2 = 127;
                                }
                                if ((i2 & 1) != 0) {
                                    hbgVar.e = SystemClock.elapsedRealtime();
                                    hbgVar.i = -1;
                                    hbgVar.i();
                                }
                                if ((i2 & 2) != 0) {
                                    hbgVar.e = SystemClock.elapsedRealtime();
                                    hbgVar.i();
                                }
                                if ((i2 & 128) != 0) {
                                    hbgVar.e = SystemClock.elapsedRealtime();
                                }
                                if ((i2 & 4) != 0) {
                                    hbgVar.f();
                                }
                                if ((i2 & 8) != 0) {
                                    hbgVar.h();
                                }
                                if ((i2 & 16) != 0) {
                                    hbgVar.g();
                                }
                                if ((i2 & 32) != 0) {
                                    hbgVar.e = SystemClock.elapsedRealtime();
                                    vrf vrfVar = hbgVar.h;
                                    if (vrfVar != null) {
                                        ai9 ai9Var = (ai9) vrfVar.b;
                                        Iterator it8 = ai9Var.h.iterator();
                                        if (!it8.hasNext()) {
                                            Iterator it9 = ai9Var.i.iterator();
                                            while (it9.hasNext()) {
                                                ((zh9) it9.next()).a();
                                            }
                                        } else {
                                            throw ss6.l(it8);
                                        }
                                    }
                                }
                                if ((i2 & 64) != 0) {
                                    hbgVar.e = SystemClock.elapsedRealtime();
                                    hbgVar.i();
                                }
                            } else {
                                hbgVar.f = null;
                                hbgVar.i();
                                hbgVar.f();
                                hbgVar.h();
                                hbgVar.g();
                            }
                            for (dcg dcgVar7 : list) {
                                dcgVar7.b(optLong, 0, null);
                            }
                            return;
                        }
                        return;
                    case 2107149050:
                        if (string.equals("QUEUE_ITEM_IDS")) {
                            hbgVar.r.b(optLong, 0, null);
                            hbgVar.e("QUEUE_ITEM_IDS", jSONObject);
                            if (hbgVar.h != null && (j = hbg.j(jSONObject.getJSONArray("itemIds"))) != null) {
                                Iterator it10 = ((ai9) hbgVar.h.b).i.iterator();
                                while (it10.hasNext()) {
                                    ((zh9) it10.next()).i(j);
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
                Log.w(str2, el6Var.d("Message is malformed (%s); ignoring: %s", objArr));
            }
        } catch (JSONException e2) {
            e = e2;
            c = 1;
        }
    }

    public final void p(zh9 zh9Var) {
        dvh.e("Must be called from the main thread.");
        if (zh9Var != null) {
            this.i.add(zh9Var);
        }
    }

    public final BasePendingResult q(x27 x27Var) {
        dvh.e("Must be called from the main thread.");
        if (!w()) {
            return t();
        }
        xbg xbgVar = new xbg(this, x27Var, (byte) 2);
        x(xbgVar);
        return xbgVar;
    }

    public final void r() {
        dvh.e("Must be called from the main thread.");
        int f = f();
        if (f != 4 && f != 2) {
            dvh.e("Must be called from the main thread.");
            if (!w()) {
                t();
                return;
            } else {
                x(new j8g(this, (byte) 6));
                return;
            }
        }
        dvh.e("Must be called from the main thread.");
        if (!w()) {
            t();
        } else {
            x(new j8g(this, (byte) 5));
        }
    }

    public final int s() {
        l07 c;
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
        ghg ghgVar = this.f;
        if (ghgVar == null) {
            return;
        }
        dvh.e("Must be called from the main thread.");
        String str = this.c.b;
        gf1.b(str);
        synchronized (ghgVar.D) {
            ghgVar.D.put(str, this);
        }
        xee b = yee.b();
        b.a = new geg(ghgVar, str, this);
        b.d = (char) 8413;
        ghgVar.e(1, b.a());
        dvh.e("Must be called from the main thread.");
        if (!w()) {
            t();
        } else {
            x(new j8g(this, (byte) 0));
        }
    }

    public final void v(ghg ghgVar) {
        ai9 ai9Var;
        ghg ghgVar2 = this.f;
        if (ghgVar2 != ghgVar) {
            if (ghgVar2 != null) {
                this.c.m();
                this.e.c();
                dvh.e("Must be called from the main thread.");
                String str = this.c.b;
                if (!TextUtils.isEmpty(str)) {
                    synchronized (ghgVar2.D) {
                        ai9Var = (ai9) ghgVar2.D.remove(str);
                    }
                    xee b = yee.b();
                    b.a = new geg(ghgVar2, ai9Var, str);
                    b.d = (char) 8414;
                    ghgVar2.e(1, b.a());
                    this.d.b = null;
                    this.b.removeCallbacksAndMessages(null);
                } else {
                    ji6.l("Channel namespace cannot be null or empty");
                    return;
                }
            }
            this.f = ghgVar;
            if (ghgVar != null) {
                this.d.b = ghgVar;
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

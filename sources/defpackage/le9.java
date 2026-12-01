package defpackage;

import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.MediaError;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
public final class le9 {
    public static final oh6 k = new oh6("RemoteMediaClient", null);
    public final gjd c;
    public final ds9 d;
    public final fx6 e;
    public hpd f;
    public TaskCompletionSource g;
    public final CopyOnWriteArrayList h = new CopyOnWriteArrayList();
    public final CopyOnWriteArrayList i = new CopyOnWriteArrayList();
    public final ConcurrentHashMap j = new ConcurrentHashMap();
    public final Object a = new Object();
    public final rd9 b = new rd9(Looper.getMainLooper(), (byte) 3);

    static {
        String str = gjd.v;
    }

    public le9(gjd gjdVar) {
        ds9 ds9Var = new ds9(this);
        this.d = ds9Var;
        this.c = gjdVar;
        gjdVar.h = new xb9(this, (byte) 27);
        gjdVar.c = ds9Var;
        this.e = new fx6(this);
    }

    public static a7b t() {
        a7b a7bVar = new a7b(null, (byte) 1);
        a7bVar.a(new end(new Status(17, null, null, null), (byte) 0));
        return a7bVar;
    }

    public static final void x(vnd vndVar) {
        try {
            vndVar.p();
        } catch (IllegalArgumentException e) {
            throw e;
        } catch (Throwable unused) {
            vndVar.a(new end(new Status(2100, null, null, null), (byte) 1));
        }
    }

    public final long a() {
        long o;
        synchronized (this.a) {
            t1f.e("Must be called from the main thread.");
            o = this.c.o();
        }
        return o;
    }

    public final int b() {
        int i;
        synchronized (this.a) {
            t1f.e("Must be called from the main thread.");
            m37 e = e();
            if (e != null) {
                i = e.f;
            } else {
                i = 0;
            }
        }
        return i;
    }

    public final ix6 c() {
        t1f.e("Must be called from the main thread.");
        m37 e = e();
        if (e == null) {
            return null;
        }
        Integer num = (Integer) e.O.get(e.x);
        if (num == null) {
            return null;
        }
        return (ix6) e.H.get(num.intValue());
    }

    public final MediaInfo d() {
        MediaInfo mediaInfo;
        synchronized (this.a) {
            t1f.e("Must be called from the main thread.");
            m37 m37Var = this.c.f;
            if (m37Var == null) {
                mediaInfo = null;
            } else {
                mediaInfo = m37Var.a;
            }
        }
        return mediaInfo;
    }

    public final m37 e() {
        m37 m37Var;
        synchronized (this.a) {
            t1f.e("Must be called from the main thread.");
            m37Var = this.c.f;
        }
        return m37Var;
    }

    public final int f() {
        int i;
        synchronized (this.a) {
            t1f.e("Must be called from the main thread.");
            m37 e = e();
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
            t1f.e("Must be called from the main thread.");
            m37 m37Var = this.c.f;
            if (m37Var == null) {
                mediaInfo = null;
            } else {
                mediaInfo = m37Var.a;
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
        t1f.e("Must be called from the main thread.");
        if (!i()) {
            t1f.e("Must be called from the main thread.");
            m37 e = e();
            if ((e == null || e.e != 5) && !m() && !l() && !k()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final boolean i() {
        t1f.e("Must be called from the main thread.");
        m37 e = e();
        if (e != null && e.e == 4) {
            return true;
        }
        return false;
    }

    public final boolean j() {
        t1f.e("Must be called from the main thread.");
        MediaInfo d = d();
        if (d != null && d.b == 2) {
            return true;
        }
        return false;
    }

    public final boolean k() {
        t1f.e("Must be called from the main thread.");
        m37 e = e();
        if (e != null && e.x != 0) {
            return true;
        }
        return false;
    }

    public final boolean l() {
        t1f.e("Must be called from the main thread.");
        m37 e = e();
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
        t1f.e("Must be called from the main thread.");
        m37 e = e();
        if (e != null && e.e == 2) {
            return true;
        }
        return false;
    }

    public final boolean n() {
        t1f.e("Must be called from the main thread.");
        m37 e = e();
        if (e != null && e.I) {
            return true;
        }
        return false;
    }

    public final void o(String str) {
        char c;
        int i;
        int i2;
        m37 m37Var;
        int[] j;
        gjd gjdVar = this.c;
        ckd ckdVar = gjdVar.o;
        ckd ckdVar2 = gjdVar.n;
        ckd ckdVar3 = gjdVar.j;
        List<ckd> list = gjdVar.d;
        oh6 oh6Var = gjdVar.a;
        oh6Var.b("message received: %s", str);
        String str2 = oh6Var.a;
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString("type");
            long optLong = jSONObject.optLong("requestId", -1L);
            c = 1;
            try {
                switch (string.hashCode()) {
                    case -1830647528:
                        if (string.equals("LOAD_CANCELLED")) {
                            ckdVar3.b(optLong, 2101, gjd.c(jSONObject));
                            return;
                        }
                        return;
                    case -1790231854:
                        if (string.equals("QUEUE_ITEMS")) {
                            gjdVar.s.b(optLong, 0, null);
                            gjdVar.e("QUEUE_ITEMS", jSONObject);
                            if (gjdVar.h != null) {
                                JSONArray jSONArray = jSONObject.getJSONArray("items");
                                ix6[] ix6VarArr = new ix6[jSONArray.length()];
                                for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                                    ix6VarArr[i3] = new th4(jSONArray.getJSONObject(i3)).c();
                                }
                                Iterator it = ((le9) gjdVar.h.b).i.iterator();
                                while (it.hasNext()) {
                                    ((ke9) it.next()).k(ix6VarArr);
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    case -1125000185:
                        if (string.equals("INVALID_REQUEST")) {
                            Log.w(str2, oh6Var.d("received unexpected error: Invalid Request.", new Object[0]));
                            for (ckd ckdVar4 : list) {
                                ckdVar4.b(optLong, 2001, gjd.c(jSONObject));
                            }
                            return;
                        }
                        return;
                    case -262628938:
                        if (string.equals("LOAD_FAILED")) {
                            ckdVar3.b(optLong, 2100, gjd.c(jSONObject));
                            return;
                        }
                        return;
                    case 66247144:
                        if (string.equals("ERROR")) {
                            for (ckd ckdVar5 : list) {
                                ckdVar5.b(optLong, 2100, gjd.c(jSONObject));
                            }
                            if (gjdVar.h != null) {
                                MediaError b = MediaError.b(jSONObject);
                                Iterator it2 = ((le9) gjdVar.h.b).i.iterator();
                                while (it2.hasNext()) {
                                    ((ke9) it2.next()).b(b);
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    case 154411710:
                        if (string.equals("QUEUE_CHANGE")) {
                            gjdVar.t.b(optLong, 0, null);
                            gjdVar.e("QUEUE_CHANGE", jSONObject);
                            if (gjdVar.h != null) {
                                String string2 = jSONObject.getString("changeType");
                                int[] j2 = gjd.j(jSONObject.getJSONArray("itemIds"));
                                int optInt = jSONObject.optInt("insertBefore", 0);
                                if (j2 != null) {
                                    switch (string2.hashCode()) {
                                        case -2130463047:
                                            if (string2.equals("INSERT")) {
                                                Iterator it3 = ((le9) gjdVar.h.b).i.iterator();
                                                while (it3.hasNext()) {
                                                    ((ke9) it3.next()).j(j2, optInt);
                                                }
                                                return;
                                            }
                                            return;
                                        case -1881281404:
                                            if (string2.equals("REMOVE")) {
                                                Iterator it4 = ((le9) gjdVar.h.b).i.iterator();
                                                while (it4.hasNext()) {
                                                    ((ke9) it4.next()).l(j2);
                                                }
                                                return;
                                            }
                                            return;
                                        case -1785516855:
                                            if (string2.equals("UPDATE")) {
                                                int[] j3 = gjd.j(jSONObject.getJSONArray("itemIds"));
                                                t1f.i(j3, "A list of item IDs is expected in a QUEUE UPDATE message.");
                                                JSONArray optJSONArray = jSONObject.optJSONArray("reorderItemIds");
                                                if (optJSONArray != null) {
                                                    ArrayList c2 = ee1.c(j3);
                                                    int optInt2 = jSONObject.optInt("insertBefore", 0);
                                                    int[] j4 = gjd.j(optJSONArray);
                                                    t1f.h(j4);
                                                    ArrayList c3 = ee1.c(j4);
                                                    Iterator it5 = ((le9) gjdVar.h.b).i.iterator();
                                                    while (it5.hasNext()) {
                                                        ((ke9) it5.next()).m(c2, c3, optInt2);
                                                    }
                                                    return;
                                                }
                                                Iterator it6 = ((le9) gjdVar.h.b).i.iterator();
                                                while (it6.hasNext()) {
                                                    ((ke9) it6.next()).i(j3);
                                                }
                                                return;
                                            }
                                            return;
                                        case 1122976047:
                                            if (string2.equals("ITEMS_CHANGE")) {
                                                Iterator it7 = ((le9) gjdVar.h.b).i.iterator();
                                                while (it7.hasNext()) {
                                                    ((ke9) it7.next()).n(j2);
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
                            Log.w(str2, oh6Var.d("received unexpected error: Invalid Player State.", new Object[0]));
                            for (ckd ckdVar6 : list) {
                                ckdVar6.b(optLong, 2100, gjd.c(jSONObject));
                            }
                            return;
                        }
                        return;
                    case 823510221:
                        if (string.equals("MEDIA_STATUS")) {
                            JSONArray jSONArray2 = jSONObject.getJSONArray("status");
                            if (jSONArray2.length() > 0) {
                                JSONObject jSONObject2 = jSONArray2.getJSONObject(0);
                                boolean c4 = ckdVar3.c(optLong);
                                if ((ckdVar2.d() && !ckdVar2.c(optLong)) || (ckdVar.d() && !ckdVar.c(optLong))) {
                                    i = 1;
                                } else {
                                    i = 0;
                                }
                                if (!c4 && (m37Var = gjdVar.f) != null) {
                                    i2 = m37Var.b(jSONObject2, i);
                                } else {
                                    m37 m37Var2 = new m37(null, 0L, 0, 0.0d, 0, 0, 0L, 0L, 0.0d, false, null, 0, 0, null, 0, null, false, null, null, null, null);
                                    m37Var2.b(jSONObject2, 0);
                                    gjdVar.f = m37Var2;
                                    gjdVar.e = SystemClock.elapsedRealtime();
                                    i2 = 127;
                                }
                                if ((i2 & 1) != 0) {
                                    gjdVar.e = SystemClock.elapsedRealtime();
                                    gjdVar.i = -1;
                                    gjdVar.i();
                                }
                                if ((i2 & 2) != 0) {
                                    gjdVar.e = SystemClock.elapsedRealtime();
                                    gjdVar.i();
                                }
                                if ((i2 & 128) != 0) {
                                    gjdVar.e = SystemClock.elapsedRealtime();
                                }
                                if ((i2 & 4) != 0) {
                                    gjdVar.f();
                                }
                                if ((i2 & 8) != 0) {
                                    gjdVar.h();
                                }
                                if ((i2 & 16) != 0) {
                                    gjdVar.g();
                                }
                                if ((i2 & 32) != 0) {
                                    gjdVar.e = SystemClock.elapsedRealtime();
                                    xb9 xb9Var = gjdVar.h;
                                    if (xb9Var != null) {
                                        le9 le9Var = (le9) xb9Var.b;
                                        Iterator it8 = le9Var.h.iterator();
                                        if (!it8.hasNext()) {
                                            Iterator it9 = le9Var.i.iterator();
                                            while (it9.hasNext()) {
                                                ((ke9) it9.next()).a();
                                            }
                                        } else {
                                            throw rw6.l(it8);
                                        }
                                    }
                                }
                                if ((i2 & 64) != 0) {
                                    gjdVar.e = SystemClock.elapsedRealtime();
                                    gjdVar.i();
                                }
                            } else {
                                gjdVar.f = null;
                                gjdVar.i();
                                gjdVar.f();
                                gjdVar.h();
                                gjdVar.g();
                            }
                            for (ckd ckdVar7 : list) {
                                ckdVar7.b(optLong, 0, null);
                            }
                            return;
                        }
                        return;
                    case 2107149050:
                        if (string.equals("QUEUE_ITEM_IDS")) {
                            gjdVar.r.b(optLong, 0, null);
                            gjdVar.e("QUEUE_ITEM_IDS", jSONObject);
                            if (gjdVar.h != null && (j = gjd.j(jSONObject.getJSONArray("itemIds"))) != null) {
                                Iterator it10 = ((le9) gjdVar.h.b).i.iterator();
                                while (it10.hasNext()) {
                                    ((ke9) it10.next()).i(j);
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
                Log.w(str2, oh6Var.d("Message is malformed (%s); ignoring: %s", objArr));
            }
        } catch (JSONException e2) {
            e = e2;
            c = 1;
        }
    }

    public final void p(ke9 ke9Var) {
        t1f.e("Must be called from the main thread.");
        if (ke9Var != null) {
            this.i.add(ke9Var);
        }
    }

    public final BasePendingResult q(vz6 vz6Var) {
        t1f.e("Must be called from the main thread.");
        if (!w()) {
            return t();
        }
        wjd wjdVar = new wjd(this, vz6Var, (byte) 2);
        x(wjdVar);
        return wjdVar;
    }

    public final void r() {
        t1f.e("Must be called from the main thread.");
        int f = f();
        if (f != 4 && f != 2) {
            t1f.e("Must be called from the main thread.");
            if (!w()) {
                t();
                return;
            } else {
                x(new fgd(this, (byte) 6));
                return;
            }
        }
        t1f.e("Must be called from the main thread.");
        if (!w()) {
            t();
        } else {
            x(new fgd(this, (byte) 5));
        }
    }

    public final int s() {
        ix6 c;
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
        hpd hpdVar = this.f;
        if (hpdVar == null) {
            return;
        }
        t1f.e("Must be called from the main thread.");
        String str = this.c.b;
        ee1.b(str);
        synchronized (hpdVar.D) {
            hpdVar.D.put(str, this);
        }
        wob b = xob.b();
        b.a = new gmd(hpdVar, str, this);
        b.d = (char) 8413;
        hpdVar.e(1, b.a());
        t1f.e("Must be called from the main thread.");
        if (!w()) {
            t();
        } else {
            x(new fgd(this, (byte) 0));
        }
    }

    public final void v(hpd hpdVar) {
        le9 le9Var;
        hpd hpdVar2 = this.f;
        if (hpdVar2 != hpdVar) {
            if (hpdVar2 != null) {
                this.c.m();
                this.e.b();
                t1f.e("Must be called from the main thread.");
                String str = this.c.b;
                if (!TextUtils.isEmpty(str)) {
                    synchronized (hpdVar2.D) {
                        le9Var = (le9) hpdVar2.D.remove(str);
                    }
                    wob b = xob.b();
                    b.a = new gmd(hpdVar2, le9Var, str);
                    b.d = (char) 8414;
                    hpdVar2.e(1, b.a());
                    this.d.b = null;
                    this.b.removeCallbacksAndMessages(null);
                } else {
                    te6.j("Channel namespace cannot be null or empty");
                    return;
                }
            }
            this.f = hpdVar;
            if (hpdVar != null) {
                this.d.b = hpdVar;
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

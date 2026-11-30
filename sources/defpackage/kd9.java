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
public final class kd9 {
    public static final rg6 k = new rg6("RemoteMediaClient", null);
    public final gid c;
    public final er9 d;
    public final iw6 e;
    public god f;
    public TaskCompletionSource g;
    public final CopyOnWriteArrayList h = new CopyOnWriteArrayList();
    public final CopyOnWriteArrayList i = new CopyOnWriteArrayList();
    public final ConcurrentHashMap j = new ConcurrentHashMap();
    public final Object a = new Object();
    public final qc9 b = new qc9(Looper.getMainLooper(), (byte) 3);

    static {
        String str = gid.v;
    }

    public kd9(gid gidVar) {
        er9 er9Var = new er9(this);
        this.d = er9Var;
        this.c = gidVar;
        gidVar.h = new eb9(this, (byte) 26);
        gidVar.c = er9Var;
        this.e = new iw6(this);
    }

    public static y5b t() {
        y5b y5bVar = new y5b(null, (byte) 1);
        y5bVar.a(new dmd(new Status(17, null, null, null), (byte) 0));
        return y5bVar;
    }

    public static final void x(umd umdVar) {
        try {
            umdVar.p();
        } catch (IllegalArgumentException e) {
            throw e;
        } catch (Throwable unused) {
            umdVar.a(new dmd(new Status(2100, null, null, null), (byte) 1));
        }
    }

    public final long a() {
        long o;
        synchronized (this.a) {
            r0f.e("Must be called from the main thread.");
            o = this.c.o();
        }
        return o;
    }

    public final int b() {
        int i;
        synchronized (this.a) {
            r0f.e("Must be called from the main thread.");
            o27 e = e();
            if (e != null) {
                i = e.f;
            } else {
                i = 0;
            }
        }
        return i;
    }

    public final lw6 c() {
        r0f.e("Must be called from the main thread.");
        o27 e = e();
        if (e == null) {
            return null;
        }
        Integer num = (Integer) e.O.get(e.x);
        if (num == null) {
            return null;
        }
        return (lw6) e.H.get(num.intValue());
    }

    public final MediaInfo d() {
        MediaInfo mediaInfo;
        synchronized (this.a) {
            r0f.e("Must be called from the main thread.");
            o27 o27Var = this.c.f;
            if (o27Var == null) {
                mediaInfo = null;
            } else {
                mediaInfo = o27Var.a;
            }
        }
        return mediaInfo;
    }

    public final o27 e() {
        o27 o27Var;
        synchronized (this.a) {
            r0f.e("Must be called from the main thread.");
            o27Var = this.c.f;
        }
        return o27Var;
    }

    public final int f() {
        int i;
        synchronized (this.a) {
            r0f.e("Must be called from the main thread.");
            o27 e = e();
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
            r0f.e("Must be called from the main thread.");
            o27 o27Var = this.c.f;
            if (o27Var == null) {
                mediaInfo = null;
            } else {
                mediaInfo = o27Var.a;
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
        r0f.e("Must be called from the main thread.");
        if (!i()) {
            r0f.e("Must be called from the main thread.");
            o27 e = e();
            if ((e == null || e.e != 5) && !m() && !l() && !k()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final boolean i() {
        r0f.e("Must be called from the main thread.");
        o27 e = e();
        if (e != null && e.e == 4) {
            return true;
        }
        return false;
    }

    public final boolean j() {
        r0f.e("Must be called from the main thread.");
        MediaInfo d = d();
        if (d != null && d.b == 2) {
            return true;
        }
        return false;
    }

    public final boolean k() {
        r0f.e("Must be called from the main thread.");
        o27 e = e();
        if (e != null && e.x != 0) {
            return true;
        }
        return false;
    }

    public final boolean l() {
        r0f.e("Must be called from the main thread.");
        o27 e = e();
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
        r0f.e("Must be called from the main thread.");
        o27 e = e();
        if (e != null && e.e == 2) {
            return true;
        }
        return false;
    }

    public final boolean n() {
        r0f.e("Must be called from the main thread.");
        o27 e = e();
        if (e != null && e.I) {
            return true;
        }
        return false;
    }

    public final void o(String str) {
        char c;
        int i;
        int i2;
        o27 o27Var;
        int[] j;
        gid gidVar = this.c;
        cjd cjdVar = gidVar.o;
        cjd cjdVar2 = gidVar.n;
        cjd cjdVar3 = gidVar.j;
        List<cjd> list = gidVar.d;
        rg6 rg6Var = gidVar.a;
        rg6Var.b("message received: %s", str);
        String str2 = rg6Var.a;
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString("type");
            long optLong = jSONObject.optLong("requestId", -1L);
            c = 1;
            try {
                switch (string.hashCode()) {
                    case -1830647528:
                        if (string.equals("LOAD_CANCELLED")) {
                            cjdVar3.b(optLong, 2101, gid.c(jSONObject));
                            return;
                        }
                        return;
                    case -1790231854:
                        if (string.equals("QUEUE_ITEMS")) {
                            gidVar.s.b(optLong, 0, null);
                            gidVar.e("QUEUE_ITEMS", jSONObject);
                            if (gidVar.h != null) {
                                JSONArray jSONArray = jSONObject.getJSONArray("items");
                                lw6[] lw6VarArr = new lw6[jSONArray.length()];
                                for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                                    lw6VarArr[i3] = new bj4(jSONArray.getJSONObject(i3)).N();
                                }
                                Iterator it = ((kd9) gidVar.h.b).i.iterator();
                                while (it.hasNext()) {
                                    ((jd9) it.next()).k(lw6VarArr);
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    case -1125000185:
                        if (string.equals("INVALID_REQUEST")) {
                            Log.w(str2, rg6Var.d("received unexpected error: Invalid Request.", new Object[0]));
                            for (cjd cjdVar4 : list) {
                                cjdVar4.b(optLong, 2001, gid.c(jSONObject));
                            }
                            return;
                        }
                        return;
                    case -262628938:
                        if (string.equals("LOAD_FAILED")) {
                            cjdVar3.b(optLong, 2100, gid.c(jSONObject));
                            return;
                        }
                        return;
                    case 66247144:
                        if (string.equals("ERROR")) {
                            for (cjd cjdVar5 : list) {
                                cjdVar5.b(optLong, 2100, gid.c(jSONObject));
                            }
                            if (gidVar.h != null) {
                                MediaError b = MediaError.b(jSONObject);
                                Iterator it2 = ((kd9) gidVar.h.b).i.iterator();
                                while (it2.hasNext()) {
                                    ((jd9) it2.next()).b(b);
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    case 154411710:
                        if (string.equals("QUEUE_CHANGE")) {
                            gidVar.t.b(optLong, 0, null);
                            gidVar.e("QUEUE_CHANGE", jSONObject);
                            if (gidVar.h != null) {
                                String string2 = jSONObject.getString("changeType");
                                int[] j2 = gid.j(jSONObject.getJSONArray("itemIds"));
                                int optInt = jSONObject.optInt("insertBefore", 0);
                                if (j2 != null) {
                                    switch (string2.hashCode()) {
                                        case -2130463047:
                                            if (string2.equals("INSERT")) {
                                                Iterator it3 = ((kd9) gidVar.h.b).i.iterator();
                                                while (it3.hasNext()) {
                                                    ((jd9) it3.next()).j(j2, optInt);
                                                }
                                                return;
                                            }
                                            return;
                                        case -1881281404:
                                            if (string2.equals("REMOVE")) {
                                                Iterator it4 = ((kd9) gidVar.h.b).i.iterator();
                                                while (it4.hasNext()) {
                                                    ((jd9) it4.next()).l(j2);
                                                }
                                                return;
                                            }
                                            return;
                                        case -1785516855:
                                            if (string2.equals("UPDATE")) {
                                                int[] j3 = gid.j(jSONObject.getJSONArray("itemIds"));
                                                r0f.i(j3, "A list of item IDs is expected in a QUEUE UPDATE message.");
                                                JSONArray optJSONArray = jSONObject.optJSONArray("reorderItemIds");
                                                if (optJSONArray != null) {
                                                    ArrayList c2 = sd1.c(j3);
                                                    int optInt2 = jSONObject.optInt("insertBefore", 0);
                                                    int[] j4 = gid.j(optJSONArray);
                                                    r0f.h(j4);
                                                    ArrayList c3 = sd1.c(j4);
                                                    Iterator it5 = ((kd9) gidVar.h.b).i.iterator();
                                                    while (it5.hasNext()) {
                                                        ((jd9) it5.next()).m(c2, c3, optInt2);
                                                    }
                                                    return;
                                                }
                                                Iterator it6 = ((kd9) gidVar.h.b).i.iterator();
                                                while (it6.hasNext()) {
                                                    ((jd9) it6.next()).i(j3);
                                                }
                                                return;
                                            }
                                            return;
                                        case 1122976047:
                                            if (string2.equals("ITEMS_CHANGE")) {
                                                Iterator it7 = ((kd9) gidVar.h.b).i.iterator();
                                                while (it7.hasNext()) {
                                                    ((jd9) it7.next()).n(j2);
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
                            Log.w(str2, rg6Var.d("received unexpected error: Invalid Player State.", new Object[0]));
                            for (cjd cjdVar6 : list) {
                                cjdVar6.b(optLong, 2100, gid.c(jSONObject));
                            }
                            return;
                        }
                        return;
                    case 823510221:
                        if (string.equals("MEDIA_STATUS")) {
                            JSONArray jSONArray2 = jSONObject.getJSONArray("status");
                            if (jSONArray2.length() > 0) {
                                JSONObject jSONObject2 = jSONArray2.getJSONObject(0);
                                boolean c4 = cjdVar3.c(optLong);
                                if ((cjdVar2.d() && !cjdVar2.c(optLong)) || (cjdVar.d() && !cjdVar.c(optLong))) {
                                    i = 1;
                                } else {
                                    i = 0;
                                }
                                if (!c4 && (o27Var = gidVar.f) != null) {
                                    i2 = o27Var.b(jSONObject2, i);
                                } else {
                                    o27 o27Var2 = new o27(null, 0L, 0, 0.0d, 0, 0, 0L, 0L, 0.0d, false, null, 0, 0, null, 0, null, false, null, null, null, null);
                                    o27Var2.b(jSONObject2, 0);
                                    gidVar.f = o27Var2;
                                    gidVar.e = SystemClock.elapsedRealtime();
                                    i2 = 127;
                                }
                                if ((i2 & 1) != 0) {
                                    gidVar.e = SystemClock.elapsedRealtime();
                                    gidVar.i = -1;
                                    gidVar.i();
                                }
                                if ((i2 & 2) != 0) {
                                    gidVar.e = SystemClock.elapsedRealtime();
                                    gidVar.i();
                                }
                                if ((i2 & 128) != 0) {
                                    gidVar.e = SystemClock.elapsedRealtime();
                                }
                                if ((i2 & 4) != 0) {
                                    gidVar.f();
                                }
                                if ((i2 & 8) != 0) {
                                    gidVar.h();
                                }
                                if ((i2 & 16) != 0) {
                                    gidVar.g();
                                }
                                if ((i2 & 32) != 0) {
                                    gidVar.e = SystemClock.elapsedRealtime();
                                    eb9 eb9Var = gidVar.h;
                                    if (eb9Var != null) {
                                        kd9 kd9Var = (kd9) eb9Var.b;
                                        Iterator it8 = kd9Var.h.iterator();
                                        if (!it8.hasNext()) {
                                            Iterator it9 = kd9Var.i.iterator();
                                            while (it9.hasNext()) {
                                                ((jd9) it9.next()).a();
                                            }
                                        } else {
                                            throw uv6.l(it8);
                                        }
                                    }
                                }
                                if ((i2 & 64) != 0) {
                                    gidVar.e = SystemClock.elapsedRealtime();
                                    gidVar.i();
                                }
                            } else {
                                gidVar.f = null;
                                gidVar.i();
                                gidVar.f();
                                gidVar.h();
                                gidVar.g();
                            }
                            for (cjd cjdVar7 : list) {
                                cjdVar7.b(optLong, 0, null);
                            }
                            return;
                        }
                        return;
                    case 2107149050:
                        if (string.equals("QUEUE_ITEM_IDS")) {
                            gidVar.r.b(optLong, 0, null);
                            gidVar.e("QUEUE_ITEM_IDS", jSONObject);
                            if (gidVar.h != null && (j = gid.j(jSONObject.getJSONArray("itemIds"))) != null) {
                                Iterator it10 = ((kd9) gidVar.h.b).i.iterator();
                                while (it10.hasNext()) {
                                    ((jd9) it10.next()).i(j);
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
                Log.w(str2, rg6Var.d("Message is malformed (%s); ignoring: %s", objArr));
            }
        } catch (JSONException e2) {
            e = e2;
            c = 1;
        }
    }

    public final void p(jd9 jd9Var) {
        r0f.e("Must be called from the main thread.");
        if (jd9Var != null) {
            this.i.add(jd9Var);
        }
    }

    public final BasePendingResult q(xy6 xy6Var) {
        r0f.e("Must be called from the main thread.");
        if (!w()) {
            return t();
        }
        wid widVar = new wid(this, xy6Var, (byte) 2);
        x(widVar);
        return widVar;
    }

    public final void r() {
        r0f.e("Must be called from the main thread.");
        int f = f();
        if (f != 4 && f != 2) {
            r0f.e("Must be called from the main thread.");
            if (!w()) {
                t();
                return;
            } else {
                x(new ffd(this, (byte) 6));
                return;
            }
        }
        r0f.e("Must be called from the main thread.");
        if (!w()) {
            t();
        } else {
            x(new ffd(this, (byte) 5));
        }
    }

    public final int s() {
        lw6 c;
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
        god godVar = this.f;
        if (godVar == null) {
            return;
        }
        r0f.e("Must be called from the main thread.");
        String str = this.c.b;
        sd1.b(str);
        synchronized (godVar.D) {
            godVar.D.put(str, this);
        }
        tnb b = unb.b();
        b.a = new gld(godVar, str, this);
        b.d = (char) 8413;
        godVar.e(1, b.a());
        r0f.e("Must be called from the main thread.");
        if (!w()) {
            t();
        } else {
            x(new ffd(this, (byte) 0));
        }
    }

    public final void v(god godVar) {
        kd9 kd9Var;
        god godVar2 = this.f;
        if (godVar2 != godVar) {
            if (godVar2 != null) {
                this.c.m();
                this.e.b();
                r0f.e("Must be called from the main thread.");
                String str = this.c.b;
                if (!TextUtils.isEmpty(str)) {
                    synchronized (godVar2.D) {
                        kd9Var = (kd9) godVar2.D.remove(str);
                    }
                    tnb b = unb.b();
                    b.a = new gld(godVar2, kd9Var, str);
                    b.d = (char) 8414;
                    godVar2.e(1, b.a());
                    this.d.b = null;
                    this.b.removeCallbacksAndMessages(null);
                } else {
                    wd6.i("Channel namespace cannot be null or empty");
                    return;
                }
            }
            this.f = godVar;
            if (godVar != null) {
                this.d.b = godVar;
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

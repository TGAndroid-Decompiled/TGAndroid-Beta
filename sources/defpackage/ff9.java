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
public final class ff9 {
    public static final ji6 k = new ji6("RemoteMediaClient", null);
    public final kkd c;
    public final ys9 d;
    public final yx6 e;
    public lqd f;
    public TaskCompletionSource g;
    public final CopyOnWriteArrayList h = new CopyOnWriteArrayList();
    public final CopyOnWriteArrayList i = new CopyOnWriteArrayList();
    public final ConcurrentHashMap j = new ConcurrentHashMap();
    public final Object a = new Object();
    public final le9 b = new le9(Looper.getMainLooper(), (byte) 3);

    static {
        String str = kkd.v;
    }

    public ff9(kkd kkdVar) {
        ys9 ys9Var = new ys9(this);
        this.d = ys9Var;
        this.c = kkdVar;
        kkdVar.h = new gw8(this, (byte) 29);
        kkdVar.c = ys9Var;
        this.e = new yx6(this);
    }

    public static x7b t() {
        x7b x7bVar = new x7b(null, (byte) 1);
        x7bVar.a(new iod(new Status(17, null, null, null), (byte) 0));
        return x7bVar;
    }

    public static final void x(zod zodVar) {
        try {
            zodVar.p();
        } catch (IllegalArgumentException e) {
            throw e;
        } catch (Throwable unused) {
            zodVar.a(new iod(new Status(2100, null, null, null), (byte) 1));
        }
    }

    public final long a() {
        long o;
        synchronized (this.a) {
            v2f.e("Must be called from the main thread.");
            o = this.c.o();
        }
        return o;
    }

    public final int b() {
        int i;
        synchronized (this.a) {
            v2f.e("Must be called from the main thread.");
            g47 e = e();
            if (e != null) {
                i = e.f;
            } else {
                i = 0;
            }
        }
        return i;
    }

    public final by6 c() {
        v2f.e("Must be called from the main thread.");
        g47 e = e();
        if (e == null) {
            return null;
        }
        Integer num = (Integer) e.O.get(e.x);
        if (num == null) {
            return null;
        }
        return (by6) e.H.get(num.intValue());
    }

    public final MediaInfo d() {
        MediaInfo mediaInfo;
        synchronized (this.a) {
            v2f.e("Must be called from the main thread.");
            g47 g47Var = this.c.f;
            if (g47Var == null) {
                mediaInfo = null;
            } else {
                mediaInfo = g47Var.a;
            }
        }
        return mediaInfo;
    }

    public final g47 e() {
        g47 g47Var;
        synchronized (this.a) {
            v2f.e("Must be called from the main thread.");
            g47Var = this.c.f;
        }
        return g47Var;
    }

    public final int f() {
        int i;
        synchronized (this.a) {
            v2f.e("Must be called from the main thread.");
            g47 e = e();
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
            v2f.e("Must be called from the main thread.");
            g47 g47Var = this.c.f;
            if (g47Var == null) {
                mediaInfo = null;
            } else {
                mediaInfo = g47Var.a;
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
        v2f.e("Must be called from the main thread.");
        if (!i()) {
            v2f.e("Must be called from the main thread.");
            g47 e = e();
            if ((e == null || e.e != 5) && !m() && !l() && !k()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final boolean i() {
        v2f.e("Must be called from the main thread.");
        g47 e = e();
        if (e != null && e.e == 4) {
            return true;
        }
        return false;
    }

    public final boolean j() {
        v2f.e("Must be called from the main thread.");
        MediaInfo d = d();
        if (d != null && d.b == 2) {
            return true;
        }
        return false;
    }

    public final boolean k() {
        v2f.e("Must be called from the main thread.");
        g47 e = e();
        if (e != null && e.x != 0) {
            return true;
        }
        return false;
    }

    public final boolean l() {
        v2f.e("Must be called from the main thread.");
        g47 e = e();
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
        v2f.e("Must be called from the main thread.");
        g47 e = e();
        if (e != null && e.e == 2) {
            return true;
        }
        return false;
    }

    public final boolean n() {
        v2f.e("Must be called from the main thread.");
        g47 e = e();
        if (e != null && e.I) {
            return true;
        }
        return false;
    }

    public final void o(String str) {
        char c;
        int i;
        int i2;
        g47 g47Var;
        int[] j;
        kkd kkdVar = this.c;
        gld gldVar = kkdVar.o;
        gld gldVar2 = kkdVar.n;
        gld gldVar3 = kkdVar.j;
        List<gld> list = kkdVar.d;
        ji6 ji6Var = kkdVar.a;
        ji6Var.b("message received: %s", str);
        String str2 = ji6Var.a;
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString("type");
            long optLong = jSONObject.optLong("requestId", -1L);
            c = 1;
            try {
                switch (string.hashCode()) {
                    case -1830647528:
                        if (string.equals("LOAD_CANCELLED")) {
                            gldVar3.b(optLong, 2101, kkd.c(jSONObject));
                            return;
                        }
                        return;
                    case -1790231854:
                        if (string.equals("QUEUE_ITEMS")) {
                            kkdVar.s.b(optLong, 0, null);
                            kkdVar.e("QUEUE_ITEMS", jSONObject);
                            if (kkdVar.h != null) {
                                JSONArray jSONArray = jSONObject.getJSONArray("items");
                                by6[] by6VarArr = new by6[jSONArray.length()];
                                for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                                    by6VarArr[i3] = new co4(jSONArray.getJSONObject(i3)).c();
                                }
                                Iterator it = ((ff9) kkdVar.h.b).i.iterator();
                                while (it.hasNext()) {
                                    ((ef9) it.next()).k(by6VarArr);
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    case -1125000185:
                        if (string.equals("INVALID_REQUEST")) {
                            Log.w(str2, ji6Var.d("received unexpected error: Invalid Request.", new Object[0]));
                            for (gld gldVar4 : list) {
                                gldVar4.b(optLong, 2001, kkd.c(jSONObject));
                            }
                            return;
                        }
                        return;
                    case -262628938:
                        if (string.equals("LOAD_FAILED")) {
                            gldVar3.b(optLong, 2100, kkd.c(jSONObject));
                            return;
                        }
                        return;
                    case 66247144:
                        if (string.equals("ERROR")) {
                            for (gld gldVar5 : list) {
                                gldVar5.b(optLong, 2100, kkd.c(jSONObject));
                            }
                            if (kkdVar.h != null) {
                                MediaError b = MediaError.b(jSONObject);
                                Iterator it2 = ((ff9) kkdVar.h.b).i.iterator();
                                while (it2.hasNext()) {
                                    ((ef9) it2.next()).b(b);
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    case 154411710:
                        if (string.equals("QUEUE_CHANGE")) {
                            kkdVar.t.b(optLong, 0, null);
                            kkdVar.e("QUEUE_CHANGE", jSONObject);
                            if (kkdVar.h != null) {
                                String string2 = jSONObject.getString("changeType");
                                int[] j2 = kkd.j(jSONObject.getJSONArray("itemIds"));
                                int optInt = jSONObject.optInt("insertBefore", 0);
                                if (j2 != null) {
                                    switch (string2.hashCode()) {
                                        case -2130463047:
                                            if (string2.equals("INSERT")) {
                                                Iterator it3 = ((ff9) kkdVar.h.b).i.iterator();
                                                while (it3.hasNext()) {
                                                    ((ef9) it3.next()).j(j2, optInt);
                                                }
                                                return;
                                            }
                                            return;
                                        case -1881281404:
                                            if (string2.equals("REMOVE")) {
                                                Iterator it4 = ((ff9) kkdVar.h.b).i.iterator();
                                                while (it4.hasNext()) {
                                                    ((ef9) it4.next()).l(j2);
                                                }
                                                return;
                                            }
                                            return;
                                        case -1785516855:
                                            if (string2.equals("UPDATE")) {
                                                int[] j3 = kkd.j(jSONObject.getJSONArray("itemIds"));
                                                v2f.i(j3, "A list of item IDs is expected in a QUEUE UPDATE message.");
                                                JSONArray optJSONArray = jSONObject.optJSONArray("reorderItemIds");
                                                if (optJSONArray != null) {
                                                    ArrayList c2 = qe1.c(j3);
                                                    int optInt2 = jSONObject.optInt("insertBefore", 0);
                                                    int[] j4 = kkd.j(optJSONArray);
                                                    v2f.h(j4);
                                                    ArrayList c3 = qe1.c(j4);
                                                    Iterator it5 = ((ff9) kkdVar.h.b).i.iterator();
                                                    while (it5.hasNext()) {
                                                        ((ef9) it5.next()).m(c2, c3, optInt2);
                                                    }
                                                    return;
                                                }
                                                Iterator it6 = ((ff9) kkdVar.h.b).i.iterator();
                                                while (it6.hasNext()) {
                                                    ((ef9) it6.next()).i(j3);
                                                }
                                                return;
                                            }
                                            return;
                                        case 1122976047:
                                            if (string2.equals("ITEMS_CHANGE")) {
                                                Iterator it7 = ((ff9) kkdVar.h.b).i.iterator();
                                                while (it7.hasNext()) {
                                                    ((ef9) it7.next()).n(j2);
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
                            Log.w(str2, ji6Var.d("received unexpected error: Invalid Player State.", new Object[0]));
                            for (gld gldVar6 : list) {
                                gldVar6.b(optLong, 2100, kkd.c(jSONObject));
                            }
                            return;
                        }
                        return;
                    case 823510221:
                        if (string.equals("MEDIA_STATUS")) {
                            JSONArray jSONArray2 = jSONObject.getJSONArray("status");
                            if (jSONArray2.length() > 0) {
                                JSONObject jSONObject2 = jSONArray2.getJSONObject(0);
                                boolean c4 = gldVar3.c(optLong);
                                if ((gldVar2.d() && !gldVar2.c(optLong)) || (gldVar.d() && !gldVar.c(optLong))) {
                                    i = 1;
                                } else {
                                    i = 0;
                                }
                                if (!c4 && (g47Var = kkdVar.f) != null) {
                                    i2 = g47Var.b(jSONObject2, i);
                                } else {
                                    g47 g47Var2 = new g47(null, 0L, 0, 0.0d, 0, 0, 0L, 0L, 0.0d, false, null, 0, 0, null, 0, null, false, null, null, null, null);
                                    g47Var2.b(jSONObject2, 0);
                                    kkdVar.f = g47Var2;
                                    kkdVar.e = SystemClock.elapsedRealtime();
                                    i2 = 127;
                                }
                                if ((i2 & 1) != 0) {
                                    kkdVar.e = SystemClock.elapsedRealtime();
                                    kkdVar.i = -1;
                                    kkdVar.i();
                                }
                                if ((i2 & 2) != 0) {
                                    kkdVar.e = SystemClock.elapsedRealtime();
                                    kkdVar.i();
                                }
                                if ((i2 & 128) != 0) {
                                    kkdVar.e = SystemClock.elapsedRealtime();
                                }
                                if ((i2 & 4) != 0) {
                                    kkdVar.f();
                                }
                                if ((i2 & 8) != 0) {
                                    kkdVar.h();
                                }
                                if ((i2 & 16) != 0) {
                                    kkdVar.g();
                                }
                                if ((i2 & 32) != 0) {
                                    kkdVar.e = SystemClock.elapsedRealtime();
                                    gw8 gw8Var = kkdVar.h;
                                    if (gw8Var != null) {
                                        ff9 ff9Var = (ff9) gw8Var.b;
                                        Iterator it8 = ff9Var.h.iterator();
                                        if (!it8.hasNext()) {
                                            Iterator it9 = ff9Var.i.iterator();
                                            while (it9.hasNext()) {
                                                ((ef9) it9.next()).a();
                                            }
                                        } else {
                                            throw ny6.l(it8);
                                        }
                                    }
                                }
                                if ((i2 & 64) != 0) {
                                    kkdVar.e = SystemClock.elapsedRealtime();
                                    kkdVar.i();
                                }
                            } else {
                                kkdVar.f = null;
                                kkdVar.i();
                                kkdVar.f();
                                kkdVar.h();
                                kkdVar.g();
                            }
                            for (gld gldVar7 : list) {
                                gldVar7.b(optLong, 0, null);
                            }
                            return;
                        }
                        return;
                    case 2107149050:
                        if (string.equals("QUEUE_ITEM_IDS")) {
                            kkdVar.r.b(optLong, 0, null);
                            kkdVar.e("QUEUE_ITEM_IDS", jSONObject);
                            if (kkdVar.h != null && (j = kkd.j(jSONObject.getJSONArray("itemIds"))) != null) {
                                Iterator it10 = ((ff9) kkdVar.h.b).i.iterator();
                                while (it10.hasNext()) {
                                    ((ef9) it10.next()).i(j);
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
                Log.w(str2, ji6Var.d("Message is malformed (%s); ignoring: %s", objArr));
            }
        } catch (JSONException e2) {
            e = e2;
            c = 1;
        }
    }

    public final void p(ef9 ef9Var) {
        v2f.e("Must be called from the main thread.");
        if (ef9Var != null) {
            this.i.add(ef9Var);
        }
    }

    public final BasePendingResult q(p07 p07Var) {
        v2f.e("Must be called from the main thread.");
        if (!w()) {
            return t();
        }
        ald aldVar = new ald(this, p07Var, (byte) 2);
        x(aldVar);
        return aldVar;
    }

    public final void r() {
        v2f.e("Must be called from the main thread.");
        int f = f();
        if (f != 4 && f != 2) {
            v2f.e("Must be called from the main thread.");
            if (!w()) {
                t();
                return;
            } else {
                x(new ihd(this, (byte) 6));
                return;
            }
        }
        v2f.e("Must be called from the main thread.");
        if (!w()) {
            t();
        } else {
            x(new ihd(this, (byte) 5));
        }
    }

    public final int s() {
        by6 c;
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
        lqd lqdVar = this.f;
        if (lqdVar == null) {
            return;
        }
        v2f.e("Must be called from the main thread.");
        String str = this.c.b;
        qe1.b(str);
        synchronized (lqdVar.D) {
            lqdVar.D.put(str, this);
        }
        tpb b = upb.b();
        b.a = new knd(lqdVar, str, this);
        b.d = (char) 8413;
        lqdVar.e(1, b.a());
        v2f.e("Must be called from the main thread.");
        if (!w()) {
            t();
        } else {
            x(new ihd(this, (byte) 0));
        }
    }

    public final void v(lqd lqdVar) {
        ff9 ff9Var;
        lqd lqdVar2 = this.f;
        if (lqdVar2 != lqdVar) {
            if (lqdVar2 != null) {
                this.c.m();
                this.e.b();
                v2f.e("Must be called from the main thread.");
                String str = this.c.b;
                if (!TextUtils.isEmpty(str)) {
                    synchronized (lqdVar2.D) {
                        ff9Var = (ff9) lqdVar2.D.remove(str);
                    }
                    tpb b = upb.b();
                    b.a = new knd(lqdVar2, ff9Var, str);
                    b.d = (char) 8414;
                    lqdVar2.e(1, b.a());
                    this.d.b = null;
                    this.b.removeCallbacksAndMessages(null);
                } else {
                    of6.i("Channel namespace cannot be null or empty");
                    return;
                }
            }
            this.f = lqdVar;
            if (lqdVar != null) {
                this.d.b = lqdVar;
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

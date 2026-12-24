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
public final class sk9 {
    public static final ql6 k = new ql6("RemoteMediaClient", null);
    public final esd c;
    public final on9 d;
    public final l17 e;
    public fyd f;
    public TaskCompletionSource g;
    public final CopyOnWriteArrayList h = new CopyOnWriteArrayList();
    public final CopyOnWriteArrayList i = new CopyOnWriteArrayList();
    public final ConcurrentHashMap j = new ConcurrentHashMap();
    public final Object a = new Object();
    public final yj9 b = new yj9(Looper.getMainLooper(), (byte) 3);

    static {
        String str = esd.v;
    }

    public sk9(esd esdVar) {
        on9 on9Var = new on9(this);
        this.d = on9Var;
        this.c = esdVar;
        esdVar.h = new k59(this, (byte) 28);
        esdVar.c = on9Var;
        this.e = new l17(this);
    }

    public static xdb t() {
        xdb xdbVar = new xdb(null, (byte) 1);
        xdbVar.a(new cwd(new Status(17, null, null, null), (byte) 0));
        return xdbVar;
    }

    public static final void x(twd twdVar) {
        try {
            twdVar.p();
        } catch (IllegalArgumentException e) {
            throw e;
        } catch (Throwable unused) {
            twdVar.a(new cwd(new Status(2100, null, null, null), (byte) 1));
        }
    }

    public final long a() {
        long o;
        synchronized (this.a) {
            raf.e("Must be called from the main thread.");
            o = this.c.o();
        }
        return o;
    }

    public final int b() {
        int i;
        synchronized (this.a) {
            raf.e("Must be called from the main thread.");
            t77 e = e();
            if (e != null) {
                i = e.f;
            } else {
                i = 0;
            }
        }
        return i;
    }

    public final o17 c() {
        raf.e("Must be called from the main thread.");
        t77 e = e();
        if (e == null) {
            return null;
        }
        Integer num = (Integer) e.O.get(e.x);
        if (num == null) {
            return null;
        }
        return (o17) e.H.get(num.intValue());
    }

    public final MediaInfo d() {
        MediaInfo mediaInfo;
        synchronized (this.a) {
            raf.e("Must be called from the main thread.");
            t77 t77Var = this.c.f;
            if (t77Var == null) {
                mediaInfo = null;
            } else {
                mediaInfo = t77Var.a;
            }
        }
        return mediaInfo;
    }

    public final t77 e() {
        t77 t77Var;
        synchronized (this.a) {
            raf.e("Must be called from the main thread.");
            t77Var = this.c.f;
        }
        return t77Var;
    }

    public final int f() {
        int i;
        synchronized (this.a) {
            raf.e("Must be called from the main thread.");
            t77 e = e();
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
            raf.e("Must be called from the main thread.");
            t77 t77Var = this.c.f;
            if (t77Var == null) {
                mediaInfo = null;
            } else {
                mediaInfo = t77Var.a;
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
        raf.e("Must be called from the main thread.");
        if (!i()) {
            raf.e("Must be called from the main thread.");
            t77 e = e();
            if ((e == null || e.e != 5) && !m() && !l() && !k()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final boolean i() {
        raf.e("Must be called from the main thread.");
        t77 e = e();
        if (e != null && e.e == 4) {
            return true;
        }
        return false;
    }

    public final boolean j() {
        raf.e("Must be called from the main thread.");
        MediaInfo d = d();
        if (d != null && d.b == 2) {
            return true;
        }
        return false;
    }

    public final boolean k() {
        raf.e("Must be called from the main thread.");
        t77 e = e();
        if (e != null && e.x != 0) {
            return true;
        }
        return false;
    }

    public final boolean l() {
        raf.e("Must be called from the main thread.");
        t77 e = e();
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
        raf.e("Must be called from the main thread.");
        t77 e = e();
        if (e != null && e.e == 2) {
            return true;
        }
        return false;
    }

    public final boolean n() {
        raf.e("Must be called from the main thread.");
        t77 e = e();
        if (e != null && e.I) {
            return true;
        }
        return false;
    }

    public final void o(String str) {
        char c;
        int i;
        int i2;
        t77 t77Var;
        int[] j;
        esd esdVar = this.c;
        atd atdVar = esdVar.o;
        atd atdVar2 = esdVar.n;
        atd atdVar3 = esdVar.j;
        List<atd> list = esdVar.d;
        ql6 ql6Var = esdVar.a;
        ql6Var.b("message received: %s", str);
        String str2 = ql6Var.a;
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString("type");
            long optLong = jSONObject.optLong("requestId", -1L);
            c = 1;
            try {
                switch (string.hashCode()) {
                    case -1830647528:
                        if (string.equals("LOAD_CANCELLED")) {
                            atdVar3.b(optLong, 2101, esd.c(jSONObject));
                            return;
                        }
                        return;
                    case -1790231854:
                        if (string.equals("QUEUE_ITEMS")) {
                            esdVar.s.b(optLong, 0, null);
                            esdVar.e("QUEUE_ITEMS", jSONObject);
                            if (esdVar.h != null) {
                                JSONArray jSONArray = jSONObject.getJSONArray("items");
                                o17[] o17VarArr = new o17[jSONArray.length()];
                                for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                                    o17VarArr[i3] = new pr4(jSONArray.getJSONObject(i3)).p();
                                }
                                Iterator it = ((sk9) esdVar.h.b).i.iterator();
                                while (it.hasNext()) {
                                    ((rk9) it.next()).k(o17VarArr);
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    case -1125000185:
                        if (string.equals("INVALID_REQUEST")) {
                            Log.w(str2, ql6Var.d("received unexpected error: Invalid Request.", new Object[0]));
                            for (atd atdVar4 : list) {
                                atdVar4.b(optLong, 2001, esd.c(jSONObject));
                            }
                            return;
                        }
                        return;
                    case -262628938:
                        if (string.equals("LOAD_FAILED")) {
                            atdVar3.b(optLong, 2100, esd.c(jSONObject));
                            return;
                        }
                        return;
                    case 66247144:
                        if (string.equals("ERROR")) {
                            for (atd atdVar5 : list) {
                                atdVar5.b(optLong, 2100, esd.c(jSONObject));
                            }
                            if (esdVar.h != null) {
                                MediaError b = MediaError.b(jSONObject);
                                Iterator it2 = ((sk9) esdVar.h.b).i.iterator();
                                while (it2.hasNext()) {
                                    ((rk9) it2.next()).b(b);
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    case 154411710:
                        if (string.equals("QUEUE_CHANGE")) {
                            esdVar.t.b(optLong, 0, null);
                            esdVar.e("QUEUE_CHANGE", jSONObject);
                            if (esdVar.h != null) {
                                String string2 = jSONObject.getString("changeType");
                                int[] j2 = esd.j(jSONObject.getJSONArray("itemIds"));
                                int optInt = jSONObject.optInt("insertBefore", 0);
                                if (j2 != null) {
                                    switch (string2.hashCode()) {
                                        case -2130463047:
                                            if (string2.equals("INSERT")) {
                                                Iterator it3 = ((sk9) esdVar.h.b).i.iterator();
                                                while (it3.hasNext()) {
                                                    ((rk9) it3.next()).j(j2, optInt);
                                                }
                                                return;
                                            }
                                            return;
                                        case -1881281404:
                                            if (string2.equals("REMOVE")) {
                                                Iterator it4 = ((sk9) esdVar.h.b).i.iterator();
                                                while (it4.hasNext()) {
                                                    ((rk9) it4.next()).l(j2);
                                                }
                                                return;
                                            }
                                            return;
                                        case -1785516855:
                                            if (string2.equals("UPDATE")) {
                                                int[] j3 = esd.j(jSONObject.getJSONArray("itemIds"));
                                                raf.i(j3, "A list of item IDs is expected in a QUEUE UPDATE message.");
                                                JSONArray optJSONArray = jSONObject.optJSONArray("reorderItemIds");
                                                if (optJSONArray != null) {
                                                    ArrayList c2 = af1.c(j3);
                                                    int optInt2 = jSONObject.optInt("insertBefore", 0);
                                                    int[] j4 = esd.j(optJSONArray);
                                                    raf.h(j4);
                                                    ArrayList c3 = af1.c(j4);
                                                    Iterator it5 = ((sk9) esdVar.h.b).i.iterator();
                                                    while (it5.hasNext()) {
                                                        ((rk9) it5.next()).m(c2, c3, optInt2);
                                                    }
                                                    return;
                                                }
                                                Iterator it6 = ((sk9) esdVar.h.b).i.iterator();
                                                while (it6.hasNext()) {
                                                    ((rk9) it6.next()).i(j3);
                                                }
                                                return;
                                            }
                                            return;
                                        case 1122976047:
                                            if (string2.equals("ITEMS_CHANGE")) {
                                                Iterator it7 = ((sk9) esdVar.h.b).i.iterator();
                                                while (it7.hasNext()) {
                                                    ((rk9) it7.next()).n(j2);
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
                            Log.w(str2, ql6Var.d("received unexpected error: Invalid Player State.", new Object[0]));
                            for (atd atdVar6 : list) {
                                atdVar6.b(optLong, 2100, esd.c(jSONObject));
                            }
                            return;
                        }
                        return;
                    case 823510221:
                        if (string.equals("MEDIA_STATUS")) {
                            JSONArray jSONArray2 = jSONObject.getJSONArray("status");
                            if (jSONArray2.length() > 0) {
                                JSONObject jSONObject2 = jSONArray2.getJSONObject(0);
                                boolean c4 = atdVar3.c(optLong);
                                if ((atdVar2.d() && !atdVar2.c(optLong)) || (atdVar.d() && !atdVar.c(optLong))) {
                                    i = 1;
                                } else {
                                    i = 0;
                                }
                                if (!c4 && (t77Var = esdVar.f) != null) {
                                    i2 = t77Var.b(jSONObject2, i);
                                } else {
                                    t77 t77Var2 = new t77(null, 0L, 0, 0.0d, 0, 0, 0L, 0L, 0.0d, false, null, 0, 0, null, 0, null, false, null, null, null, null);
                                    t77Var2.b(jSONObject2, 0);
                                    esdVar.f = t77Var2;
                                    esdVar.e = SystemClock.elapsedRealtime();
                                    i2 = 127;
                                }
                                if ((i2 & 1) != 0) {
                                    esdVar.e = SystemClock.elapsedRealtime();
                                    esdVar.i = -1;
                                    esdVar.i();
                                }
                                if ((i2 & 2) != 0) {
                                    esdVar.e = SystemClock.elapsedRealtime();
                                    esdVar.i();
                                }
                                if ((i2 & 128) != 0) {
                                    esdVar.e = SystemClock.elapsedRealtime();
                                }
                                if ((i2 & 4) != 0) {
                                    esdVar.f();
                                }
                                if ((i2 & 8) != 0) {
                                    esdVar.h();
                                }
                                if ((i2 & 16) != 0) {
                                    esdVar.g();
                                }
                                if ((i2 & 32) != 0) {
                                    esdVar.e = SystemClock.elapsedRealtime();
                                    k59 k59Var = esdVar.h;
                                    if (k59Var != null) {
                                        sk9 sk9Var = (sk9) k59Var.b;
                                        Iterator it8 = sk9Var.h.iterator();
                                        if (!it8.hasNext()) {
                                            Iterator it9 = sk9Var.i.iterator();
                                            while (it9.hasNext()) {
                                                ((rk9) it9.next()).a();
                                            }
                                        } else {
                                            throw j47.l(it8);
                                        }
                                    }
                                }
                                if ((i2 & 64) != 0) {
                                    esdVar.e = SystemClock.elapsedRealtime();
                                    esdVar.i();
                                }
                            } else {
                                esdVar.f = null;
                                esdVar.i();
                                esdVar.f();
                                esdVar.h();
                                esdVar.g();
                            }
                            for (atd atdVar7 : list) {
                                atdVar7.b(optLong, 0, null);
                            }
                            return;
                        }
                        return;
                    case 2107149050:
                        if (string.equals("QUEUE_ITEM_IDS")) {
                            esdVar.r.b(optLong, 0, null);
                            esdVar.e("QUEUE_ITEM_IDS", jSONObject);
                            if (esdVar.h != null && (j = esd.j(jSONObject.getJSONArray("itemIds"))) != null) {
                                Iterator it10 = ((sk9) esdVar.h.b).i.iterator();
                                while (it10.hasNext()) {
                                    ((rk9) it10.next()).i(j);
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
                Log.w(str2, ql6Var.d("Message is malformed (%s); ignoring: %s", objArr));
            }
        } catch (JSONException e2) {
            e = e2;
            c = 1;
        }
    }

    public final void p(rk9 rk9Var) {
        raf.e("Must be called from the main thread.");
        if (rk9Var != null) {
            this.i.add(rk9Var);
        }
    }

    public final BasePendingResult q(b47 b47Var) {
        raf.e("Must be called from the main thread.");
        if (!w()) {
            return t();
        }
        usd usdVar = new usd(this, b47Var, (byte) 2);
        x(usdVar);
        return usdVar;
    }

    public final void r() {
        raf.e("Must be called from the main thread.");
        int f = f();
        if (f != 4 && f != 2) {
            raf.e("Must be called from the main thread.");
            if (!w()) {
                t();
                return;
            } else {
                x(new cpd(this, (byte) 6));
                return;
            }
        }
        raf.e("Must be called from the main thread.");
        if (!w()) {
            t();
        } else {
            x(new cpd(this, (byte) 5));
        }
    }

    public final int s() {
        o17 c;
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
        fyd fydVar = this.f;
        if (fydVar == null) {
            return;
        }
        raf.e("Must be called from the main thread.");
        String str = this.c.b;
        af1.b(str);
        synchronized (fydVar.D) {
            fydVar.D.put(str, this);
        }
        kwb b = lwb.b();
        b.a = new evd(fydVar, str, this);
        b.d = (char) 8413;
        fydVar.e(1, b.a());
        raf.e("Must be called from the main thread.");
        if (!w()) {
            t();
        } else {
            x(new cpd(this, (byte) 0));
        }
    }

    public final void v(fyd fydVar) {
        sk9 sk9Var;
        fyd fydVar2 = this.f;
        if (fydVar2 != fydVar) {
            if (fydVar2 != null) {
                this.c.m();
                this.e.b();
                raf.e("Must be called from the main thread.");
                String str = this.c.b;
                if (!TextUtils.isEmpty(str)) {
                    synchronized (fydVar2.D) {
                        sk9Var = (sk9) fydVar2.D.remove(str);
                    }
                    kwb b = lwb.b();
                    b.a = new evd(fydVar2, sk9Var, str);
                    b.d = (char) 8414;
                    fydVar2.e(1, b.a());
                    this.d.b = null;
                    this.b.removeCallbacksAndMessages(null);
                } else {
                    vi6.i("Channel namespace cannot be null or empty");
                    return;
                }
            }
            this.f = fydVar;
            if (fydVar != null) {
                this.d.b = fydVar;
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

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
public final class oe9 {
    public static final ph6 k = new ph6("RemoteMediaClient", null);
    public final jjd c;
    public final gs9 d;
    public final gx6 e;
    public kpd f;
    public TaskCompletionSource g;
    public final CopyOnWriteArrayList h = new CopyOnWriteArrayList();
    public final CopyOnWriteArrayList i = new CopyOnWriteArrayList();
    public final ConcurrentHashMap j = new ConcurrentHashMap();
    public final Object a = new Object();
    public final ud9 b = new ud9(Looper.getMainLooper(), (byte) 3);

    static {
        String str = jjd.v;
    }

    public oe9(jjd jjdVar) {
        gs9 gs9Var = new gs9(this);
        this.d = gs9Var;
        this.c = jjdVar;
        jjdVar.h = new ac9(this, (byte) 27);
        jjdVar.c = gs9Var;
        this.e = new gx6(this);
    }

    public static d7b t() {
        d7b d7bVar = new d7b(null, (byte) 1);
        d7bVar.a(new hnd(new Status(17, null, null, null), (byte) 0));
        return d7bVar;
    }

    public static final void x(ynd yndVar) {
        try {
            yndVar.p();
        } catch (IllegalArgumentException e) {
            throw e;
        } catch (Throwable unused) {
            yndVar.a(new hnd(new Status(2100, null, null, null), (byte) 1));
        }
    }

    public final long a() {
        long o;
        synchronized (this.a) {
            w1f.e("Must be called from the main thread.");
            o = this.c.o();
        }
        return o;
    }

    public final int b() {
        int i;
        synchronized (this.a) {
            w1f.e("Must be called from the main thread.");
            n37 e = e();
            if (e != null) {
                i = e.f;
            } else {
                i = 0;
            }
        }
        return i;
    }

    public final jx6 c() {
        w1f.e("Must be called from the main thread.");
        n37 e = e();
        if (e == null) {
            return null;
        }
        Integer num = (Integer) e.O.get(e.x);
        if (num == null) {
            return null;
        }
        return (jx6) e.H.get(num.intValue());
    }

    public final MediaInfo d() {
        MediaInfo mediaInfo;
        synchronized (this.a) {
            w1f.e("Must be called from the main thread.");
            n37 n37Var = this.c.f;
            if (n37Var == null) {
                mediaInfo = null;
            } else {
                mediaInfo = n37Var.a;
            }
        }
        return mediaInfo;
    }

    public final n37 e() {
        n37 n37Var;
        synchronized (this.a) {
            w1f.e("Must be called from the main thread.");
            n37Var = this.c.f;
        }
        return n37Var;
    }

    public final int f() {
        int i;
        synchronized (this.a) {
            w1f.e("Must be called from the main thread.");
            n37 e = e();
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
            w1f.e("Must be called from the main thread.");
            n37 n37Var = this.c.f;
            if (n37Var == null) {
                mediaInfo = null;
            } else {
                mediaInfo = n37Var.a;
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
        w1f.e("Must be called from the main thread.");
        if (!i()) {
            w1f.e("Must be called from the main thread.");
            n37 e = e();
            if ((e == null || e.e != 5) && !m() && !l() && !k()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final boolean i() {
        w1f.e("Must be called from the main thread.");
        n37 e = e();
        if (e != null && e.e == 4) {
            return true;
        }
        return false;
    }

    public final boolean j() {
        w1f.e("Must be called from the main thread.");
        MediaInfo d = d();
        if (d != null && d.b == 2) {
            return true;
        }
        return false;
    }

    public final boolean k() {
        w1f.e("Must be called from the main thread.");
        n37 e = e();
        if (e != null && e.x != 0) {
            return true;
        }
        return false;
    }

    public final boolean l() {
        w1f.e("Must be called from the main thread.");
        n37 e = e();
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
        w1f.e("Must be called from the main thread.");
        n37 e = e();
        if (e != null && e.e == 2) {
            return true;
        }
        return false;
    }

    public final boolean n() {
        w1f.e("Must be called from the main thread.");
        n37 e = e();
        if (e != null && e.I) {
            return true;
        }
        return false;
    }

    public final void o(String str) {
        char c;
        int i;
        int i2;
        n37 n37Var;
        int[] j;
        jjd jjdVar = this.c;
        fkd fkdVar = jjdVar.o;
        fkd fkdVar2 = jjdVar.n;
        fkd fkdVar3 = jjdVar.j;
        List<fkd> list = jjdVar.d;
        ph6 ph6Var = jjdVar.a;
        ph6Var.b("message received: %s", str);
        String str2 = ph6Var.a;
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString("type");
            long optLong = jSONObject.optLong("requestId", -1L);
            c = 1;
            try {
                switch (string.hashCode()) {
                    case -1830647528:
                        if (string.equals("LOAD_CANCELLED")) {
                            fkdVar3.b(optLong, 2101, jjd.c(jSONObject));
                            return;
                        }
                        return;
                    case -1790231854:
                        if (string.equals("QUEUE_ITEMS")) {
                            jjdVar.s.b(optLong, 0, null);
                            jjdVar.e("QUEUE_ITEMS", jSONObject);
                            if (jjdVar.h != null) {
                                JSONArray jSONArray = jSONObject.getJSONArray("items");
                                jx6[] jx6VarArr = new jx6[jSONArray.length()];
                                for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                                    jx6VarArr[i3] = new uh4(jSONArray.getJSONObject(i3)).c();
                                }
                                Iterator it = ((oe9) jjdVar.h.b).i.iterator();
                                while (it.hasNext()) {
                                    ((ne9) it.next()).k(jx6VarArr);
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    case -1125000185:
                        if (string.equals("INVALID_REQUEST")) {
                            Log.w(str2, ph6Var.d("received unexpected error: Invalid Request.", new Object[0]));
                            for (fkd fkdVar4 : list) {
                                fkdVar4.b(optLong, 2001, jjd.c(jSONObject));
                            }
                            return;
                        }
                        return;
                    case -262628938:
                        if (string.equals("LOAD_FAILED")) {
                            fkdVar3.b(optLong, 2100, jjd.c(jSONObject));
                            return;
                        }
                        return;
                    case 66247144:
                        if (string.equals("ERROR")) {
                            for (fkd fkdVar5 : list) {
                                fkdVar5.b(optLong, 2100, jjd.c(jSONObject));
                            }
                            if (jjdVar.h != null) {
                                MediaError b = MediaError.b(jSONObject);
                                Iterator it2 = ((oe9) jjdVar.h.b).i.iterator();
                                while (it2.hasNext()) {
                                    ((ne9) it2.next()).b(b);
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    case 154411710:
                        if (string.equals("QUEUE_CHANGE")) {
                            jjdVar.t.b(optLong, 0, null);
                            jjdVar.e("QUEUE_CHANGE", jSONObject);
                            if (jjdVar.h != null) {
                                String string2 = jSONObject.getString("changeType");
                                int[] j2 = jjd.j(jSONObject.getJSONArray("itemIds"));
                                int optInt = jSONObject.optInt("insertBefore", 0);
                                if (j2 != null) {
                                    switch (string2.hashCode()) {
                                        case -2130463047:
                                            if (string2.equals("INSERT")) {
                                                Iterator it3 = ((oe9) jjdVar.h.b).i.iterator();
                                                while (it3.hasNext()) {
                                                    ((ne9) it3.next()).j(j2, optInt);
                                                }
                                                return;
                                            }
                                            return;
                                        case -1881281404:
                                            if (string2.equals("REMOVE")) {
                                                Iterator it4 = ((oe9) jjdVar.h.b).i.iterator();
                                                while (it4.hasNext()) {
                                                    ((ne9) it4.next()).l(j2);
                                                }
                                                return;
                                            }
                                            return;
                                        case -1785516855:
                                            if (string2.equals("UPDATE")) {
                                                int[] j3 = jjd.j(jSONObject.getJSONArray("itemIds"));
                                                w1f.i(j3, "A list of item IDs is expected in a QUEUE UPDATE message.");
                                                JSONArray optJSONArray = jSONObject.optJSONArray("reorderItemIds");
                                                if (optJSONArray != null) {
                                                    ArrayList c2 = ee1.c(j3);
                                                    int optInt2 = jSONObject.optInt("insertBefore", 0);
                                                    int[] j4 = jjd.j(optJSONArray);
                                                    w1f.h(j4);
                                                    ArrayList c3 = ee1.c(j4);
                                                    Iterator it5 = ((oe9) jjdVar.h.b).i.iterator();
                                                    while (it5.hasNext()) {
                                                        ((ne9) it5.next()).m(c2, c3, optInt2);
                                                    }
                                                    return;
                                                }
                                                Iterator it6 = ((oe9) jjdVar.h.b).i.iterator();
                                                while (it6.hasNext()) {
                                                    ((ne9) it6.next()).i(j3);
                                                }
                                                return;
                                            }
                                            return;
                                        case 1122976047:
                                            if (string2.equals("ITEMS_CHANGE")) {
                                                Iterator it7 = ((oe9) jjdVar.h.b).i.iterator();
                                                while (it7.hasNext()) {
                                                    ((ne9) it7.next()).n(j2);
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
                            Log.w(str2, ph6Var.d("received unexpected error: Invalid Player State.", new Object[0]));
                            for (fkd fkdVar6 : list) {
                                fkdVar6.b(optLong, 2100, jjd.c(jSONObject));
                            }
                            return;
                        }
                        return;
                    case 823510221:
                        if (string.equals("MEDIA_STATUS")) {
                            JSONArray jSONArray2 = jSONObject.getJSONArray("status");
                            if (jSONArray2.length() > 0) {
                                JSONObject jSONObject2 = jSONArray2.getJSONObject(0);
                                boolean c4 = fkdVar3.c(optLong);
                                if ((fkdVar2.d() && !fkdVar2.c(optLong)) || (fkdVar.d() && !fkdVar.c(optLong))) {
                                    i = 1;
                                } else {
                                    i = 0;
                                }
                                if (!c4 && (n37Var = jjdVar.f) != null) {
                                    i2 = n37Var.b(jSONObject2, i);
                                } else {
                                    n37 n37Var2 = new n37(null, 0L, 0, 0.0d, 0, 0, 0L, 0L, 0.0d, false, null, 0, 0, null, 0, null, false, null, null, null, null);
                                    n37Var2.b(jSONObject2, 0);
                                    jjdVar.f = n37Var2;
                                    jjdVar.e = SystemClock.elapsedRealtime();
                                    i2 = 127;
                                }
                                if ((i2 & 1) != 0) {
                                    jjdVar.e = SystemClock.elapsedRealtime();
                                    jjdVar.i = -1;
                                    jjdVar.i();
                                }
                                if ((i2 & 2) != 0) {
                                    jjdVar.e = SystemClock.elapsedRealtime();
                                    jjdVar.i();
                                }
                                if ((i2 & 128) != 0) {
                                    jjdVar.e = SystemClock.elapsedRealtime();
                                }
                                if ((i2 & 4) != 0) {
                                    jjdVar.f();
                                }
                                if ((i2 & 8) != 0) {
                                    jjdVar.h();
                                }
                                if ((i2 & 16) != 0) {
                                    jjdVar.g();
                                }
                                if ((i2 & 32) != 0) {
                                    jjdVar.e = SystemClock.elapsedRealtime();
                                    ac9 ac9Var = jjdVar.h;
                                    if (ac9Var != null) {
                                        oe9 oe9Var = (oe9) ac9Var.b;
                                        Iterator it8 = oe9Var.h.iterator();
                                        if (!it8.hasNext()) {
                                            Iterator it9 = oe9Var.i.iterator();
                                            while (it9.hasNext()) {
                                                ((ne9) it9.next()).a();
                                            }
                                        } else {
                                            throw sw6.l(it8);
                                        }
                                    }
                                }
                                if ((i2 & 64) != 0) {
                                    jjdVar.e = SystemClock.elapsedRealtime();
                                    jjdVar.i();
                                }
                            } else {
                                jjdVar.f = null;
                                jjdVar.i();
                                jjdVar.f();
                                jjdVar.h();
                                jjdVar.g();
                            }
                            for (fkd fkdVar7 : list) {
                                fkdVar7.b(optLong, 0, null);
                            }
                            return;
                        }
                        return;
                    case 2107149050:
                        if (string.equals("QUEUE_ITEM_IDS")) {
                            jjdVar.r.b(optLong, 0, null);
                            jjdVar.e("QUEUE_ITEM_IDS", jSONObject);
                            if (jjdVar.h != null && (j = jjd.j(jSONObject.getJSONArray("itemIds"))) != null) {
                                Iterator it10 = ((oe9) jjdVar.h.b).i.iterator();
                                while (it10.hasNext()) {
                                    ((ne9) it10.next()).i(j);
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
                Log.w(str2, ph6Var.d("Message is malformed (%s); ignoring: %s", objArr));
            }
        } catch (JSONException e2) {
            e = e2;
            c = 1;
        }
    }

    public final void p(ne9 ne9Var) {
        w1f.e("Must be called from the main thread.");
        if (ne9Var != null) {
            this.i.add(ne9Var);
        }
    }

    public final BasePendingResult q(wz6 wz6Var) {
        w1f.e("Must be called from the main thread.");
        if (!w()) {
            return t();
        }
        zjd zjdVar = new zjd(this, wz6Var, (byte) 2);
        x(zjdVar);
        return zjdVar;
    }

    public final void r() {
        w1f.e("Must be called from the main thread.");
        int f = f();
        if (f != 4 && f != 2) {
            w1f.e("Must be called from the main thread.");
            if (!w()) {
                t();
                return;
            } else {
                x(new igd(this, (byte) 6));
                return;
            }
        }
        w1f.e("Must be called from the main thread.");
        if (!w()) {
            t();
        } else {
            x(new igd(this, (byte) 5));
        }
    }

    public final int s() {
        jx6 c;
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
        kpd kpdVar = this.f;
        if (kpdVar == null) {
            return;
        }
        w1f.e("Must be called from the main thread.");
        String str = this.c.b;
        ee1.b(str);
        synchronized (kpdVar.D) {
            kpdVar.D.put(str, this);
        }
        zob b = apb.b();
        b.a = new jmd(kpdVar, str, this);
        b.d = (char) 8413;
        kpdVar.e(1, b.a());
        w1f.e("Must be called from the main thread.");
        if (!w()) {
            t();
        } else {
            x(new igd(this, (byte) 0));
        }
    }

    public final void v(kpd kpdVar) {
        oe9 oe9Var;
        kpd kpdVar2 = this.f;
        if (kpdVar2 != kpdVar) {
            if (kpdVar2 != null) {
                this.c.m();
                this.e.b();
                w1f.e("Must be called from the main thread.");
                String str = this.c.b;
                if (!TextUtils.isEmpty(str)) {
                    synchronized (kpdVar2.D) {
                        oe9Var = (oe9) kpdVar2.D.remove(str);
                    }
                    zob b = apb.b();
                    b.a = new jmd(kpdVar2, oe9Var, str);
                    b.d = (char) 8414;
                    kpdVar2.e(1, b.a());
                    this.d.b = null;
                    this.b.removeCallbacksAndMessages(null);
                } else {
                    ue6.j("Channel namespace cannot be null or empty");
                    return;
                }
            }
            this.f = kpdVar;
            if (kpdVar != null) {
                this.d.b = kpdVar;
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

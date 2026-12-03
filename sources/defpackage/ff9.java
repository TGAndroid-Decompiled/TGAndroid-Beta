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
    public static final ki6 k = new ki6("RemoteMediaClient", null);
    public final jkd c;
    public final ys9 d;
    public final zx6 e;
    public kqd f;
    public TaskCompletionSource g;
    public final CopyOnWriteArrayList h = new CopyOnWriteArrayList();
    public final CopyOnWriteArrayList i = new CopyOnWriteArrayList();
    public final ConcurrentHashMap j = new ConcurrentHashMap();
    public final Object a = new Object();
    public final le9 b = new le9(Looper.getMainLooper(), (byte) 3);

    static {
        String str = jkd.v;
    }

    public ff9(jkd jkdVar) {
        ys9 ys9Var = new ys9(this);
        this.d = ys9Var;
        this.c = jkdVar;
        jkdVar.h = new gw8(this, (byte) 29);
        jkdVar.c = ys9Var;
        this.e = new zx6(this);
    }

    public static x7b t() {
        x7b x7bVar = new x7b(null, (byte) 1);
        x7bVar.a(new hod(new Status(17, null, null, null), (byte) 0));
        return x7bVar;
    }

    public static final void x(yod yodVar) {
        try {
            yodVar.p();
        } catch (IllegalArgumentException e) {
            throw e;
        } catch (Throwable unused) {
            yodVar.a(new hod(new Status(2100, null, null, null), (byte) 1));
        }
    }

    public final long a() {
        long o;
        synchronized (this.a) {
            u2f.e("Must be called from the main thread.");
            o = this.c.o();
        }
        return o;
    }

    public final int b() {
        int i;
        synchronized (this.a) {
            u2f.e("Must be called from the main thread.");
            h47 e = e();
            if (e != null) {
                i = e.f;
            } else {
                i = 0;
            }
        }
        return i;
    }

    public final cy6 c() {
        u2f.e("Must be called from the main thread.");
        h47 e = e();
        if (e == null) {
            return null;
        }
        Integer num = (Integer) e.O.get(e.x);
        if (num == null) {
            return null;
        }
        return (cy6) e.H.get(num.intValue());
    }

    public final MediaInfo d() {
        MediaInfo mediaInfo;
        synchronized (this.a) {
            u2f.e("Must be called from the main thread.");
            h47 h47Var = this.c.f;
            if (h47Var == null) {
                mediaInfo = null;
            } else {
                mediaInfo = h47Var.a;
            }
        }
        return mediaInfo;
    }

    public final h47 e() {
        h47 h47Var;
        synchronized (this.a) {
            u2f.e("Must be called from the main thread.");
            h47Var = this.c.f;
        }
        return h47Var;
    }

    public final int f() {
        int i;
        synchronized (this.a) {
            u2f.e("Must be called from the main thread.");
            h47 e = e();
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
            u2f.e("Must be called from the main thread.");
            h47 h47Var = this.c.f;
            if (h47Var == null) {
                mediaInfo = null;
            } else {
                mediaInfo = h47Var.a;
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
        u2f.e("Must be called from the main thread.");
        if (!i()) {
            u2f.e("Must be called from the main thread.");
            h47 e = e();
            if ((e == null || e.e != 5) && !m() && !l() && !k()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final boolean i() {
        u2f.e("Must be called from the main thread.");
        h47 e = e();
        if (e != null && e.e == 4) {
            return true;
        }
        return false;
    }

    public final boolean j() {
        u2f.e("Must be called from the main thread.");
        MediaInfo d = d();
        if (d != null && d.b == 2) {
            return true;
        }
        return false;
    }

    public final boolean k() {
        u2f.e("Must be called from the main thread.");
        h47 e = e();
        if (e != null && e.x != 0) {
            return true;
        }
        return false;
    }

    public final boolean l() {
        u2f.e("Must be called from the main thread.");
        h47 e = e();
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
        u2f.e("Must be called from the main thread.");
        h47 e = e();
        if (e != null && e.e == 2) {
            return true;
        }
        return false;
    }

    public final boolean n() {
        u2f.e("Must be called from the main thread.");
        h47 e = e();
        if (e != null && e.I) {
            return true;
        }
        return false;
    }

    public final void o(String str) {
        char c;
        int i;
        int i2;
        h47 h47Var;
        int[] j;
        jkd jkdVar = this.c;
        fld fldVar = jkdVar.o;
        fld fldVar2 = jkdVar.n;
        fld fldVar3 = jkdVar.j;
        List<fld> list = jkdVar.d;
        ki6 ki6Var = jkdVar.a;
        ki6Var.b("message received: %s", str);
        String str2 = ki6Var.a;
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString("type");
            long optLong = jSONObject.optLong("requestId", -1L);
            c = 1;
            try {
                switch (string.hashCode()) {
                    case -1830647528:
                        if (string.equals("LOAD_CANCELLED")) {
                            fldVar3.b(optLong, 2101, jkd.c(jSONObject));
                            return;
                        }
                        return;
                    case -1790231854:
                        if (string.equals("QUEUE_ITEMS")) {
                            jkdVar.s.b(optLong, 0, null);
                            jkdVar.e("QUEUE_ITEMS", jSONObject);
                            if (jkdVar.h != null) {
                                JSONArray jSONArray = jSONObject.getJSONArray("items");
                                cy6[] cy6VarArr = new cy6[jSONArray.length()];
                                for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                                    cy6VarArr[i3] = new do4(jSONArray.getJSONObject(i3)).c();
                                }
                                Iterator it = ((ff9) jkdVar.h.b).i.iterator();
                                while (it.hasNext()) {
                                    ((ef9) it.next()).k(cy6VarArr);
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    case -1125000185:
                        if (string.equals("INVALID_REQUEST")) {
                            Log.w(str2, ki6Var.d("received unexpected error: Invalid Request.", new Object[0]));
                            for (fld fldVar4 : list) {
                                fldVar4.b(optLong, 2001, jkd.c(jSONObject));
                            }
                            return;
                        }
                        return;
                    case -262628938:
                        if (string.equals("LOAD_FAILED")) {
                            fldVar3.b(optLong, 2100, jkd.c(jSONObject));
                            return;
                        }
                        return;
                    case 66247144:
                        if (string.equals("ERROR")) {
                            for (fld fldVar5 : list) {
                                fldVar5.b(optLong, 2100, jkd.c(jSONObject));
                            }
                            if (jkdVar.h != null) {
                                MediaError b = MediaError.b(jSONObject);
                                Iterator it2 = ((ff9) jkdVar.h.b).i.iterator();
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
                            jkdVar.t.b(optLong, 0, null);
                            jkdVar.e("QUEUE_CHANGE", jSONObject);
                            if (jkdVar.h != null) {
                                String string2 = jSONObject.getString("changeType");
                                int[] j2 = jkd.j(jSONObject.getJSONArray("itemIds"));
                                int optInt = jSONObject.optInt("insertBefore", 0);
                                if (j2 != null) {
                                    switch (string2.hashCode()) {
                                        case -2130463047:
                                            if (string2.equals("INSERT")) {
                                                Iterator it3 = ((ff9) jkdVar.h.b).i.iterator();
                                                while (it3.hasNext()) {
                                                    ((ef9) it3.next()).j(j2, optInt);
                                                }
                                                return;
                                            }
                                            return;
                                        case -1881281404:
                                            if (string2.equals("REMOVE")) {
                                                Iterator it4 = ((ff9) jkdVar.h.b).i.iterator();
                                                while (it4.hasNext()) {
                                                    ((ef9) it4.next()).l(j2);
                                                }
                                                return;
                                            }
                                            return;
                                        case -1785516855:
                                            if (string2.equals("UPDATE")) {
                                                int[] j3 = jkd.j(jSONObject.getJSONArray("itemIds"));
                                                u2f.i(j3, "A list of item IDs is expected in a QUEUE UPDATE message.");
                                                JSONArray optJSONArray = jSONObject.optJSONArray("reorderItemIds");
                                                if (optJSONArray != null) {
                                                    ArrayList c2 = re1.c(j3);
                                                    int optInt2 = jSONObject.optInt("insertBefore", 0);
                                                    int[] j4 = jkd.j(optJSONArray);
                                                    u2f.h(j4);
                                                    ArrayList c3 = re1.c(j4);
                                                    Iterator it5 = ((ff9) jkdVar.h.b).i.iterator();
                                                    while (it5.hasNext()) {
                                                        ((ef9) it5.next()).m(c2, c3, optInt2);
                                                    }
                                                    return;
                                                }
                                                Iterator it6 = ((ff9) jkdVar.h.b).i.iterator();
                                                while (it6.hasNext()) {
                                                    ((ef9) it6.next()).i(j3);
                                                }
                                                return;
                                            }
                                            return;
                                        case 1122976047:
                                            if (string2.equals("ITEMS_CHANGE")) {
                                                Iterator it7 = ((ff9) jkdVar.h.b).i.iterator();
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
                            Log.w(str2, ki6Var.d("received unexpected error: Invalid Player State.", new Object[0]));
                            for (fld fldVar6 : list) {
                                fldVar6.b(optLong, 2100, jkd.c(jSONObject));
                            }
                            return;
                        }
                        return;
                    case 823510221:
                        if (string.equals("MEDIA_STATUS")) {
                            JSONArray jSONArray2 = jSONObject.getJSONArray("status");
                            if (jSONArray2.length() > 0) {
                                JSONObject jSONObject2 = jSONArray2.getJSONObject(0);
                                boolean c4 = fldVar3.c(optLong);
                                if ((fldVar2.d() && !fldVar2.c(optLong)) || (fldVar.d() && !fldVar.c(optLong))) {
                                    i = 1;
                                } else {
                                    i = 0;
                                }
                                if (!c4 && (h47Var = jkdVar.f) != null) {
                                    i2 = h47Var.b(jSONObject2, i);
                                } else {
                                    h47 h47Var2 = new h47(null, 0L, 0, 0.0d, 0, 0, 0L, 0L, 0.0d, false, null, 0, 0, null, 0, null, false, null, null, null, null);
                                    h47Var2.b(jSONObject2, 0);
                                    jkdVar.f = h47Var2;
                                    jkdVar.e = SystemClock.elapsedRealtime();
                                    i2 = 127;
                                }
                                if ((i2 & 1) != 0) {
                                    jkdVar.e = SystemClock.elapsedRealtime();
                                    jkdVar.i = -1;
                                    jkdVar.i();
                                }
                                if ((i2 & 2) != 0) {
                                    jkdVar.e = SystemClock.elapsedRealtime();
                                    jkdVar.i();
                                }
                                if ((i2 & 128) != 0) {
                                    jkdVar.e = SystemClock.elapsedRealtime();
                                }
                                if ((i2 & 4) != 0) {
                                    jkdVar.f();
                                }
                                if ((i2 & 8) != 0) {
                                    jkdVar.h();
                                }
                                if ((i2 & 16) != 0) {
                                    jkdVar.g();
                                }
                                if ((i2 & 32) != 0) {
                                    jkdVar.e = SystemClock.elapsedRealtime();
                                    gw8 gw8Var = jkdVar.h;
                                    if (gw8Var != null) {
                                        ff9 ff9Var = (ff9) gw8Var.b;
                                        Iterator it8 = ff9Var.h.iterator();
                                        if (!it8.hasNext()) {
                                            Iterator it9 = ff9Var.i.iterator();
                                            while (it9.hasNext()) {
                                                ((ef9) it9.next()).a();
                                            }
                                        } else {
                                            throw x07.l(it8);
                                        }
                                    }
                                }
                                if ((i2 & 64) != 0) {
                                    jkdVar.e = SystemClock.elapsedRealtime();
                                    jkdVar.i();
                                }
                            } else {
                                jkdVar.f = null;
                                jkdVar.i();
                                jkdVar.f();
                                jkdVar.h();
                                jkdVar.g();
                            }
                            for (fld fldVar7 : list) {
                                fldVar7.b(optLong, 0, null);
                            }
                            return;
                        }
                        return;
                    case 2107149050:
                        if (string.equals("QUEUE_ITEM_IDS")) {
                            jkdVar.r.b(optLong, 0, null);
                            jkdVar.e("QUEUE_ITEM_IDS", jSONObject);
                            if (jkdVar.h != null && (j = jkd.j(jSONObject.getJSONArray("itemIds"))) != null) {
                                Iterator it10 = ((ff9) jkdVar.h.b).i.iterator();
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
                Log.w(str2, ki6Var.d("Message is malformed (%s); ignoring: %s", objArr));
            }
        } catch (JSONException e2) {
            e = e2;
            c = 1;
        }
    }

    public final void p(ef9 ef9Var) {
        u2f.e("Must be called from the main thread.");
        if (ef9Var != null) {
            this.i.add(ef9Var);
        }
    }

    public final BasePendingResult q(p07 p07Var) {
        u2f.e("Must be called from the main thread.");
        if (!w()) {
            return t();
        }
        zkd zkdVar = new zkd(this, p07Var, (byte) 2);
        x(zkdVar);
        return zkdVar;
    }

    public final void r() {
        u2f.e("Must be called from the main thread.");
        int f = f();
        if (f != 4 && f != 2) {
            u2f.e("Must be called from the main thread.");
            if (!w()) {
                t();
                return;
            } else {
                x(new hhd(this, (byte) 6));
                return;
            }
        }
        u2f.e("Must be called from the main thread.");
        if (!w()) {
            t();
        } else {
            x(new hhd(this, (byte) 5));
        }
    }

    public final int s() {
        cy6 c;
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
        kqd kqdVar = this.f;
        if (kqdVar == null) {
            return;
        }
        u2f.e("Must be called from the main thread.");
        String str = this.c.b;
        re1.b(str);
        synchronized (kqdVar.D) {
            kqdVar.D.put(str, this);
        }
        tpb b = upb.b();
        b.a = new jnd(kqdVar, str, this);
        b.d = (char) 8413;
        kqdVar.e(1, b.a());
        u2f.e("Must be called from the main thread.");
        if (!w()) {
            t();
        } else {
            x(new hhd(this, (byte) 0));
        }
    }

    public final void v(kqd kqdVar) {
        ff9 ff9Var;
        kqd kqdVar2 = this.f;
        if (kqdVar2 != kqdVar) {
            if (kqdVar2 != null) {
                this.c.m();
                this.e.b();
                u2f.e("Must be called from the main thread.");
                String str = this.c.b;
                if (!TextUtils.isEmpty(str)) {
                    synchronized (kqdVar2.D) {
                        ff9Var = (ff9) kqdVar2.D.remove(str);
                    }
                    tpb b = upb.b();
                    b.a = new jnd(kqdVar2, ff9Var, str);
                    b.d = (char) 8414;
                    kqdVar2.e(1, b.a());
                    this.d.b = null;
                    this.b.removeCallbacksAndMessages(null);
                } else {
                    pf6.i("Channel namespace cannot be null or empty");
                    return;
                }
            }
            this.f = kqdVar;
            if (kqdVar != null) {
                this.d.b = kqdVar;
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

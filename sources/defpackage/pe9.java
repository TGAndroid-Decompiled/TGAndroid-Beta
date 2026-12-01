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
public final class pe9 {
    public static final oh6 k = new oh6("RemoteMediaClient", null);
    public final kjd c;
    public final is9 d;
    public final fx6 e;
    public lpd f;
    public TaskCompletionSource g;
    public final CopyOnWriteArrayList h = new CopyOnWriteArrayList();
    public final CopyOnWriteArrayList i = new CopyOnWriteArrayList();
    public final ConcurrentHashMap j = new ConcurrentHashMap();
    public final Object a = new Object();
    public final vd9 b = new vd9(Looper.getMainLooper(), (byte) 3);

    static {
        String str = kjd.v;
    }

    public pe9(kjd kjdVar) {
        is9 is9Var = new is9(this);
        this.d = is9Var;
        this.c = kjdVar;
        kjdVar.h = new bc9(this, (byte) 27);
        kjdVar.c = is9Var;
        this.e = new fx6(this);
    }

    public static e7b t() {
        e7b e7bVar = new e7b(null, (byte) 1);
        e7bVar.a(new ind(new Status(17, null, null, null), (byte) 0));
        return e7bVar;
    }

    public static final void x(znd zndVar) {
        try {
            zndVar.p();
        } catch (IllegalArgumentException e) {
            throw e;
        } catch (Throwable unused) {
            zndVar.a(new ind(new Status(2100, null, null, null), (byte) 1));
        }
    }

    public final long a() {
        long o;
        synchronized (this.a) {
            x1f.e("Must be called from the main thread.");
            o = this.c.o();
        }
        return o;
    }

    public final int b() {
        int i;
        synchronized (this.a) {
            x1f.e("Must be called from the main thread.");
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
        x1f.e("Must be called from the main thread.");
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
            x1f.e("Must be called from the main thread.");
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
            x1f.e("Must be called from the main thread.");
            m37Var = this.c.f;
        }
        return m37Var;
    }

    public final int f() {
        int i;
        synchronized (this.a) {
            x1f.e("Must be called from the main thread.");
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
            x1f.e("Must be called from the main thread.");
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
        x1f.e("Must be called from the main thread.");
        if (!i()) {
            x1f.e("Must be called from the main thread.");
            m37 e = e();
            if ((e == null || e.e != 5) && !m() && !l() && !k()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final boolean i() {
        x1f.e("Must be called from the main thread.");
        m37 e = e();
        if (e != null && e.e == 4) {
            return true;
        }
        return false;
    }

    public final boolean j() {
        x1f.e("Must be called from the main thread.");
        MediaInfo d = d();
        if (d != null && d.b == 2) {
            return true;
        }
        return false;
    }

    public final boolean k() {
        x1f.e("Must be called from the main thread.");
        m37 e = e();
        if (e != null && e.x != 0) {
            return true;
        }
        return false;
    }

    public final boolean l() {
        x1f.e("Must be called from the main thread.");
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
        x1f.e("Must be called from the main thread.");
        m37 e = e();
        if (e != null && e.e == 2) {
            return true;
        }
        return false;
    }

    public final boolean n() {
        x1f.e("Must be called from the main thread.");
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
        kjd kjdVar = this.c;
        gkd gkdVar = kjdVar.o;
        gkd gkdVar2 = kjdVar.n;
        gkd gkdVar3 = kjdVar.j;
        List<gkd> list = kjdVar.d;
        oh6 oh6Var = kjdVar.a;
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
                            gkdVar3.b(optLong, 2101, kjd.c(jSONObject));
                            return;
                        }
                        return;
                    case -1790231854:
                        if (string.equals("QUEUE_ITEMS")) {
                            kjdVar.s.b(optLong, 0, null);
                            kjdVar.e("QUEUE_ITEMS", jSONObject);
                            if (kjdVar.h != null) {
                                JSONArray jSONArray = jSONObject.getJSONArray("items");
                                ix6[] ix6VarArr = new ix6[jSONArray.length()];
                                for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                                    ix6VarArr[i3] = new th4(jSONArray.getJSONObject(i3)).c();
                                }
                                Iterator it = ((pe9) kjdVar.h.b).i.iterator();
                                while (it.hasNext()) {
                                    ((oe9) it.next()).k(ix6VarArr);
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    case -1125000185:
                        if (string.equals("INVALID_REQUEST")) {
                            Log.w(str2, oh6Var.d("received unexpected error: Invalid Request.", new Object[0]));
                            for (gkd gkdVar4 : list) {
                                gkdVar4.b(optLong, 2001, kjd.c(jSONObject));
                            }
                            return;
                        }
                        return;
                    case -262628938:
                        if (string.equals("LOAD_FAILED")) {
                            gkdVar3.b(optLong, 2100, kjd.c(jSONObject));
                            return;
                        }
                        return;
                    case 66247144:
                        if (string.equals("ERROR")) {
                            for (gkd gkdVar5 : list) {
                                gkdVar5.b(optLong, 2100, kjd.c(jSONObject));
                            }
                            if (kjdVar.h != null) {
                                MediaError b = MediaError.b(jSONObject);
                                Iterator it2 = ((pe9) kjdVar.h.b).i.iterator();
                                while (it2.hasNext()) {
                                    ((oe9) it2.next()).b(b);
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    case 154411710:
                        if (string.equals("QUEUE_CHANGE")) {
                            kjdVar.t.b(optLong, 0, null);
                            kjdVar.e("QUEUE_CHANGE", jSONObject);
                            if (kjdVar.h != null) {
                                String string2 = jSONObject.getString("changeType");
                                int[] j2 = kjd.j(jSONObject.getJSONArray("itemIds"));
                                int optInt = jSONObject.optInt("insertBefore", 0);
                                if (j2 != null) {
                                    switch (string2.hashCode()) {
                                        case -2130463047:
                                            if (string2.equals("INSERT")) {
                                                Iterator it3 = ((pe9) kjdVar.h.b).i.iterator();
                                                while (it3.hasNext()) {
                                                    ((oe9) it3.next()).j(j2, optInt);
                                                }
                                                return;
                                            }
                                            return;
                                        case -1881281404:
                                            if (string2.equals("REMOVE")) {
                                                Iterator it4 = ((pe9) kjdVar.h.b).i.iterator();
                                                while (it4.hasNext()) {
                                                    ((oe9) it4.next()).l(j2);
                                                }
                                                return;
                                            }
                                            return;
                                        case -1785516855:
                                            if (string2.equals("UPDATE")) {
                                                int[] j3 = kjd.j(jSONObject.getJSONArray("itemIds"));
                                                x1f.i(j3, "A list of item IDs is expected in a QUEUE UPDATE message.");
                                                JSONArray optJSONArray = jSONObject.optJSONArray("reorderItemIds");
                                                if (optJSONArray != null) {
                                                    ArrayList c2 = ee1.c(j3);
                                                    int optInt2 = jSONObject.optInt("insertBefore", 0);
                                                    int[] j4 = kjd.j(optJSONArray);
                                                    x1f.h(j4);
                                                    ArrayList c3 = ee1.c(j4);
                                                    Iterator it5 = ((pe9) kjdVar.h.b).i.iterator();
                                                    while (it5.hasNext()) {
                                                        ((oe9) it5.next()).m(c2, c3, optInt2);
                                                    }
                                                    return;
                                                }
                                                Iterator it6 = ((pe9) kjdVar.h.b).i.iterator();
                                                while (it6.hasNext()) {
                                                    ((oe9) it6.next()).i(j3);
                                                }
                                                return;
                                            }
                                            return;
                                        case 1122976047:
                                            if (string2.equals("ITEMS_CHANGE")) {
                                                Iterator it7 = ((pe9) kjdVar.h.b).i.iterator();
                                                while (it7.hasNext()) {
                                                    ((oe9) it7.next()).n(j2);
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
                            for (gkd gkdVar6 : list) {
                                gkdVar6.b(optLong, 2100, kjd.c(jSONObject));
                            }
                            return;
                        }
                        return;
                    case 823510221:
                        if (string.equals("MEDIA_STATUS")) {
                            JSONArray jSONArray2 = jSONObject.getJSONArray("status");
                            if (jSONArray2.length() > 0) {
                                JSONObject jSONObject2 = jSONArray2.getJSONObject(0);
                                boolean c4 = gkdVar3.c(optLong);
                                if ((gkdVar2.d() && !gkdVar2.c(optLong)) || (gkdVar.d() && !gkdVar.c(optLong))) {
                                    i = 1;
                                } else {
                                    i = 0;
                                }
                                if (!c4 && (m37Var = kjdVar.f) != null) {
                                    i2 = m37Var.b(jSONObject2, i);
                                } else {
                                    m37 m37Var2 = new m37(null, 0L, 0, 0.0d, 0, 0, 0L, 0L, 0.0d, false, null, 0, 0, null, 0, null, false, null, null, null, null);
                                    m37Var2.b(jSONObject2, 0);
                                    kjdVar.f = m37Var2;
                                    kjdVar.e = SystemClock.elapsedRealtime();
                                    i2 = 127;
                                }
                                if ((i2 & 1) != 0) {
                                    kjdVar.e = SystemClock.elapsedRealtime();
                                    kjdVar.i = -1;
                                    kjdVar.i();
                                }
                                if ((i2 & 2) != 0) {
                                    kjdVar.e = SystemClock.elapsedRealtime();
                                    kjdVar.i();
                                }
                                if ((i2 & 128) != 0) {
                                    kjdVar.e = SystemClock.elapsedRealtime();
                                }
                                if ((i2 & 4) != 0) {
                                    kjdVar.f();
                                }
                                if ((i2 & 8) != 0) {
                                    kjdVar.h();
                                }
                                if ((i2 & 16) != 0) {
                                    kjdVar.g();
                                }
                                if ((i2 & 32) != 0) {
                                    kjdVar.e = SystemClock.elapsedRealtime();
                                    bc9 bc9Var = kjdVar.h;
                                    if (bc9Var != null) {
                                        pe9 pe9Var = (pe9) bc9Var.b;
                                        Iterator it8 = pe9Var.h.iterator();
                                        if (!it8.hasNext()) {
                                            Iterator it9 = pe9Var.i.iterator();
                                            while (it9.hasNext()) {
                                                ((oe9) it9.next()).a();
                                            }
                                        } else {
                                            throw rw6.l(it8);
                                        }
                                    }
                                }
                                if ((i2 & 64) != 0) {
                                    kjdVar.e = SystemClock.elapsedRealtime();
                                    kjdVar.i();
                                }
                            } else {
                                kjdVar.f = null;
                                kjdVar.i();
                                kjdVar.f();
                                kjdVar.h();
                                kjdVar.g();
                            }
                            for (gkd gkdVar7 : list) {
                                gkdVar7.b(optLong, 0, null);
                            }
                            return;
                        }
                        return;
                    case 2107149050:
                        if (string.equals("QUEUE_ITEM_IDS")) {
                            kjdVar.r.b(optLong, 0, null);
                            kjdVar.e("QUEUE_ITEM_IDS", jSONObject);
                            if (kjdVar.h != null && (j = kjd.j(jSONObject.getJSONArray("itemIds"))) != null) {
                                Iterator it10 = ((pe9) kjdVar.h.b).i.iterator();
                                while (it10.hasNext()) {
                                    ((oe9) it10.next()).i(j);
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

    public final void p(oe9 oe9Var) {
        x1f.e("Must be called from the main thread.");
        if (oe9Var != null) {
            this.i.add(oe9Var);
        }
    }

    public final BasePendingResult q(vz6 vz6Var) {
        x1f.e("Must be called from the main thread.");
        if (!w()) {
            return t();
        }
        akd akdVar = new akd(this, vz6Var, (byte) 2);
        x(akdVar);
        return akdVar;
    }

    public final void r() {
        x1f.e("Must be called from the main thread.");
        int f = f();
        if (f != 4 && f != 2) {
            x1f.e("Must be called from the main thread.");
            if (!w()) {
                t();
                return;
            } else {
                x(new jgd(this, (byte) 6));
                return;
            }
        }
        x1f.e("Must be called from the main thread.");
        if (!w()) {
            t();
        } else {
            x(new jgd(this, (byte) 5));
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
        lpd lpdVar = this.f;
        if (lpdVar == null) {
            return;
        }
        x1f.e("Must be called from the main thread.");
        String str = this.c.b;
        ee1.b(str);
        synchronized (lpdVar.D) {
            lpdVar.D.put(str, this);
        }
        apb b = bpb.b();
        b.a = new kmd(lpdVar, str, this);
        b.d = (char) 8413;
        lpdVar.e(1, b.a());
        x1f.e("Must be called from the main thread.");
        if (!w()) {
            t();
        } else {
            x(new jgd(this, (byte) 0));
        }
    }

    public final void v(lpd lpdVar) {
        pe9 pe9Var;
        lpd lpdVar2 = this.f;
        if (lpdVar2 != lpdVar) {
            if (lpdVar2 != null) {
                this.c.m();
                this.e.b();
                x1f.e("Must be called from the main thread.");
                String str = this.c.b;
                if (!TextUtils.isEmpty(str)) {
                    synchronized (lpdVar2.D) {
                        pe9Var = (pe9) lpdVar2.D.remove(str);
                    }
                    apb b = bpb.b();
                    b.a = new kmd(lpdVar2, pe9Var, str);
                    b.d = (char) 8414;
                    lpdVar2.e(1, b.a());
                    this.d.b = null;
                    this.b.removeCallbacksAndMessages(null);
                } else {
                    te6.i("Channel namespace cannot be null or empty");
                    return;
                }
            }
            this.f = lpdVar;
            if (lpdVar != null) {
                this.d.b = lpdVar;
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

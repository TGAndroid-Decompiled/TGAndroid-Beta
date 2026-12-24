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
public final class lr9 {
    public static final sr6 k = new sr6("RemoteMediaClient", null);
    public final s1e c;
    public final g5e d;
    public final f67 e;
    public r7e f;
    public TaskCompletionSource g;
    public final CopyOnWriteArrayList h = new CopyOnWriteArrayList();
    public final CopyOnWriteArrayList i = new CopyOnWriteArrayList();
    public final ConcurrentHashMap j = new ConcurrentHashMap();
    public final Object a = new Object();
    public final rq9 b = new rq9(Looper.getMainLooper(), (byte) 3);

    static {
        String str = s1e.v;
    }

    public lr9(s1e s1eVar) {
        g5e g5eVar = new g5e(this);
        this.d = g5eVar;
        this.c = s1eVar;
        s1eVar.h = new vld(this, (byte) 6);
        s1eVar.c = g5eVar;
        ?? obj = new Object();
        obj.m = DesugarCollections.synchronizedSet(new HashSet());
        obj.b = new sr6("MediaQueue", null);
        obj.c = this;
        obj.d = new ArrayList();
        obj.e = new SparseIntArray();
        obj.g = new ArrayList();
        obj.h = new ArrayDeque(20);
        obj.i = new rq9(Looper.getMainLooper(), (byte) 3);
        obj.j = new z34(obj, (byte) 4);
        p(new o3g(obj, (byte) 1));
        obj.f = new p3g(obj);
        obj.a = obj.e();
        obj.d();
        this.e = obj;
    }

    public static ulb t() {
        ulb ulbVar = new ulb(null, (byte) 1);
        ulbVar.a(new o5e(new Status(17, null, null, null), (byte) 0));
        return ulbVar;
    }

    public static final void x(f6e f6eVar) {
        try {
            f6eVar.p();
        } catch (IllegalArgumentException e) {
            throw e;
        } catch (Throwable unused) {
            f6eVar.a(new o5e(new Status(2100, null, null, null), (byte) 1));
        }
    }

    public final long a() {
        long o;
        synchronized (this.a) {
            zkf.e("Must be called from the main thread.");
            o = this.c.o();
        }
        return o;
    }

    public final int b() {
        int i;
        synchronized (this.a) {
            zkf.e("Must be called from the main thread.");
            td7 e = e();
            if (e != null) {
                i = e.f;
            } else {
                i = 0;
            }
        }
        return i;
    }

    public final p77 c() {
        zkf.e("Must be called from the main thread.");
        td7 e = e();
        if (e == null) {
            return null;
        }
        Integer num = (Integer) e.R.get(e.x);
        if (num == null) {
            return null;
        }
        return (p77) e.K.get(num.intValue());
    }

    public final MediaInfo d() {
        MediaInfo mediaInfo;
        synchronized (this.a) {
            zkf.e("Must be called from the main thread.");
            td7 td7Var = this.c.f;
            if (td7Var == null) {
                mediaInfo = null;
            } else {
                mediaInfo = td7Var.a;
            }
        }
        return mediaInfo;
    }

    public final td7 e() {
        td7 td7Var;
        synchronized (this.a) {
            zkf.e("Must be called from the main thread.");
            td7Var = this.c.f;
        }
        return td7Var;
    }

    public final int f() {
        int i;
        synchronized (this.a) {
            zkf.e("Must be called from the main thread.");
            td7 e = e();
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
            zkf.e("Must be called from the main thread.");
            td7 td7Var = this.c.f;
            if (td7Var == null) {
                mediaInfo = null;
            } else {
                mediaInfo = td7Var.a;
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
        zkf.e("Must be called from the main thread.");
        if (!i()) {
            zkf.e("Must be called from the main thread.");
            td7 e = e();
            if ((e == null || e.e != 5) && !m() && !l() && !k()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final boolean i() {
        zkf.e("Must be called from the main thread.");
        td7 e = e();
        if (e != null && e.e == 4) {
            return true;
        }
        return false;
    }

    public final boolean j() {
        zkf.e("Must be called from the main thread.");
        MediaInfo d = d();
        if (d != null && d.b == 2) {
            return true;
        }
        return false;
    }

    public final boolean k() {
        zkf.e("Must be called from the main thread.");
        td7 e = e();
        if (e != null && e.x != 0) {
            return true;
        }
        return false;
    }

    public final boolean l() {
        zkf.e("Must be called from the main thread.");
        td7 e = e();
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
        zkf.e("Must be called from the main thread.");
        td7 e = e();
        if (e != null && e.e == 2) {
            return true;
        }
        return false;
    }

    public final boolean n() {
        zkf.e("Must be called from the main thread.");
        td7 e = e();
        if (e != null && e.L) {
            return true;
        }
        return false;
    }

    public final void o(String str) {
        char c;
        int i;
        int i2;
        td7 td7Var;
        int[] j;
        s1e s1eVar = this.c;
        o2e o2eVar = s1eVar.o;
        o2e o2eVar2 = s1eVar.n;
        o2e o2eVar3 = s1eVar.j;
        List<o2e> list = s1eVar.d;
        sr6 sr6Var = s1eVar.a;
        sr6Var.b("message received: %s", str);
        String str2 = sr6Var.a;
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString("type");
            long optLong = jSONObject.optLong("requestId", -1L);
            c = 1;
            try {
                switch (string.hashCode()) {
                    case -1830647528:
                        if (string.equals("LOAD_CANCELLED")) {
                            o2eVar3.b(optLong, 2101, s1e.c(jSONObject));
                            return;
                        }
                        return;
                    case -1790231854:
                        if (string.equals("QUEUE_ITEMS")) {
                            s1eVar.s.b(optLong, 0, null);
                            s1eVar.e("QUEUE_ITEMS", jSONObject);
                            if (s1eVar.h != null) {
                                JSONArray jSONArray = jSONObject.getJSONArray("items");
                                p77[] p77VarArr = new p77[jSONArray.length()];
                                for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                                    p77VarArr[i3] = new up4(jSONArray.getJSONObject(i3)).x();
                                }
                                Iterator it = ((lr9) s1eVar.h.b).i.iterator();
                                while (it.hasNext()) {
                                    ((kr9) it.next()).k(p77VarArr);
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    case -1125000185:
                        if (string.equals("INVALID_REQUEST")) {
                            Log.w(str2, sr6Var.d("received unexpected error: Invalid Request.", new Object[0]));
                            for (o2e o2eVar4 : list) {
                                o2eVar4.b(optLong, 2001, s1e.c(jSONObject));
                            }
                            return;
                        }
                        return;
                    case -262628938:
                        if (string.equals("LOAD_FAILED")) {
                            o2eVar3.b(optLong, 2100, s1e.c(jSONObject));
                            return;
                        }
                        return;
                    case 66247144:
                        if (string.equals("ERROR")) {
                            for (o2e o2eVar5 : list) {
                                o2eVar5.b(optLong, 2100, s1e.c(jSONObject));
                            }
                            if (s1eVar.h != null) {
                                MediaError b = MediaError.b(jSONObject);
                                Iterator it2 = ((lr9) s1eVar.h.b).i.iterator();
                                while (it2.hasNext()) {
                                    ((kr9) it2.next()).b(b);
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    case 154411710:
                        if (string.equals("QUEUE_CHANGE")) {
                            s1eVar.t.b(optLong, 0, null);
                            s1eVar.e("QUEUE_CHANGE", jSONObject);
                            if (s1eVar.h != null) {
                                String string2 = jSONObject.getString("changeType");
                                int[] j2 = s1e.j(jSONObject.getJSONArray("itemIds"));
                                int optInt = jSONObject.optInt("insertBefore", 0);
                                if (j2 != null) {
                                    switch (string2.hashCode()) {
                                        case -2130463047:
                                            if (string2.equals("INSERT")) {
                                                Iterator it3 = ((lr9) s1eVar.h.b).i.iterator();
                                                while (it3.hasNext()) {
                                                    ((kr9) it3.next()).j(j2, optInt);
                                                }
                                                return;
                                            }
                                            return;
                                        case -1881281404:
                                            if (string2.equals("REMOVE")) {
                                                Iterator it4 = ((lr9) s1eVar.h.b).i.iterator();
                                                while (it4.hasNext()) {
                                                    ((kr9) it4.next()).l(j2);
                                                }
                                                return;
                                            }
                                            return;
                                        case -1785516855:
                                            if (string2.equals("UPDATE")) {
                                                int[] j3 = s1e.j(jSONObject.getJSONArray("itemIds"));
                                                zkf.i(j3, "A list of item IDs is expected in a QUEUE UPDATE message.");
                                                JSONArray optJSONArray = jSONObject.optJSONArray("reorderItemIds");
                                                if (optJSONArray != null) {
                                                    ArrayList c2 = vg1.c(j3);
                                                    int optInt2 = jSONObject.optInt("insertBefore", 0);
                                                    int[] j4 = s1e.j(optJSONArray);
                                                    zkf.h(j4);
                                                    ArrayList c3 = vg1.c(j4);
                                                    Iterator it5 = ((lr9) s1eVar.h.b).i.iterator();
                                                    while (it5.hasNext()) {
                                                        ((kr9) it5.next()).m(c2, c3, optInt2);
                                                    }
                                                    return;
                                                }
                                                Iterator it6 = ((lr9) s1eVar.h.b).i.iterator();
                                                while (it6.hasNext()) {
                                                    ((kr9) it6.next()).i(j3);
                                                }
                                                return;
                                            }
                                            return;
                                        case 1122976047:
                                            if (string2.equals("ITEMS_CHANGE")) {
                                                Iterator it7 = ((lr9) s1eVar.h.b).i.iterator();
                                                while (it7.hasNext()) {
                                                    ((kr9) it7.next()).n(j2);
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
                            Log.w(str2, sr6Var.d("received unexpected error: Invalid Player State.", new Object[0]));
                            for (o2e o2eVar6 : list) {
                                o2eVar6.b(optLong, 2100, s1e.c(jSONObject));
                            }
                            return;
                        }
                        return;
                    case 823510221:
                        if (string.equals("MEDIA_STATUS")) {
                            JSONArray jSONArray2 = jSONObject.getJSONArray("status");
                            if (jSONArray2.length() > 0) {
                                JSONObject jSONObject2 = jSONArray2.getJSONObject(0);
                                boolean c4 = o2eVar3.c(optLong);
                                if ((o2eVar2.d() && !o2eVar2.c(optLong)) || (o2eVar.d() && !o2eVar.c(optLong))) {
                                    i = 1;
                                } else {
                                    i = 0;
                                }
                                if (!c4 && (td7Var = s1eVar.f) != null) {
                                    i2 = td7Var.b(jSONObject2, i);
                                } else {
                                    td7 td7Var2 = new td7(null, 0L, 0, 0.0d, 0, 0, 0L, 0L, 0.0d, false, null, 0, 0, null, 0, null, false, null, null, null, null);
                                    td7Var2.b(jSONObject2, 0);
                                    s1eVar.f = td7Var2;
                                    s1eVar.e = SystemClock.elapsedRealtime();
                                    i2 = 127;
                                }
                                if ((i2 & 1) != 0) {
                                    s1eVar.e = SystemClock.elapsedRealtime();
                                    s1eVar.i = -1;
                                    s1eVar.i();
                                }
                                if ((i2 & 2) != 0) {
                                    s1eVar.e = SystemClock.elapsedRealtime();
                                    s1eVar.i();
                                }
                                if ((i2 & 128) != 0) {
                                    s1eVar.e = SystemClock.elapsedRealtime();
                                }
                                if ((i2 & 4) != 0) {
                                    s1eVar.f();
                                }
                                if ((i2 & 8) != 0) {
                                    s1eVar.h();
                                }
                                if ((i2 & 16) != 0) {
                                    s1eVar.g();
                                }
                                if ((i2 & 32) != 0) {
                                    s1eVar.e = SystemClock.elapsedRealtime();
                                    vld vldVar = s1eVar.h;
                                    if (vldVar != null) {
                                        lr9 lr9Var = (lr9) vldVar.b;
                                        Iterator it8 = lr9Var.h.iterator();
                                        if (!it8.hasNext()) {
                                            Iterator it9 = lr9Var.i.iterator();
                                            while (it9.hasNext()) {
                                                ((kr9) it9.next()).a();
                                            }
                                        } else {
                                            throw yz6.j(it8);
                                        }
                                    }
                                }
                                if ((i2 & 64) != 0) {
                                    s1eVar.e = SystemClock.elapsedRealtime();
                                    s1eVar.i();
                                }
                            } else {
                                s1eVar.f = null;
                                s1eVar.i();
                                s1eVar.f();
                                s1eVar.h();
                                s1eVar.g();
                            }
                            for (o2e o2eVar7 : list) {
                                o2eVar7.b(optLong, 0, null);
                            }
                            return;
                        }
                        return;
                    case 2107149050:
                        if (string.equals("QUEUE_ITEM_IDS")) {
                            s1eVar.r.b(optLong, 0, null);
                            s1eVar.e("QUEUE_ITEM_IDS", jSONObject);
                            if (s1eVar.h != null && (j = s1e.j(jSONObject.getJSONArray("itemIds"))) != null) {
                                Iterator it10 = ((lr9) s1eVar.h.b).i.iterator();
                                while (it10.hasNext()) {
                                    ((kr9) it10.next()).i(j);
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
                Log.w(str2, sr6Var.d("Message is malformed (%s); ignoring: %s", objArr));
            }
        } catch (JSONException e2) {
            e = e2;
            c = 1;
        }
    }

    public final void p(kr9 kr9Var) {
        zkf.e("Must be called from the main thread.");
        if (kr9Var != null) {
            this.i.add(kr9Var);
        }
    }

    public final BasePendingResult q(ca7 ca7Var) {
        zkf.e("Must be called from the main thread.");
        if (!w()) {
            return t();
        }
        i2e i2eVar = new i2e(this, ca7Var, (byte) 2);
        x(i2eVar);
        return i2eVar;
    }

    public final void r() {
        zkf.e("Must be called from the main thread.");
        int f = f();
        if (f != 4 && f != 2) {
            zkf.e("Must be called from the main thread.");
            if (!w()) {
                t();
                return;
            } else {
                x(new vyd(this, (byte) 6));
                return;
            }
        }
        zkf.e("Must be called from the main thread.");
        if (!w()) {
            t();
        } else {
            x(new vyd(this, (byte) 5));
        }
    }

    public final int s() {
        p77 c;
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
        r7e r7eVar = this.f;
        if (r7eVar == null) {
            return;
        }
        zkf.e("Must be called from the main thread.");
        String str = this.c.b;
        vg1.b(str);
        synchronized (r7eVar.D) {
            r7eVar.D.put(str, this);
        }
        f4c b = g4c.b();
        b.a = new r4e(r7eVar, str, this);
        b.d = (char) 8413;
        r7eVar.e(1, b.a());
        zkf.e("Must be called from the main thread.");
        if (!w()) {
            t();
        } else {
            x(new vyd(this, (byte) 0));
        }
    }

    public final void v(r7e r7eVar) {
        lr9 lr9Var;
        r7e r7eVar2 = this.f;
        if (r7eVar2 != r7eVar) {
            if (r7eVar2 != null) {
                this.c.m();
                this.e.c();
                zkf.e("Must be called from the main thread.");
                String str = this.c.b;
                if (!TextUtils.isEmpty(str)) {
                    synchronized (r7eVar2.D) {
                        lr9Var = (lr9) r7eVar2.D.remove(str);
                    }
                    f4c b = g4c.b();
                    b.a = new r4e(r7eVar2, lr9Var, str);
                    b.d = (char) 8414;
                    r7eVar2.e(1, b.a());
                    this.d.b = null;
                    this.b.removeCallbacksAndMessages(null);
                } else {
                    wo6.j("Channel namespace cannot be null or empty");
                    return;
                }
            }
            this.f = r7eVar;
            if (r7eVar != null) {
                this.d.b = r7eVar;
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

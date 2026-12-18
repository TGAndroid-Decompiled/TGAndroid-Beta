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
public final class tp9 {
    public static final jq6 k = new jq6("RemoteMediaClient", null);
    public final ezd c;
    public final r2e d;
    public final t47 e;
    public c5e f;
    public TaskCompletionSource g;
    public final CopyOnWriteArrayList h = new CopyOnWriteArrayList();
    public final CopyOnWriteArrayList i = new CopyOnWriteArrayList();
    public final ConcurrentHashMap j = new ConcurrentHashMap();
    public final Object a = new Object();
    public final yo9 b = new yo9(Looper.getMainLooper(), (byte) 3);

    static {
        String str = ezd.v;
    }

    public tp9(ezd ezdVar) {
        r2e r2eVar = new r2e(this);
        this.d = r2eVar;
        this.c = ezdVar;
        ezdVar.h = new grd(this, (byte) 5);
        ezdVar.c = r2eVar;
        ?? obj = new Object();
        obj.m = DesugarCollections.synchronizedSet(new HashSet());
        obj.b = new jq6("MediaQueue", null);
        obj.c = this;
        obj.d = new ArrayList();
        obj.e = new SparseIntArray();
        obj.g = new ArrayList();
        obj.h = new ArrayDeque(20);
        obj.i = new yo9(Looper.getMainLooper(), (byte) 3);
        obj.j = new r24(obj, (byte) 4);
        p(new c1g(obj, (byte) 1));
        obj.f = new d1g(obj);
        obj.a = obj.e();
        obj.d();
        this.e = obj;
    }

    public static wjb t() {
        wjb wjbVar = new wjb(null, (byte) 1);
        wjbVar.a(new z2e(new Status(17, null, null, null), (byte) 0));
        return wjbVar;
    }

    public static final void x(q3e q3eVar) {
        try {
            q3eVar.p();
        } catch (IllegalArgumentException e) {
            throw e;
        } catch (Throwable unused) {
            q3eVar.a(new z2e(new Status(2100, null, null, null), (byte) 1));
        }
    }

    public final long a() {
        long o;
        synchronized (this.a) {
            mif.e("Must be called from the main thread.");
            o = this.c.o();
        }
        return o;
    }

    public final int b() {
        int i;
        synchronized (this.a) {
            mif.e("Must be called from the main thread.");
            gc7 e = e();
            if (e != null) {
                i = e.f;
            } else {
                i = 0;
            }
        }
        return i;
    }

    public final d67 c() {
        mif.e("Must be called from the main thread.");
        gc7 e = e();
        if (e == null) {
            return null;
        }
        Integer num = (Integer) e.R.get(e.x);
        if (num == null) {
            return null;
        }
        return (d67) e.K.get(num.intValue());
    }

    public final MediaInfo d() {
        MediaInfo mediaInfo;
        synchronized (this.a) {
            mif.e("Must be called from the main thread.");
            gc7 gc7Var = this.c.f;
            if (gc7Var == null) {
                mediaInfo = null;
            } else {
                mediaInfo = gc7Var.a;
            }
        }
        return mediaInfo;
    }

    public final gc7 e() {
        gc7 gc7Var;
        synchronized (this.a) {
            mif.e("Must be called from the main thread.");
            gc7Var = this.c.f;
        }
        return gc7Var;
    }

    public final int f() {
        int i;
        synchronized (this.a) {
            mif.e("Must be called from the main thread.");
            gc7 e = e();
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
            mif.e("Must be called from the main thread.");
            gc7 gc7Var = this.c.f;
            if (gc7Var == null) {
                mediaInfo = null;
            } else {
                mediaInfo = gc7Var.a;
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
        mif.e("Must be called from the main thread.");
        if (!i()) {
            mif.e("Must be called from the main thread.");
            gc7 e = e();
            if ((e == null || e.e != 5) && !m() && !l() && !k()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final boolean i() {
        mif.e("Must be called from the main thread.");
        gc7 e = e();
        if (e != null && e.e == 4) {
            return true;
        }
        return false;
    }

    public final boolean j() {
        mif.e("Must be called from the main thread.");
        MediaInfo d = d();
        if (d != null && d.b == 2) {
            return true;
        }
        return false;
    }

    public final boolean k() {
        mif.e("Must be called from the main thread.");
        gc7 e = e();
        if (e != null && e.x != 0) {
            return true;
        }
        return false;
    }

    public final boolean l() {
        mif.e("Must be called from the main thread.");
        gc7 e = e();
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
        mif.e("Must be called from the main thread.");
        gc7 e = e();
        if (e != null && e.e == 2) {
            return true;
        }
        return false;
    }

    public final boolean n() {
        mif.e("Must be called from the main thread.");
        gc7 e = e();
        if (e != null && e.L) {
            return true;
        }
        return false;
    }

    public final void o(String str) {
        char c;
        int i;
        int i2;
        gc7 gc7Var;
        int[] j;
        ezd ezdVar = this.c;
        a0e a0eVar = ezdVar.o;
        a0e a0eVar2 = ezdVar.n;
        a0e a0eVar3 = ezdVar.j;
        List<a0e> list = ezdVar.d;
        jq6 jq6Var = ezdVar.a;
        jq6Var.b("message received: %s", str);
        String str2 = jq6Var.a;
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString("type");
            long optLong = jSONObject.optLong("requestId", -1L);
            c = 1;
            try {
                switch (string.hashCode()) {
                    case -1830647528:
                        if (string.equals("LOAD_CANCELLED")) {
                            a0eVar3.b(optLong, 2101, ezd.c(jSONObject));
                            return;
                        }
                        return;
                    case -1790231854:
                        if (string.equals("QUEUE_ITEMS")) {
                            ezdVar.s.b(optLong, 0, null);
                            ezdVar.e("QUEUE_ITEMS", jSONObject);
                            if (ezdVar.h != null) {
                                JSONArray jSONArray = jSONObject.getJSONArray("items");
                                d67[] d67VarArr = new d67[jSONArray.length()];
                                for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                                    d67VarArr[i3] = new br4(jSONArray.getJSONObject(i3)).y();
                                }
                                Iterator it = ((tp9) ezdVar.h.b).i.iterator();
                                while (it.hasNext()) {
                                    ((sp9) it.next()).k(d67VarArr);
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    case -1125000185:
                        if (string.equals("INVALID_REQUEST")) {
                            Log.w(str2, jq6Var.d("received unexpected error: Invalid Request.", new Object[0]));
                            for (a0e a0eVar4 : list) {
                                a0eVar4.b(optLong, 2001, ezd.c(jSONObject));
                            }
                            return;
                        }
                        return;
                    case -262628938:
                        if (string.equals("LOAD_FAILED")) {
                            a0eVar3.b(optLong, 2100, ezd.c(jSONObject));
                            return;
                        }
                        return;
                    case 66247144:
                        if (string.equals("ERROR")) {
                            for (a0e a0eVar5 : list) {
                                a0eVar5.b(optLong, 2100, ezd.c(jSONObject));
                            }
                            if (ezdVar.h != null) {
                                MediaError b = MediaError.b(jSONObject);
                                Iterator it2 = ((tp9) ezdVar.h.b).i.iterator();
                                while (it2.hasNext()) {
                                    ((sp9) it2.next()).b(b);
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    case 154411710:
                        if (string.equals("QUEUE_CHANGE")) {
                            ezdVar.t.b(optLong, 0, null);
                            ezdVar.e("QUEUE_CHANGE", jSONObject);
                            if (ezdVar.h != null) {
                                String string2 = jSONObject.getString("changeType");
                                int[] j2 = ezd.j(jSONObject.getJSONArray("itemIds"));
                                int optInt = jSONObject.optInt("insertBefore", 0);
                                if (j2 != null) {
                                    switch (string2.hashCode()) {
                                        case -2130463047:
                                            if (string2.equals("INSERT")) {
                                                Iterator it3 = ((tp9) ezdVar.h.b).i.iterator();
                                                while (it3.hasNext()) {
                                                    ((sp9) it3.next()).j(j2, optInt);
                                                }
                                                return;
                                            }
                                            return;
                                        case -1881281404:
                                            if (string2.equals("REMOVE")) {
                                                Iterator it4 = ((tp9) ezdVar.h.b).i.iterator();
                                                while (it4.hasNext()) {
                                                    ((sp9) it4.next()).l(j2);
                                                }
                                                return;
                                            }
                                            return;
                                        case -1785516855:
                                            if (string2.equals("UPDATE")) {
                                                int[] j3 = ezd.j(jSONObject.getJSONArray("itemIds"));
                                                mif.i(j3, "A list of item IDs is expected in a QUEUE UPDATE message.");
                                                JSONArray optJSONArray = jSONObject.optJSONArray("reorderItemIds");
                                                if (optJSONArray != null) {
                                                    ArrayList c2 = vf1.c(j3);
                                                    int optInt2 = jSONObject.optInt("insertBefore", 0);
                                                    int[] j4 = ezd.j(optJSONArray);
                                                    mif.h(j4);
                                                    ArrayList c3 = vf1.c(j4);
                                                    Iterator it5 = ((tp9) ezdVar.h.b).i.iterator();
                                                    while (it5.hasNext()) {
                                                        ((sp9) it5.next()).m(c2, c3, optInt2);
                                                    }
                                                    return;
                                                }
                                                Iterator it6 = ((tp9) ezdVar.h.b).i.iterator();
                                                while (it6.hasNext()) {
                                                    ((sp9) it6.next()).i(j3);
                                                }
                                                return;
                                            }
                                            return;
                                        case 1122976047:
                                            if (string2.equals("ITEMS_CHANGE")) {
                                                Iterator it7 = ((tp9) ezdVar.h.b).i.iterator();
                                                while (it7.hasNext()) {
                                                    ((sp9) it7.next()).n(j2);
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
                            Log.w(str2, jq6Var.d("received unexpected error: Invalid Player State.", new Object[0]));
                            for (a0e a0eVar6 : list) {
                                a0eVar6.b(optLong, 2100, ezd.c(jSONObject));
                            }
                            return;
                        }
                        return;
                    case 823510221:
                        if (string.equals("MEDIA_STATUS")) {
                            JSONArray jSONArray2 = jSONObject.getJSONArray("status");
                            if (jSONArray2.length() > 0) {
                                JSONObject jSONObject2 = jSONArray2.getJSONObject(0);
                                boolean c4 = a0eVar3.c(optLong);
                                if ((a0eVar2.d() && !a0eVar2.c(optLong)) || (a0eVar.d() && !a0eVar.c(optLong))) {
                                    i = 1;
                                } else {
                                    i = 0;
                                }
                                if (!c4 && (gc7Var = ezdVar.f) != null) {
                                    i2 = gc7Var.b(jSONObject2, i);
                                } else {
                                    gc7 gc7Var2 = new gc7(null, 0L, 0, 0.0d, 0, 0, 0L, 0L, 0.0d, false, null, 0, 0, null, 0, null, false, null, null, null, null);
                                    gc7Var2.b(jSONObject2, 0);
                                    ezdVar.f = gc7Var2;
                                    ezdVar.e = SystemClock.elapsedRealtime();
                                    i2 = 127;
                                }
                                if ((i2 & 1) != 0) {
                                    ezdVar.e = SystemClock.elapsedRealtime();
                                    ezdVar.i = -1;
                                    ezdVar.i();
                                }
                                if ((i2 & 2) != 0) {
                                    ezdVar.e = SystemClock.elapsedRealtime();
                                    ezdVar.i();
                                }
                                if ((i2 & 128) != 0) {
                                    ezdVar.e = SystemClock.elapsedRealtime();
                                }
                                if ((i2 & 4) != 0) {
                                    ezdVar.f();
                                }
                                if ((i2 & 8) != 0) {
                                    ezdVar.h();
                                }
                                if ((i2 & 16) != 0) {
                                    ezdVar.g();
                                }
                                if ((i2 & 32) != 0) {
                                    ezdVar.e = SystemClock.elapsedRealtime();
                                    grd grdVar = ezdVar.h;
                                    if (grdVar != null) {
                                        tp9 tp9Var = (tp9) grdVar.b;
                                        Iterator it8 = tp9Var.h.iterator();
                                        if (!it8.hasNext()) {
                                            Iterator it9 = tp9Var.i.iterator();
                                            while (it9.hasNext()) {
                                                ((sp9) it9.next()).a();
                                            }
                                        } else {
                                            throw ny6.j(it8);
                                        }
                                    }
                                }
                                if ((i2 & 64) != 0) {
                                    ezdVar.e = SystemClock.elapsedRealtime();
                                    ezdVar.i();
                                }
                            } else {
                                ezdVar.f = null;
                                ezdVar.i();
                                ezdVar.f();
                                ezdVar.h();
                                ezdVar.g();
                            }
                            for (a0e a0eVar7 : list) {
                                a0eVar7.b(optLong, 0, null);
                            }
                            return;
                        }
                        return;
                    case 2107149050:
                        if (string.equals("QUEUE_ITEM_IDS")) {
                            ezdVar.r.b(optLong, 0, null);
                            ezdVar.e("QUEUE_ITEM_IDS", jSONObject);
                            if (ezdVar.h != null && (j = ezd.j(jSONObject.getJSONArray("itemIds"))) != null) {
                                Iterator it10 = ((tp9) ezdVar.h.b).i.iterator();
                                while (it10.hasNext()) {
                                    ((sp9) it10.next()).i(j);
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
                Log.w(str2, jq6Var.d("Message is malformed (%s); ignoring: %s", objArr));
            }
        } catch (JSONException e2) {
            e = e2;
            c = 1;
        }
    }

    public final void p(sp9 sp9Var) {
        mif.e("Must be called from the main thread.");
        if (sp9Var != null) {
            this.i.add(sp9Var);
        }
    }

    public final BasePendingResult q(q87 q87Var) {
        mif.e("Must be called from the main thread.");
        if (!w()) {
            return t();
        }
        uzd uzdVar = new uzd(this, q87Var, (byte) 2);
        x(uzdVar);
        return uzdVar;
    }

    public final void r() {
        mif.e("Must be called from the main thread.");
        int f = f();
        if (f != 4 && f != 2) {
            mif.e("Must be called from the main thread.");
            if (!w()) {
                t();
                return;
            } else {
                x(new hwd(this, (byte) 6));
                return;
            }
        }
        mif.e("Must be called from the main thread.");
        if (!w()) {
            t();
        } else {
            x(new hwd(this, (byte) 5));
        }
    }

    public final int s() {
        d67 c;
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
        c5e c5eVar = this.f;
        if (c5eVar == null) {
            return;
        }
        mif.e("Must be called from the main thread.");
        String str = this.c.b;
        vf1.b(str);
        synchronized (c5eVar.D) {
            c5eVar.D.put(str, this);
        }
        e2c b = f2c.b();
        b.a = new d2e(c5eVar, str, this);
        b.d = (char) 8413;
        c5eVar.e(1, b.a());
        mif.e("Must be called from the main thread.");
        if (!w()) {
            t();
        } else {
            x(new hwd(this, (byte) 0));
        }
    }

    public final void v(c5e c5eVar) {
        tp9 tp9Var;
        c5e c5eVar2 = this.f;
        if (c5eVar2 != c5eVar) {
            if (c5eVar2 != null) {
                this.c.m();
                this.e.c();
                mif.e("Must be called from the main thread.");
                String str = this.c.b;
                if (!TextUtils.isEmpty(str)) {
                    synchronized (c5eVar2.D) {
                        tp9Var = (tp9) c5eVar2.D.remove(str);
                    }
                    e2c b = f2c.b();
                    b.a = new d2e(c5eVar2, tp9Var, str);
                    b.d = (char) 8414;
                    c5eVar2.e(1, b.a());
                    this.d.b = null;
                    this.b.removeCallbacksAndMessages(null);
                } else {
                    nn6.k("Channel namespace cannot be null or empty");
                    return;
                }
            }
            this.f = c5eVar;
            if (c5eVar != null) {
                this.d.b = c5eVar;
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

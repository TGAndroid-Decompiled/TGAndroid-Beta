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
public final class fr9 {
    public static final lr6 k = new lr6("RemoteMediaClient", null);
    public final zkf c;
    public final nof d;
    public final y57 e;
    public yqf f;
    public TaskCompletionSource g;
    public final CopyOnWriteArrayList h = new CopyOnWriteArrayList();
    public final CopyOnWriteArrayList i = new CopyOnWriteArrayList();
    public final ConcurrentHashMap j = new ConcurrentHashMap();
    public final Object a = new Object();
    public final lq9 b = new lq9(Looper.getMainLooper(), (byte) 3);

    static {
        String str = zkf.v;
    }

    public fr9(zkf zkfVar) {
        nof nofVar = new nof(this);
        this.d = nofVar;
        this.c = zkfVar;
        zkfVar.h = new g9a(this, (byte) 22);
        zkfVar.c = nofVar;
        ?? obj = new Object();
        obj.m = DesugarCollections.synchronizedSet(new HashSet());
        obj.b = new lr6("MediaQueue", null);
        obj.c = this;
        obj.d = new ArrayList();
        obj.e = new SparseIntArray();
        obj.g = new ArrayList();
        obj.h = new ArrayDeque(20);
        obj.i = new lq9(Looper.getMainLooper(), (byte) 3);
        obj.j = new u34(obj, (byte) 4);
        p(new umh(obj, (byte) 1));
        obj.f = new vmh(obj);
        obj.a = obj.e();
        obj.d();
        this.e = obj;
    }

    public static nlb t() {
        nlb nlbVar = new nlb(null, (byte) 1);
        nlbVar.a(new vof(new Status(17, null, null, null), (byte) 0));
        return nlbVar;
    }

    public static final void x(mpf mpfVar) {
        try {
            mpfVar.p();
        } catch (IllegalArgumentException e) {
            throw e;
        } catch (Throwable unused) {
            mpfVar.a(new vof(new Status(2100, null, null, null), (byte) 1));
        }
    }

    public final long a() {
        long o;
        synchronized (this.a) {
            g4h.e("Must be called from the main thread.");
            o = this.c.o();
        }
        return o;
    }

    public final int b() {
        int i;
        synchronized (this.a) {
            g4h.e("Must be called from the main thread.");
            ld7 e = e();
            if (e != null) {
                i = e.f;
            } else {
                i = 0;
            }
        }
        return i;
    }

    public final i77 c() {
        g4h.e("Must be called from the main thread.");
        ld7 e = e();
        if (e == null) {
            return null;
        }
        Integer num = (Integer) e.R.get(e.x);
        if (num == null) {
            return null;
        }
        return (i77) e.K.get(num.intValue());
    }

    public final MediaInfo d() {
        MediaInfo mediaInfo;
        synchronized (this.a) {
            g4h.e("Must be called from the main thread.");
            ld7 ld7Var = this.c.f;
            if (ld7Var == null) {
                mediaInfo = null;
            } else {
                mediaInfo = ld7Var.a;
            }
        }
        return mediaInfo;
    }

    public final ld7 e() {
        ld7 ld7Var;
        synchronized (this.a) {
            g4h.e("Must be called from the main thread.");
            ld7Var = this.c.f;
        }
        return ld7Var;
    }

    public final int f() {
        int i;
        synchronized (this.a) {
            g4h.e("Must be called from the main thread.");
            ld7 e = e();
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
            g4h.e("Must be called from the main thread.");
            ld7 ld7Var = this.c.f;
            if (ld7Var == null) {
                mediaInfo = null;
            } else {
                mediaInfo = ld7Var.a;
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
        g4h.e("Must be called from the main thread.");
        if (!i()) {
            g4h.e("Must be called from the main thread.");
            ld7 e = e();
            if ((e == null || e.e != 5) && !m() && !l() && !k()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final boolean i() {
        g4h.e("Must be called from the main thread.");
        ld7 e = e();
        if (e != null && e.e == 4) {
            return true;
        }
        return false;
    }

    public final boolean j() {
        g4h.e("Must be called from the main thread.");
        MediaInfo d = d();
        if (d != null && d.b == 2) {
            return true;
        }
        return false;
    }

    public final boolean k() {
        g4h.e("Must be called from the main thread.");
        ld7 e = e();
        if (e != null && e.x != 0) {
            return true;
        }
        return false;
    }

    public final boolean l() {
        g4h.e("Must be called from the main thread.");
        ld7 e = e();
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
        g4h.e("Must be called from the main thread.");
        ld7 e = e();
        if (e != null && e.e == 2) {
            return true;
        }
        return false;
    }

    public final boolean n() {
        g4h.e("Must be called from the main thread.");
        ld7 e = e();
        if (e != null && e.L) {
            return true;
        }
        return false;
    }

    public final void o(String str) {
        char c;
        int i;
        int i2;
        ld7 ld7Var;
        int[] j;
        zkf zkfVar = this.c;
        vlf vlfVar = zkfVar.o;
        vlf vlfVar2 = zkfVar.n;
        vlf vlfVar3 = zkfVar.j;
        List<vlf> list = zkfVar.d;
        lr6 lr6Var = zkfVar.a;
        lr6Var.b("message received: %s", str);
        String str2 = lr6Var.a;
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString("type");
            long optLong = jSONObject.optLong("requestId", -1L);
            c = 1;
            try {
                switch (string.hashCode()) {
                    case -1830647528:
                        if (string.equals("LOAD_CANCELLED")) {
                            vlfVar3.b(optLong, 2101, zkf.c(jSONObject));
                            return;
                        }
                        return;
                    case -1790231854:
                        if (string.equals("QUEUE_ITEMS")) {
                            zkfVar.s.b(optLong, 0, null);
                            zkfVar.e("QUEUE_ITEMS", jSONObject);
                            if (zkfVar.h != null) {
                                JSONArray jSONArray = jSONObject.getJSONArray("items");
                                i77[] i77VarArr = new i77[jSONArray.length()];
                                for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                                    i77VarArr[i3] = new zo4(jSONArray.getJSONObject(i3)).C();
                                }
                                Iterator it = ((fr9) zkfVar.h.b).i.iterator();
                                while (it.hasNext()) {
                                    ((er9) it.next()).k(i77VarArr);
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    case -1125000185:
                        if (string.equals("INVALID_REQUEST")) {
                            Log.w(str2, lr6Var.d("received unexpected error: Invalid Request.", new Object[0]));
                            for (vlf vlfVar4 : list) {
                                vlfVar4.b(optLong, 2001, zkf.c(jSONObject));
                            }
                            return;
                        }
                        return;
                    case -262628938:
                        if (string.equals("LOAD_FAILED")) {
                            vlfVar3.b(optLong, 2100, zkf.c(jSONObject));
                            return;
                        }
                        return;
                    case 66247144:
                        if (string.equals("ERROR")) {
                            for (vlf vlfVar5 : list) {
                                vlfVar5.b(optLong, 2100, zkf.c(jSONObject));
                            }
                            if (zkfVar.h != null) {
                                MediaError b = MediaError.b(jSONObject);
                                Iterator it2 = ((fr9) zkfVar.h.b).i.iterator();
                                while (it2.hasNext()) {
                                    ((er9) it2.next()).b(b);
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    case 154411710:
                        if (string.equals("QUEUE_CHANGE")) {
                            zkfVar.t.b(optLong, 0, null);
                            zkfVar.e("QUEUE_CHANGE", jSONObject);
                            if (zkfVar.h != null) {
                                String string2 = jSONObject.getString("changeType");
                                int[] j2 = zkf.j(jSONObject.getJSONArray("itemIds"));
                                int optInt = jSONObject.optInt("insertBefore", 0);
                                if (j2 != null) {
                                    switch (string2.hashCode()) {
                                        case -2130463047:
                                            if (string2.equals("INSERT")) {
                                                Iterator it3 = ((fr9) zkfVar.h.b).i.iterator();
                                                while (it3.hasNext()) {
                                                    ((er9) it3.next()).j(j2, optInt);
                                                }
                                                return;
                                            }
                                            return;
                                        case -1881281404:
                                            if (string2.equals("REMOVE")) {
                                                Iterator it4 = ((fr9) zkfVar.h.b).i.iterator();
                                                while (it4.hasNext()) {
                                                    ((er9) it4.next()).l(j2);
                                                }
                                                return;
                                            }
                                            return;
                                        case -1785516855:
                                            if (string2.equals("UPDATE")) {
                                                int[] j3 = zkf.j(jSONObject.getJSONArray("itemIds"));
                                                g4h.i(j3, "A list of item IDs is expected in a QUEUE UPDATE message.");
                                                JSONArray optJSONArray = jSONObject.optJSONArray("reorderItemIds");
                                                if (optJSONArray != null) {
                                                    ArrayList c2 = pg1.c(j3);
                                                    int optInt2 = jSONObject.optInt("insertBefore", 0);
                                                    int[] j4 = zkf.j(optJSONArray);
                                                    g4h.h(j4);
                                                    ArrayList c3 = pg1.c(j4);
                                                    Iterator it5 = ((fr9) zkfVar.h.b).i.iterator();
                                                    while (it5.hasNext()) {
                                                        ((er9) it5.next()).m(c2, c3, optInt2);
                                                    }
                                                    return;
                                                }
                                                Iterator it6 = ((fr9) zkfVar.h.b).i.iterator();
                                                while (it6.hasNext()) {
                                                    ((er9) it6.next()).i(j3);
                                                }
                                                return;
                                            }
                                            return;
                                        case 1122976047:
                                            if (string2.equals("ITEMS_CHANGE")) {
                                                Iterator it7 = ((fr9) zkfVar.h.b).i.iterator();
                                                while (it7.hasNext()) {
                                                    ((er9) it7.next()).n(j2);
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
                            Log.w(str2, lr6Var.d("received unexpected error: Invalid Player State.", new Object[0]));
                            for (vlf vlfVar6 : list) {
                                vlfVar6.b(optLong, 2100, zkf.c(jSONObject));
                            }
                            return;
                        }
                        return;
                    case 823510221:
                        if (string.equals("MEDIA_STATUS")) {
                            JSONArray jSONArray2 = jSONObject.getJSONArray("status");
                            if (jSONArray2.length() > 0) {
                                JSONObject jSONObject2 = jSONArray2.getJSONObject(0);
                                boolean c4 = vlfVar3.c(optLong);
                                if ((vlfVar2.d() && !vlfVar2.c(optLong)) || (vlfVar.d() && !vlfVar.c(optLong))) {
                                    i = 1;
                                } else {
                                    i = 0;
                                }
                                if (!c4 && (ld7Var = zkfVar.f) != null) {
                                    i2 = ld7Var.b(jSONObject2, i);
                                } else {
                                    ld7 ld7Var2 = new ld7(null, 0L, 0, 0.0d, 0, 0, 0L, 0L, 0.0d, false, null, 0, 0, null, 0, null, false, null, null, null, null);
                                    ld7Var2.b(jSONObject2, 0);
                                    zkfVar.f = ld7Var2;
                                    zkfVar.e = SystemClock.elapsedRealtime();
                                    i2 = 127;
                                }
                                if ((i2 & 1) != 0) {
                                    zkfVar.e = SystemClock.elapsedRealtime();
                                    zkfVar.i = -1;
                                    zkfVar.i();
                                }
                                if ((i2 & 2) != 0) {
                                    zkfVar.e = SystemClock.elapsedRealtime();
                                    zkfVar.i();
                                }
                                if ((i2 & 128) != 0) {
                                    zkfVar.e = SystemClock.elapsedRealtime();
                                }
                                if ((i2 & 4) != 0) {
                                    zkfVar.f();
                                }
                                if ((i2 & 8) != 0) {
                                    zkfVar.h();
                                }
                                if ((i2 & 16) != 0) {
                                    zkfVar.g();
                                }
                                if ((i2 & 32) != 0) {
                                    zkfVar.e = SystemClock.elapsedRealtime();
                                    g9a g9aVar = zkfVar.h;
                                    if (g9aVar != null) {
                                        fr9 fr9Var = (fr9) g9aVar.b;
                                        Iterator it8 = fr9Var.h.iterator();
                                        if (!it8.hasNext()) {
                                            Iterator it9 = fr9Var.i.iterator();
                                            while (it9.hasNext()) {
                                                ((er9) it9.next()).a();
                                            }
                                        } else {
                                            throw qz6.k(it8);
                                        }
                                    }
                                }
                                if ((i2 & 64) != 0) {
                                    zkfVar.e = SystemClock.elapsedRealtime();
                                    zkfVar.i();
                                }
                            } else {
                                zkfVar.f = null;
                                zkfVar.i();
                                zkfVar.f();
                                zkfVar.h();
                                zkfVar.g();
                            }
                            for (vlf vlfVar7 : list) {
                                vlfVar7.b(optLong, 0, null);
                            }
                            return;
                        }
                        return;
                    case 2107149050:
                        if (string.equals("QUEUE_ITEM_IDS")) {
                            zkfVar.r.b(optLong, 0, null);
                            zkfVar.e("QUEUE_ITEM_IDS", jSONObject);
                            if (zkfVar.h != null && (j = zkf.j(jSONObject.getJSONArray("itemIds"))) != null) {
                                Iterator it10 = ((fr9) zkfVar.h.b).i.iterator();
                                while (it10.hasNext()) {
                                    ((er9) it10.next()).i(j);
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
                Log.w(str2, lr6Var.d("Message is malformed (%s); ignoring: %s", objArr));
            }
        } catch (JSONException e2) {
            e = e2;
            c = 1;
        }
    }

    public final void p(er9 er9Var) {
        g4h.e("Must be called from the main thread.");
        if (er9Var != null) {
            this.i.add(er9Var);
        }
    }

    public final BasePendingResult q(u97 u97Var) {
        g4h.e("Must be called from the main thread.");
        if (!w()) {
            return t();
        }
        plf plfVar = new plf(this, u97Var, (byte) 2);
        x(plfVar);
        return plfVar;
    }

    public final void r() {
        g4h.e("Must be called from the main thread.");
        int f = f();
        if (f != 4 && f != 2) {
            g4h.e("Must be called from the main thread.");
            if (!w()) {
                t();
                return;
            } else {
                x(new cif(this, (byte) 6));
                return;
            }
        }
        g4h.e("Must be called from the main thread.");
        if (!w()) {
            t();
        } else {
            x(new cif(this, (byte) 5));
        }
    }

    public final int s() {
        i77 c;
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
        yqf yqfVar = this.f;
        if (yqfVar == null) {
            return;
        }
        g4h.e("Must be called from the main thread.");
        String str = this.c.b;
        pg1.b(str);
        synchronized (yqfVar.D) {
            yqfVar.D.put(str, this);
        }
        knd b = lnd.b();
        b.a = new ynf(yqfVar, str, this);
        b.d = (char) 8413;
        yqfVar.e(1, b.a());
        g4h.e("Must be called from the main thread.");
        if (!w()) {
            t();
        } else {
            x(new cif(this, (byte) 0));
        }
    }

    public final void v(yqf yqfVar) {
        fr9 fr9Var;
        yqf yqfVar2 = this.f;
        if (yqfVar2 != yqfVar) {
            if (yqfVar2 != null) {
                this.c.m();
                this.e.c();
                g4h.e("Must be called from the main thread.");
                String str = this.c.b;
                if (!TextUtils.isEmpty(str)) {
                    synchronized (yqfVar2.D) {
                        fr9Var = (fr9) yqfVar2.D.remove(str);
                    }
                    knd b = lnd.b();
                    b.a = new ynf(yqfVar2, fr9Var, str);
                    b.d = (char) 8414;
                    yqfVar2.e(1, b.a());
                    this.d.b = null;
                    this.b.removeCallbacksAndMessages(null);
                } else {
                    po6.j("Channel namespace cannot be null or empty");
                    return;
                }
            }
            this.f = yqfVar;
            if (yqfVar != null) {
                this.d.b = yqfVar;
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

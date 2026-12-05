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
public final class kg9 {
    public static final ui6 k = new ui6("RemoteMediaClient", null);
    public final zld c;
    public final du9 d;
    public final ky6 e;
    public asd f;
    public TaskCompletionSource g;
    public final CopyOnWriteArrayList h = new CopyOnWriteArrayList();
    public final CopyOnWriteArrayList i = new CopyOnWriteArrayList();
    public final ConcurrentHashMap j = new ConcurrentHashMap();
    public final Object a = new Object();
    public final qf9 b = new qf9(Looper.getMainLooper(), (byte) 3);

    static {
        String str = zld.v;
    }

    public kg9(zld zldVar) {
        du9 du9Var = new du9(this);
        this.d = du9Var;
        this.c = zldVar;
        zldVar.h = new e59(this, (byte) 29);
        zldVar.c = du9Var;
        this.e = new ky6(this);
    }

    public static k9b t() {
        k9b k9bVar = new k9b(null, (byte) 1);
        k9bVar.a(new xpd(new Status(17, null, null, null), (byte) 0));
        return k9bVar;
    }

    public static final void x(oqd oqdVar) {
        try {
            oqdVar.p();
        } catch (IllegalArgumentException e) {
            throw e;
        } catch (Throwable unused) {
            oqdVar.a(new xpd(new Status(2100, null, null, null), (byte) 1));
        }
    }

    public final long a() {
        long o;
        synchronized (this.a) {
            n4f.e("Must be called from the main thread.");
            o = this.c.o();
        }
        return o;
    }

    public final int b() {
        int i;
        synchronized (this.a) {
            n4f.e("Must be called from the main thread.");
            r47 e = e();
            if (e != null) {
                i = e.f;
            } else {
                i = 0;
            }
        }
        return i;
    }

    public final ny6 c() {
        n4f.e("Must be called from the main thread.");
        r47 e = e();
        if (e == null) {
            return null;
        }
        Integer num = (Integer) e.O.get(e.x);
        if (num == null) {
            return null;
        }
        return (ny6) e.H.get(num.intValue());
    }

    public final MediaInfo d() {
        MediaInfo mediaInfo;
        synchronized (this.a) {
            n4f.e("Must be called from the main thread.");
            r47 r47Var = this.c.f;
            if (r47Var == null) {
                mediaInfo = null;
            } else {
                mediaInfo = r47Var.a;
            }
        }
        return mediaInfo;
    }

    public final r47 e() {
        r47 r47Var;
        synchronized (this.a) {
            n4f.e("Must be called from the main thread.");
            r47Var = this.c.f;
        }
        return r47Var;
    }

    public final int f() {
        int i;
        synchronized (this.a) {
            n4f.e("Must be called from the main thread.");
            r47 e = e();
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
            n4f.e("Must be called from the main thread.");
            r47 r47Var = this.c.f;
            if (r47Var == null) {
                mediaInfo = null;
            } else {
                mediaInfo = r47Var.a;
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
        n4f.e("Must be called from the main thread.");
        if (!i()) {
            n4f.e("Must be called from the main thread.");
            r47 e = e();
            if ((e == null || e.e != 5) && !m() && !l() && !k()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final boolean i() {
        n4f.e("Must be called from the main thread.");
        r47 e = e();
        if (e != null && e.e == 4) {
            return true;
        }
        return false;
    }

    public final boolean j() {
        n4f.e("Must be called from the main thread.");
        MediaInfo d = d();
        if (d != null && d.b == 2) {
            return true;
        }
        return false;
    }

    public final boolean k() {
        n4f.e("Must be called from the main thread.");
        r47 e = e();
        if (e != null && e.x != 0) {
            return true;
        }
        return false;
    }

    public final boolean l() {
        n4f.e("Must be called from the main thread.");
        r47 e = e();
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
        n4f.e("Must be called from the main thread.");
        r47 e = e();
        if (e != null && e.e == 2) {
            return true;
        }
        return false;
    }

    public final boolean n() {
        n4f.e("Must be called from the main thread.");
        r47 e = e();
        if (e != null && e.I) {
            return true;
        }
        return false;
    }

    public final void o(String str) {
        char c;
        int i;
        int i2;
        r47 r47Var;
        int[] j;
        zld zldVar = this.c;
        vmd vmdVar = zldVar.o;
        vmd vmdVar2 = zldVar.n;
        vmd vmdVar3 = zldVar.j;
        List<vmd> list = zldVar.d;
        ui6 ui6Var = zldVar.a;
        ui6Var.b("message received: %s", str);
        String str2 = ui6Var.a;
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString("type");
            long optLong = jSONObject.optLong("requestId", -1L);
            c = 1;
            try {
                switch (string.hashCode()) {
                    case -1830647528:
                        if (string.equals("LOAD_CANCELLED")) {
                            vmdVar3.b(optLong, 2101, zld.c(jSONObject));
                            return;
                        }
                        return;
                    case -1790231854:
                        if (string.equals("QUEUE_ITEMS")) {
                            zldVar.s.b(optLong, 0, null);
                            zldVar.e("QUEUE_ITEMS", jSONObject);
                            if (zldVar.h != null) {
                                JSONArray jSONArray = jSONObject.getJSONArray("items");
                                ny6[] ny6VarArr = new ny6[jSONArray.length()];
                                for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                                    ny6VarArr[i3] = new yi4(jSONArray.getJSONObject(i3)).f();
                                }
                                Iterator it = ((kg9) zldVar.h.b).i.iterator();
                                while (it.hasNext()) {
                                    ((jg9) it.next()).k(ny6VarArr);
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    case -1125000185:
                        if (string.equals("INVALID_REQUEST")) {
                            Log.w(str2, ui6Var.d("received unexpected error: Invalid Request.", new Object[0]));
                            for (vmd vmdVar4 : list) {
                                vmdVar4.b(optLong, 2001, zld.c(jSONObject));
                            }
                            return;
                        }
                        return;
                    case -262628938:
                        if (string.equals("LOAD_FAILED")) {
                            vmdVar3.b(optLong, 2100, zld.c(jSONObject));
                            return;
                        }
                        return;
                    case 66247144:
                        if (string.equals("ERROR")) {
                            for (vmd vmdVar5 : list) {
                                vmdVar5.b(optLong, 2100, zld.c(jSONObject));
                            }
                            if (zldVar.h != null) {
                                MediaError b = MediaError.b(jSONObject);
                                Iterator it2 = ((kg9) zldVar.h.b).i.iterator();
                                while (it2.hasNext()) {
                                    ((jg9) it2.next()).b(b);
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    case 154411710:
                        if (string.equals("QUEUE_CHANGE")) {
                            zldVar.t.b(optLong, 0, null);
                            zldVar.e("QUEUE_CHANGE", jSONObject);
                            if (zldVar.h != null) {
                                String string2 = jSONObject.getString("changeType");
                                int[] j2 = zld.j(jSONObject.getJSONArray("itemIds"));
                                int optInt = jSONObject.optInt("insertBefore", 0);
                                if (j2 != null) {
                                    switch (string2.hashCode()) {
                                        case -2130463047:
                                            if (string2.equals("INSERT")) {
                                                Iterator it3 = ((kg9) zldVar.h.b).i.iterator();
                                                while (it3.hasNext()) {
                                                    ((jg9) it3.next()).j(j2, optInt);
                                                }
                                                return;
                                            }
                                            return;
                                        case -1881281404:
                                            if (string2.equals("REMOVE")) {
                                                Iterator it4 = ((kg9) zldVar.h.b).i.iterator();
                                                while (it4.hasNext()) {
                                                    ((jg9) it4.next()).l(j2);
                                                }
                                                return;
                                            }
                                            return;
                                        case -1785516855:
                                            if (string2.equals("UPDATE")) {
                                                int[] j3 = zld.j(jSONObject.getJSONArray("itemIds"));
                                                n4f.i(j3, "A list of item IDs is expected in a QUEUE UPDATE message.");
                                                JSONArray optJSONArray = jSONObject.optJSONArray("reorderItemIds");
                                                if (optJSONArray != null) {
                                                    ArrayList c2 = re1.c(j3);
                                                    int optInt2 = jSONObject.optInt("insertBefore", 0);
                                                    int[] j4 = zld.j(optJSONArray);
                                                    n4f.h(j4);
                                                    ArrayList c3 = re1.c(j4);
                                                    Iterator it5 = ((kg9) zldVar.h.b).i.iterator();
                                                    while (it5.hasNext()) {
                                                        ((jg9) it5.next()).m(c2, c3, optInt2);
                                                    }
                                                    return;
                                                }
                                                Iterator it6 = ((kg9) zldVar.h.b).i.iterator();
                                                while (it6.hasNext()) {
                                                    ((jg9) it6.next()).i(j3);
                                                }
                                                return;
                                            }
                                            return;
                                        case 1122976047:
                                            if (string2.equals("ITEMS_CHANGE")) {
                                                Iterator it7 = ((kg9) zldVar.h.b).i.iterator();
                                                while (it7.hasNext()) {
                                                    ((jg9) it7.next()).n(j2);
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
                            Log.w(str2, ui6Var.d("received unexpected error: Invalid Player State.", new Object[0]));
                            for (vmd vmdVar6 : list) {
                                vmdVar6.b(optLong, 2100, zld.c(jSONObject));
                            }
                            return;
                        }
                        return;
                    case 823510221:
                        if (string.equals("MEDIA_STATUS")) {
                            JSONArray jSONArray2 = jSONObject.getJSONArray("status");
                            if (jSONArray2.length() > 0) {
                                JSONObject jSONObject2 = jSONArray2.getJSONObject(0);
                                boolean c4 = vmdVar3.c(optLong);
                                if ((vmdVar2.d() && !vmdVar2.c(optLong)) || (vmdVar.d() && !vmdVar.c(optLong))) {
                                    i = 1;
                                } else {
                                    i = 0;
                                }
                                if (!c4 && (r47Var = zldVar.f) != null) {
                                    i2 = r47Var.b(jSONObject2, i);
                                } else {
                                    r47 r47Var2 = new r47(null, 0L, 0, 0.0d, 0, 0, 0L, 0L, 0.0d, false, null, 0, 0, null, 0, null, false, null, null, null, null);
                                    r47Var2.b(jSONObject2, 0);
                                    zldVar.f = r47Var2;
                                    zldVar.e = SystemClock.elapsedRealtime();
                                    i2 = 127;
                                }
                                if ((i2 & 1) != 0) {
                                    zldVar.e = SystemClock.elapsedRealtime();
                                    zldVar.i = -1;
                                    zldVar.i();
                                }
                                if ((i2 & 2) != 0) {
                                    zldVar.e = SystemClock.elapsedRealtime();
                                    zldVar.i();
                                }
                                if ((i2 & 128) != 0) {
                                    zldVar.e = SystemClock.elapsedRealtime();
                                }
                                if ((i2 & 4) != 0) {
                                    zldVar.f();
                                }
                                if ((i2 & 8) != 0) {
                                    zldVar.h();
                                }
                                if ((i2 & 16) != 0) {
                                    zldVar.g();
                                }
                                if ((i2 & 32) != 0) {
                                    zldVar.e = SystemClock.elapsedRealtime();
                                    e59 e59Var = zldVar.h;
                                    if (e59Var != null) {
                                        kg9 kg9Var = (kg9) e59Var.b;
                                        Iterator it8 = kg9Var.h.iterator();
                                        if (!it8.hasNext()) {
                                            Iterator it9 = kg9Var.i.iterator();
                                            while (it9.hasNext()) {
                                                ((jg9) it9.next()).a();
                                            }
                                        } else {
                                            throw wx6.l(it8);
                                        }
                                    }
                                }
                                if ((i2 & 64) != 0) {
                                    zldVar.e = SystemClock.elapsedRealtime();
                                    zldVar.i();
                                }
                            } else {
                                zldVar.f = null;
                                zldVar.i();
                                zldVar.f();
                                zldVar.h();
                                zldVar.g();
                            }
                            for (vmd vmdVar7 : list) {
                                vmdVar7.b(optLong, 0, null);
                            }
                            return;
                        }
                        return;
                    case 2107149050:
                        if (string.equals("QUEUE_ITEM_IDS")) {
                            zldVar.r.b(optLong, 0, null);
                            zldVar.e("QUEUE_ITEM_IDS", jSONObject);
                            if (zldVar.h != null && (j = zld.j(jSONObject.getJSONArray("itemIds"))) != null) {
                                Iterator it10 = ((kg9) zldVar.h.b).i.iterator();
                                while (it10.hasNext()) {
                                    ((jg9) it10.next()).i(j);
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
                Log.w(str2, ui6Var.d("Message is malformed (%s); ignoring: %s", objArr));
            }
        } catch (JSONException e2) {
            e = e2;
            c = 1;
        }
    }

    public final void p(jg9 jg9Var) {
        n4f.e("Must be called from the main thread.");
        if (jg9Var != null) {
            this.i.add(jg9Var);
        }
    }

    public final BasePendingResult q(a17 a17Var) {
        n4f.e("Must be called from the main thread.");
        if (!w()) {
            return t();
        }
        pmd pmdVar = new pmd(this, a17Var, (byte) 2);
        x(pmdVar);
        return pmdVar;
    }

    public final void r() {
        n4f.e("Must be called from the main thread.");
        int f = f();
        if (f != 4 && f != 2) {
            n4f.e("Must be called from the main thread.");
            if (!w()) {
                t();
                return;
            } else {
                x(new wid(this, (byte) 6));
                return;
            }
        }
        n4f.e("Must be called from the main thread.");
        if (!w()) {
            t();
        } else {
            x(new wid(this, (byte) 5));
        }
    }

    public final int s() {
        ny6 c;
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
        asd asdVar = this.f;
        if (asdVar == null) {
            return;
        }
        n4f.e("Must be called from the main thread.");
        String str = this.c.b;
        re1.b(str);
        synchronized (asdVar.D) {
            asdVar.D.put(str, this);
        }
        grb b = hrb.b();
        b.a = new zod(asdVar, str, this);
        b.d = (char) 8413;
        asdVar.e(1, b.a());
        n4f.e("Must be called from the main thread.");
        if (!w()) {
            t();
        } else {
            x(new wid(this, (byte) 0));
        }
    }

    public final void v(asd asdVar) {
        kg9 kg9Var;
        asd asdVar2 = this.f;
        if (asdVar2 != asdVar) {
            if (asdVar2 != null) {
                this.c.m();
                this.e.b();
                n4f.e("Must be called from the main thread.");
                String str = this.c.b;
                if (!TextUtils.isEmpty(str)) {
                    synchronized (asdVar2.D) {
                        kg9Var = (kg9) asdVar2.D.remove(str);
                    }
                    grb b = hrb.b();
                    b.a = new zod(asdVar2, kg9Var, str);
                    b.d = (char) 8414;
                    asdVar2.e(1, b.a());
                    this.d.b = null;
                    this.b.removeCallbacksAndMessages(null);
                } else {
                    zf6.i("Channel namespace cannot be null or empty");
                    return;
                }
            }
            this.f = asdVar;
            if (asdVar != null) {
                this.d.b = asdVar;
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

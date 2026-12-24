package defpackage;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.MediaError;
import com.google.android.gms.cast.MediaInfo;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
public final class s1e {
    public static final String v;
    public final sr6 a;
    public final String b;
    public g5e c;
    public final List d;
    public long e;
    public td7 f;
    public Long g;
    public vld h;
    public int i;
    public final o2e j;
    public final o2e k;
    public final o2e l;
    public final o2e m;
    public final o2e n;
    public final o2e o;
    public final o2e p;
    public final o2e q;
    public final o2e r;
    public final o2e s;
    public final o2e t;
    public final o2e u;

    static {
        Pattern pattern = vg1.a;
        v = "urn:x-cast:com.google.cast.media";
    }

    public s1e() {
        String str = v;
        vg1.b(str);
        this.b = str;
        this.a = new sr6("MediaControlChannel", null);
        this.d = DesugarCollections.synchronizedList(new ArrayList());
        this.i = -1;
        o2e o2eVar = new o2e(86400000L, "load");
        this.j = o2eVar;
        o2e o2eVar2 = new o2e(86400000L, "pause");
        this.k = o2eVar2;
        o2e o2eVar3 = new o2e(86400000L, "play");
        this.l = o2eVar3;
        o2e o2eVar4 = new o2e(86400000L, "stop");
        o2e o2eVar5 = new o2e(10000L, "seek");
        this.m = o2eVar5;
        o2e o2eVar6 = new o2e(86400000L, "volume");
        this.n = o2eVar6;
        o2e o2eVar7 = new o2e(86400000L, "mute");
        this.o = o2eVar7;
        o2e o2eVar8 = new o2e(86400000L, "status");
        this.p = o2eVar8;
        o2e o2eVar9 = new o2e(86400000L, "activeTracks");
        o2e o2eVar10 = new o2e(86400000L, "trackStyle");
        o2e o2eVar11 = new o2e(86400000L, "queueInsert");
        o2e o2eVar12 = new o2e(86400000L, "queueUpdate");
        this.q = o2eVar12;
        o2e o2eVar13 = new o2e(86400000L, "queueRemove");
        o2e o2eVar14 = new o2e(86400000L, "queueReorder");
        o2e o2eVar15 = new o2e(86400000L, "queueFetchItemIds");
        this.r = o2eVar15;
        o2e o2eVar16 = new o2e(86400000L, "queueFetchItemRange");
        this.t = o2eVar16;
        this.s = new o2e(86400000L, "queueFetchItems");
        o2e o2eVar17 = new o2e(86400000L, "setPlaybackRate");
        this.u = o2eVar17;
        o2e o2eVar18 = new o2e(86400000L, "skipAd");
        k(o2eVar);
        k(o2eVar2);
        k(o2eVar3);
        k(o2eVar4);
        k(o2eVar5);
        k(o2eVar6);
        k(o2eVar7);
        k(o2eVar8);
        k(o2eVar9);
        k(o2eVar10);
        k(o2eVar11);
        k(o2eVar12);
        k(o2eVar13);
        k(o2eVar14);
        k(o2eVar15);
        k(o2eVar16);
        k(o2eVar16);
        k(o2eVar17);
        k(o2eVar18);
        d();
    }

    public static npd c(JSONObject jSONObject) {
        MediaError.b(jSONObject);
        ?? obj = new Object();
        Pattern pattern = vg1.a;
        if (jSONObject.has("customData")) {
            jSONObject.optJSONObject("customData");
        }
        return obj;
    }

    public static int[] j(JSONArray jSONArray) {
        if (jSONArray == null) {
            return null;
        }
        int[] iArr = new int[jSONArray.length()];
        for (int i = 0; i < jSONArray.length(); i++) {
            iArr[i] = jSONArray.getInt(i);
        }
        return iArr;
    }

    public final void a(z1e z1eVar, int i, Integer num) {
        JSONObject jSONObject = new JSONObject();
        long l = l();
        try {
            jSONObject.put("requestId", l);
            jSONObject.put("type", "QUEUE_UPDATE");
            jSONObject.put("mediaSessionId", p());
            if (i != 0) {
                jSONObject.put("jump", i);
            }
            String b = uhf.b(num);
            if (b != null) {
                jSONObject.put("repeatMode", b);
            }
            int i2 = this.i;
            if (i2 != -1) {
                jSONObject.put("sequenceNumber", i2);
            }
        } catch (JSONException unused) {
        }
        n(l, jSONObject.toString());
        this.q.a(l, new e6b(this, z1eVar, false, (byte) 15));
    }

    public final long b(double d, long j, long j2) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - this.e;
        if (elapsedRealtime < 0) {
            elapsedRealtime = 0;
        }
        if (elapsedRealtime == 0) {
            return j;
        }
        long j3 = j + ((long) (elapsedRealtime * d));
        if (j2 > 0 && j3 > j2) {
            return j2;
        }
        if (j3 < 0) {
            return 0L;
        }
        return j3;
    }

    public final void d() {
        this.e = 0L;
        this.f = null;
        for (o2e o2eVar : this.d) {
            o2eVar.f(2002);
        }
    }

    public final void e(String str, JSONObject jSONObject) {
        if (jSONObject.has("sequenceNumber")) {
            this.i = jSONObject.optInt("sequenceNumber", -1);
            return;
        }
        sr6 sr6Var = this.a;
        Log.w(sr6Var.a, sr6Var.d(str.concat(" message is missing a sequence number."), new Object[0]));
    }

    public final void f() {
        vld vldVar = this.h;
        if (vldVar != null) {
            lr9 lr9Var = (lr9) vldVar.b;
            Iterator it = lr9Var.h.iterator();
            if (!it.hasNext()) {
                Iterator it2 = lr9Var.i.iterator();
                while (it2.hasNext()) {
                    ((kr9) it2.next()).c();
                }
                return;
            }
            throw yz6.j(it);
        }
    }

    public final void g() {
        vld vldVar = this.h;
        if (vldVar != null) {
            lr9 lr9Var = (lr9) vldVar.b;
            Iterator it = lr9Var.h.iterator();
            if (!it.hasNext()) {
                Iterator it2 = lr9Var.i.iterator();
                while (it2.hasNext()) {
                    ((kr9) it2.next()).d();
                }
                return;
            }
            throw yz6.j(it);
        }
    }

    public final void h() {
        vld vldVar = this.h;
        if (vldVar != null) {
            lr9 lr9Var = (lr9) vldVar.b;
            Iterator it = lr9Var.h.iterator();
            if (!it.hasNext()) {
                Iterator it2 = lr9Var.i.iterator();
                while (it2.hasNext()) {
                    ((kr9) it2.next()).e();
                }
                return;
            }
            throw yz6.j(it);
        }
    }

    public final void i() {
        vld vldVar = this.h;
        if (vldVar != null) {
            lr9 lr9Var = (lr9) vldVar.b;
            Iterator it = lr9Var.j.values().iterator();
            if (it.hasNext()) {
                if (it.next() == null) {
                    if (!lr9Var.h()) {
                        if (!lr9Var.h()) {
                            throw null;
                        }
                        throw null;
                    }
                    throw null;
                }
                w5c.o();
                return;
            }
            Iterator it2 = lr9Var.h.iterator();
            if (!it2.hasNext()) {
                Iterator it3 = lr9Var.i.iterator();
                while (it3.hasNext()) {
                    ((kr9) it3.next()).g();
                }
                return;
            }
            throw yz6.j(it2);
        }
    }

    public final void k(o2e o2eVar) {
        this.d.add(o2eVar);
    }

    public final long l() {
        g5e g5eVar = this.c;
        if (g5eVar == null) {
            sr6 sr6Var = this.a;
            Log.e(sr6Var.a, sr6Var.d("Attempt to generate requestId without a sink", new Object[0]));
            return 0L;
        }
        return ((AtomicLong) g5eVar.c).getAndIncrement();
    }

    public final void m() {
        synchronized (this.d) {
            for (o2e o2eVar : this.d) {
                o2eVar.f(2002);
            }
        }
        d();
    }

    public final void n(long j, String str) {
        g5e g5eVar = this.c;
        if (g5eVar == null) {
            sr6 sr6Var = this.a;
            Log.e(sr6Var.a, sr6Var.d("Attempt to send text message without a sink", new Object[0]));
            return;
        }
        r7e r7eVar = (r7e) g5eVar.b;
        if (r7eVar != null) {
            String str2 = this.b;
            vg1.b(str2);
            if (!TextUtils.isEmpty(str)) {
                if (str.length() <= 524288) {
                    f4c b = g4c.b();
                    b.a = new y4e(r7eVar, str2, str, (byte) 1);
                    b.d = (char) 8405;
                    r7eVar.e(1, b.a()).addOnFailureListener(new pl2(g5eVar, j, (byte) 12));
                    return;
                }
                sr6 sr6Var2 = r7e.H;
                Log.w(sr6Var2.a, sr6Var2.d("Message send failed. Message exceeds maximum size", new Object[0]));
                wo6.j("Message exceeds maximum size524288");
                return;
            }
            wo6.j("The message payload cannot be null or empty");
            return;
        }
        w5c.h("Device is not connected");
    }

    public final long o() {
        MediaInfo mediaInfo;
        MediaInfo mediaInfo2;
        long j;
        v67 v67Var;
        td7 td7Var = this.f;
        MediaInfo mediaInfo3 = null;
        if (td7Var == null) {
            mediaInfo = null;
        } else {
            mediaInfo = td7Var.a;
        }
        long j2 = 0;
        if (mediaInfo != null && td7Var != null) {
            Long l = this.g;
            if (l != null) {
                if (l.equals(4294967296000L)) {
                    td7 td7Var2 = this.f;
                    if (td7Var2.O != null) {
                        long longValue = l.longValue();
                        td7 td7Var3 = this.f;
                        if (td7Var3 != null && (v67Var = td7Var3.O) != null) {
                            long j3 = v67Var.b;
                            j2 = !v67Var.d ? b(1.0d, j3, -1L) : j3;
                        }
                        return Math.min(longValue, j2);
                    }
                    if (td7Var2 == null) {
                        mediaInfo2 = null;
                    } else {
                        mediaInfo2 = td7Var2.a;
                    }
                    if (mediaInfo2 != null) {
                        j = mediaInfo2.e;
                    } else {
                        j = 0;
                    }
                    if (j >= 0) {
                        long longValue2 = l.longValue();
                        td7 td7Var4 = this.f;
                        if (td7Var4 != null) {
                            mediaInfo3 = td7Var4.a;
                        }
                        if (mediaInfo3 != null) {
                            j2 = mediaInfo3.e;
                        }
                        return Math.min(longValue2, j2);
                    }
                }
                return l.longValue();
            } else if (this.e != 0) {
                double d = td7Var.d;
                long j4 = td7Var.h;
                int i = td7Var.e;
                if (d != 0.0d && i == 2) {
                    return b(d, j4, mediaInfo.e);
                }
                return j4;
            }
        }
        return 0L;
    }

    public final long p() {
        td7 td7Var = this.f;
        if (td7Var != null) {
            return td7Var.b;
        }
        throw new Exception();
    }
}

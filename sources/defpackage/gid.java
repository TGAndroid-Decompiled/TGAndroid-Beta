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
public final class gid {
    public static final String v;
    public final rg6 a;
    public final String b;
    public er9 c;
    public final List d;
    public long e;
    public o27 f;
    public Long g;
    public eb9 h;
    public int i;
    public final cjd j;
    public final cjd k;
    public final cjd l;
    public final cjd m;
    public final cjd n;
    public final cjd o;
    public final cjd p;
    public final cjd q;
    public final cjd r;
    public final cjd s;
    public final cjd t;
    public final cjd u;

    static {
        Pattern pattern = sd1.a;
        v = "urn:x-cast:com.google.cast.media";
    }

    public gid() {
        String str = v;
        sd1.b(str);
        this.b = str;
        this.a = new rg6("MediaControlChannel", null);
        this.d = DesugarCollections.synchronizedList(new ArrayList());
        this.i = -1;
        cjd cjdVar = new cjd(86400000L, "load");
        this.j = cjdVar;
        cjd cjdVar2 = new cjd(86400000L, "pause");
        this.k = cjdVar2;
        cjd cjdVar3 = new cjd(86400000L, "play");
        this.l = cjdVar3;
        cjd cjdVar4 = new cjd(86400000L, "stop");
        cjd cjdVar5 = new cjd(10000L, "seek");
        this.m = cjdVar5;
        cjd cjdVar6 = new cjd(86400000L, "volume");
        this.n = cjdVar6;
        cjd cjdVar7 = new cjd(86400000L, "mute");
        this.o = cjdVar7;
        cjd cjdVar8 = new cjd(86400000L, "status");
        this.p = cjdVar8;
        cjd cjdVar9 = new cjd(86400000L, "activeTracks");
        cjd cjdVar10 = new cjd(86400000L, "trackStyle");
        cjd cjdVar11 = new cjd(86400000L, "queueInsert");
        cjd cjdVar12 = new cjd(86400000L, "queueUpdate");
        this.q = cjdVar12;
        cjd cjdVar13 = new cjd(86400000L, "queueRemove");
        cjd cjdVar14 = new cjd(86400000L, "queueReorder");
        cjd cjdVar15 = new cjd(86400000L, "queueFetchItemIds");
        this.r = cjdVar15;
        cjd cjdVar16 = new cjd(86400000L, "queueFetchItemRange");
        this.t = cjdVar16;
        this.s = new cjd(86400000L, "queueFetchItems");
        cjd cjdVar17 = new cjd(86400000L, "setPlaybackRate");
        this.u = cjdVar17;
        cjd cjdVar18 = new cjd(86400000L, "skipAd");
        k(cjdVar);
        k(cjdVar2);
        k(cjdVar3);
        k(cjdVar4);
        k(cjdVar5);
        k(cjdVar6);
        k(cjdVar7);
        k(cjdVar8);
        k(cjdVar9);
        k(cjdVar10);
        k(cjdVar11);
        k(cjdVar12);
        k(cjdVar13);
        k(cjdVar14);
        k(cjdVar15);
        k(cjdVar16);
        k(cjdVar16);
        k(cjdVar17);
        k(cjdVar18);
        d();
    }

    public static zhd c(JSONObject jSONObject) {
        MediaError.b(jSONObject);
        ?? obj = new Object();
        Pattern pattern = sd1.a;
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

    public final void a(nid nidVar, int i, Integer num) {
        JSONObject jSONObject = new JSONObject();
        long l = l();
        try {
            jSONObject.put("requestId", l);
            jSONObject.put("type", "QUEUE_UPDATE");
            jSONObject.put("mediaSessionId", p());
            if (i != 0) {
                jSONObject.put("jump", i);
            }
            String b = cye.b(num);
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
        this.q.a(l, new gbb(this, nidVar, false, (byte) 14));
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
        for (cjd cjdVar : this.d) {
            cjdVar.f(2002);
        }
    }

    public final void e(String str, JSONObject jSONObject) {
        if (jSONObject.has("sequenceNumber")) {
            this.i = jSONObject.optInt("sequenceNumber", -1);
            return;
        }
        rg6 rg6Var = this.a;
        Log.w(rg6Var.a, rg6Var.d(str.concat(" message is missing a sequence number."), new Object[0]));
    }

    public final void f() {
        eb9 eb9Var = this.h;
        if (eb9Var != null) {
            kd9 kd9Var = (kd9) eb9Var.b;
            Iterator it = kd9Var.h.iterator();
            if (!it.hasNext()) {
                Iterator it2 = kd9Var.i.iterator();
                while (it2.hasNext()) {
                    ((jd9) it2.next()).c();
                }
                return;
            }
            throw uv6.l(it);
        }
    }

    public final void g() {
        eb9 eb9Var = this.h;
        if (eb9Var != null) {
            kd9 kd9Var = (kd9) eb9Var.b;
            Iterator it = kd9Var.h.iterator();
            if (!it.hasNext()) {
                Iterator it2 = kd9Var.i.iterator();
                while (it2.hasNext()) {
                    ((jd9) it2.next()).d();
                }
                return;
            }
            throw uv6.l(it);
        }
    }

    public final void h() {
        eb9 eb9Var = this.h;
        if (eb9Var != null) {
            kd9 kd9Var = (kd9) eb9Var.b;
            Iterator it = kd9Var.h.iterator();
            if (!it.hasNext()) {
                Iterator it2 = kd9Var.i.iterator();
                while (it2.hasNext()) {
                    ((jd9) it2.next()).e();
                }
                return;
            }
            throw uv6.l(it);
        }
    }

    public final void i() {
        eb9 eb9Var = this.h;
        if (eb9Var != null) {
            kd9 kd9Var = (kd9) eb9Var.b;
            Iterator it = kd9Var.j.values().iterator();
            if (it.hasNext()) {
                if (it.next() == null) {
                    if (!kd9Var.h()) {
                        if (!kd9Var.h()) {
                            throw null;
                        }
                        throw null;
                    }
                    throw null;
                }
                fhc.d();
                return;
            }
            Iterator it2 = kd9Var.h.iterator();
            if (!it2.hasNext()) {
                Iterator it3 = kd9Var.i.iterator();
                while (it3.hasNext()) {
                    ((jd9) it3.next()).g();
                }
                return;
            }
            throw uv6.l(it2);
        }
    }

    public final void k(cjd cjdVar) {
        this.d.add(cjdVar);
    }

    public final long l() {
        er9 er9Var = this.c;
        if (er9Var == null) {
            rg6 rg6Var = this.a;
            Log.e(rg6Var.a, rg6Var.d("Attempt to generate requestId without a sink", new Object[0]));
            return 0L;
        }
        return ((AtomicLong) er9Var.c).getAndIncrement();
    }

    public final void m() {
        synchronized (this.d) {
            for (cjd cjdVar : this.d) {
                cjdVar.f(2002);
            }
        }
        d();
    }

    public final void n(long j, String str) {
        er9 er9Var = this.c;
        if (er9Var == null) {
            rg6 rg6Var = this.a;
            Log.e(rg6Var.a, rg6Var.d("Attempt to send text message without a sink", new Object[0]));
            return;
        }
        god godVar = (god) er9Var.b;
        if (godVar != null) {
            String str2 = this.b;
            sd1.b(str2);
            if (!TextUtils.isEmpty(str)) {
                if (str.length() <= 524288) {
                    tnb b = unb.b();
                    b.a = new nld(godVar, str2, str, (byte) 1);
                    b.d = (char) 8405;
                    godVar.e(1, b.a()).addOnFailureListener(new ih2(er9Var, j, (byte) 8));
                    return;
                }
                rg6 rg6Var2 = god.H;
                Log.w(rg6Var2.a, rg6Var2.d("Message send failed. Message exceeds maximum size", new Object[0]));
                wd6.i("Message exceeds maximum size524288");
                return;
            }
            wd6.i("The message payload cannot be null or empty");
            return;
        }
        llb.g("Device is not connected");
    }

    public final long o() {
        MediaInfo mediaInfo;
        MediaInfo mediaInfo2;
        long j;
        ov6 ov6Var;
        o27 o27Var = this.f;
        MediaInfo mediaInfo3 = null;
        if (o27Var == null) {
            mediaInfo = null;
        } else {
            mediaInfo = o27Var.a;
        }
        long j2 = 0;
        if (mediaInfo != null && o27Var != null) {
            Long l = this.g;
            if (l != null) {
                if (l.equals(4294967296000L)) {
                    o27 o27Var2 = this.f;
                    if (o27Var2.L != null) {
                        long longValue = l.longValue();
                        o27 o27Var3 = this.f;
                        if (o27Var3 != null && (ov6Var = o27Var3.L) != null) {
                            long j3 = ov6Var.b;
                            j2 = !ov6Var.d ? b(1.0d, j3, -1L) : j3;
                        }
                        return Math.min(longValue, j2);
                    }
                    if (o27Var2 == null) {
                        mediaInfo2 = null;
                    } else {
                        mediaInfo2 = o27Var2.a;
                    }
                    if (mediaInfo2 != null) {
                        j = mediaInfo2.e;
                    } else {
                        j = 0;
                    }
                    if (j >= 0) {
                        long longValue2 = l.longValue();
                        o27 o27Var4 = this.f;
                        if (o27Var4 != null) {
                            mediaInfo3 = o27Var4.a;
                        }
                        if (mediaInfo3 != null) {
                            j2 = mediaInfo3.e;
                        }
                        return Math.min(longValue2, j2);
                    }
                }
                return l.longValue();
            } else if (this.e != 0) {
                double d = o27Var.d;
                long j4 = o27Var.h;
                int i = o27Var.e;
                if (d != 0.0d && i == 2) {
                    return b(d, j4, mediaInfo.e);
                }
                return j4;
            }
        }
        return 0L;
    }

    public final long p() {
        o27 o27Var = this.f;
        if (o27Var != null) {
            return o27Var.b;
        }
        throw new Exception();
    }
}

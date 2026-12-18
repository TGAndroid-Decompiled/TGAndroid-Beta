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
public final class ezd {
    public static final String v;
    public final jq6 a;
    public final String b;
    public r2e c;
    public final List d;
    public long e;
    public gc7 f;
    public Long g;
    public grd h;
    public int i;
    public final a0e j;
    public final a0e k;
    public final a0e l;
    public final a0e m;
    public final a0e n;
    public final a0e o;
    public final a0e p;
    public final a0e q;
    public final a0e r;
    public final a0e s;
    public final a0e t;
    public final a0e u;

    static {
        Pattern pattern = vf1.a;
        v = "urn:x-cast:com.google.cast.media";
    }

    public ezd() {
        String str = v;
        vf1.b(str);
        this.b = str;
        this.a = new jq6("MediaControlChannel", null);
        this.d = DesugarCollections.synchronizedList(new ArrayList());
        this.i = -1;
        a0e a0eVar = new a0e(86400000L, "load");
        this.j = a0eVar;
        a0e a0eVar2 = new a0e(86400000L, "pause");
        this.k = a0eVar2;
        a0e a0eVar3 = new a0e(86400000L, "play");
        this.l = a0eVar3;
        a0e a0eVar4 = new a0e(86400000L, "stop");
        a0e a0eVar5 = new a0e(10000L, "seek");
        this.m = a0eVar5;
        a0e a0eVar6 = new a0e(86400000L, "volume");
        this.n = a0eVar6;
        a0e a0eVar7 = new a0e(86400000L, "mute");
        this.o = a0eVar7;
        a0e a0eVar8 = new a0e(86400000L, "status");
        this.p = a0eVar8;
        a0e a0eVar9 = new a0e(86400000L, "activeTracks");
        a0e a0eVar10 = new a0e(86400000L, "trackStyle");
        a0e a0eVar11 = new a0e(86400000L, "queueInsert");
        a0e a0eVar12 = new a0e(86400000L, "queueUpdate");
        this.q = a0eVar12;
        a0e a0eVar13 = new a0e(86400000L, "queueRemove");
        a0e a0eVar14 = new a0e(86400000L, "queueReorder");
        a0e a0eVar15 = new a0e(86400000L, "queueFetchItemIds");
        this.r = a0eVar15;
        a0e a0eVar16 = new a0e(86400000L, "queueFetchItemRange");
        this.t = a0eVar16;
        this.s = new a0e(86400000L, "queueFetchItems");
        a0e a0eVar17 = new a0e(86400000L, "setPlaybackRate");
        this.u = a0eVar17;
        a0e a0eVar18 = new a0e(86400000L, "skipAd");
        k(a0eVar);
        k(a0eVar2);
        k(a0eVar3);
        k(a0eVar4);
        k(a0eVar5);
        k(a0eVar6);
        k(a0eVar7);
        k(a0eVar8);
        k(a0eVar9);
        k(a0eVar10);
        k(a0eVar11);
        k(a0eVar12);
        k(a0eVar13);
        k(a0eVar14);
        k(a0eVar15);
        k(a0eVar16);
        k(a0eVar16);
        k(a0eVar17);
        k(a0eVar18);
        d();
    }

    public static ymd c(JSONObject jSONObject) {
        MediaError.b(jSONObject);
        ?? obj = new Object();
        Pattern pattern = vf1.a;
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

    public final void a(lzd lzdVar, int i, Integer num) {
        JSONObject jSONObject = new JSONObject();
        long l = l();
        try {
            jSONObject.put("requestId", l);
            jSONObject.put("type", "QUEUE_UPDATE");
            jSONObject.put("mediaSessionId", p());
            if (i != 0) {
                jSONObject.put("jump", i);
            }
            String b = hff.b(num);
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
        this.q.a(l, new hsa(this, lzdVar, false, (byte) 16));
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
        for (a0e a0eVar : this.d) {
            a0eVar.f(2002);
        }
    }

    public final void e(String str, JSONObject jSONObject) {
        if (jSONObject.has("sequenceNumber")) {
            this.i = jSONObject.optInt("sequenceNumber", -1);
            return;
        }
        jq6 jq6Var = this.a;
        Log.w(jq6Var.a, jq6Var.d(str.concat(" message is missing a sequence number."), new Object[0]));
    }

    public final void f() {
        grd grdVar = this.h;
        if (grdVar != null) {
            tp9 tp9Var = (tp9) grdVar.b;
            Iterator it = tp9Var.h.iterator();
            if (!it.hasNext()) {
                Iterator it2 = tp9Var.i.iterator();
                while (it2.hasNext()) {
                    ((sp9) it2.next()).c();
                }
                return;
            }
            throw ny6.j(it);
        }
    }

    public final void g() {
        grd grdVar = this.h;
        if (grdVar != null) {
            tp9 tp9Var = (tp9) grdVar.b;
            Iterator it = tp9Var.h.iterator();
            if (!it.hasNext()) {
                Iterator it2 = tp9Var.i.iterator();
                while (it2.hasNext()) {
                    ((sp9) it2.next()).d();
                }
                return;
            }
            throw ny6.j(it);
        }
    }

    public final void h() {
        grd grdVar = this.h;
        if (grdVar != null) {
            tp9 tp9Var = (tp9) grdVar.b;
            Iterator it = tp9Var.h.iterator();
            if (!it.hasNext()) {
                Iterator it2 = tp9Var.i.iterator();
                while (it2.hasNext()) {
                    ((sp9) it2.next()).e();
                }
                return;
            }
            throw ny6.j(it);
        }
    }

    public final void i() {
        grd grdVar = this.h;
        if (grdVar != null) {
            tp9 tp9Var = (tp9) grdVar.b;
            Iterator it = tp9Var.j.values().iterator();
            if (it.hasNext()) {
                if (it.next() == null) {
                    if (!tp9Var.h()) {
                        if (!tp9Var.h()) {
                            throw null;
                        }
                        throw null;
                    }
                    throw null;
                }
                nhc.g();
                return;
            }
            Iterator it2 = tp9Var.h.iterator();
            if (!it2.hasNext()) {
                Iterator it3 = tp9Var.i.iterator();
                while (it3.hasNext()) {
                    ((sp9) it3.next()).g();
                }
                return;
            }
            throw ny6.j(it2);
        }
    }

    public final void k(a0e a0eVar) {
        this.d.add(a0eVar);
    }

    public final long l() {
        r2e r2eVar = this.c;
        if (r2eVar == null) {
            jq6 jq6Var = this.a;
            Log.e(jq6Var.a, jq6Var.d("Attempt to generate requestId without a sink", new Object[0]));
            return 0L;
        }
        return ((AtomicLong) r2eVar.c).getAndIncrement();
    }

    public final void m() {
        synchronized (this.d) {
            for (a0e a0eVar : this.d) {
                a0eVar.f(2002);
            }
        }
        d();
    }

    public final void n(long j, String str) {
        r2e r2eVar = this.c;
        if (r2eVar == null) {
            jq6 jq6Var = this.a;
            Log.e(jq6Var.a, jq6Var.d("Attempt to send text message without a sink", new Object[0]));
            return;
        }
        c5e c5eVar = (c5e) r2eVar.b;
        if (c5eVar != null) {
            String str2 = this.b;
            vf1.b(str2);
            if (!TextUtils.isEmpty(str)) {
                if (str.length() <= 524288) {
                    e2c b = f2c.b();
                    b.a = new k2e(c5eVar, str2, str, (byte) 1);
                    b.d = (char) 8405;
                    c5eVar.e(1, b.a()).addOnFailureListener(new mk2(r2eVar, j, (byte) 12));
                    return;
                }
                jq6 jq6Var2 = c5e.H;
                Log.w(jq6Var2.a, jq6Var2.d("Message send failed. Message exceeds maximum size", new Object[0]));
                nn6.k("Message exceeds maximum size524288");
                return;
            }
            nn6.k("The message payload cannot be null or empty");
            return;
        }
        wzb.b("Device is not connected");
    }

    public final long o() {
        MediaInfo mediaInfo;
        MediaInfo mediaInfo2;
        long j;
        j57 j57Var;
        gc7 gc7Var = this.f;
        MediaInfo mediaInfo3 = null;
        if (gc7Var == null) {
            mediaInfo = null;
        } else {
            mediaInfo = gc7Var.a;
        }
        long j2 = 0;
        if (mediaInfo != null && gc7Var != null) {
            Long l = this.g;
            if (l != null) {
                if (l.equals(4294967296000L)) {
                    gc7 gc7Var2 = this.f;
                    if (gc7Var2.O != null) {
                        long longValue = l.longValue();
                        gc7 gc7Var3 = this.f;
                        if (gc7Var3 != null && (j57Var = gc7Var3.O) != null) {
                            long j3 = j57Var.b;
                            j2 = !j57Var.d ? b(1.0d, j3, -1L) : j3;
                        }
                        return Math.min(longValue, j2);
                    }
                    if (gc7Var2 == null) {
                        mediaInfo2 = null;
                    } else {
                        mediaInfo2 = gc7Var2.a;
                    }
                    if (mediaInfo2 != null) {
                        j = mediaInfo2.e;
                    } else {
                        j = 0;
                    }
                    if (j >= 0) {
                        long longValue2 = l.longValue();
                        gc7 gc7Var4 = this.f;
                        if (gc7Var4 != null) {
                            mediaInfo3 = gc7Var4.a;
                        }
                        if (mediaInfo3 != null) {
                            j2 = mediaInfo3.e;
                        }
                        return Math.min(longValue2, j2);
                    }
                }
                return l.longValue();
            } else if (this.e != 0) {
                double d = gc7Var.d;
                long j4 = gc7Var.h;
                int i = gc7Var.e;
                if (d != 0.0d && i == 2) {
                    return b(d, j4, mediaInfo.e);
                }
                return j4;
            }
        }
        return 0L;
    }

    public final long p() {
        gc7 gc7Var = this.f;
        if (gc7Var != null) {
            return gc7Var.b;
        }
        throw new Exception();
    }
}

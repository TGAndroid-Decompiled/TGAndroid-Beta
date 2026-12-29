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
public final class bfg {
    public static final String v;
    public final zl6 a;
    public final String b;
    public sbg c;
    public final List d;
    public long e;
    public v77 f;
    public Long g;
    public ovf h;
    public int i;
    public final xfg j;
    public final xfg k;
    public final xfg l;
    public final xfg m;
    public final xfg n;
    public final xfg o;
    public final xfg p;
    public final xfg q;
    public final xfg r;
    public final xfg s;
    public final xfg t;
    public final xfg u;

    static {
        Pattern pattern = hf1.a;
        v = "urn:x-cast:com.google.cast.media";
    }

    public bfg() {
        String str = v;
        hf1.b(str);
        this.b = str;
        this.a = new zl6("MediaControlChannel", null);
        this.d = DesugarCollections.synchronizedList(new ArrayList());
        this.i = -1;
        xfg xfgVar = new xfg(86400000L, "load");
        this.j = xfgVar;
        xfg xfgVar2 = new xfg(86400000L, "pause");
        this.k = xfgVar2;
        xfg xfgVar3 = new xfg(86400000L, "play");
        this.l = xfgVar3;
        xfg xfgVar4 = new xfg(86400000L, "stop");
        xfg xfgVar5 = new xfg(10000L, "seek");
        this.m = xfgVar5;
        xfg xfgVar6 = new xfg(86400000L, "volume");
        this.n = xfgVar6;
        xfg xfgVar7 = new xfg(86400000L, "mute");
        this.o = xfgVar7;
        xfg xfgVar8 = new xfg(86400000L, "status");
        this.p = xfgVar8;
        xfg xfgVar9 = new xfg(86400000L, "activeTracks");
        xfg xfgVar10 = new xfg(86400000L, "trackStyle");
        xfg xfgVar11 = new xfg(86400000L, "queueInsert");
        xfg xfgVar12 = new xfg(86400000L, "queueUpdate");
        this.q = xfgVar12;
        xfg xfgVar13 = new xfg(86400000L, "queueRemove");
        xfg xfgVar14 = new xfg(86400000L, "queueReorder");
        xfg xfgVar15 = new xfg(86400000L, "queueFetchItemIds");
        this.r = xfgVar15;
        xfg xfgVar16 = new xfg(86400000L, "queueFetchItemRange");
        this.t = xfgVar16;
        this.s = new xfg(86400000L, "queueFetchItems");
        xfg xfgVar17 = new xfg(86400000L, "setPlaybackRate");
        this.u = xfgVar17;
        xfg xfgVar18 = new xfg(86400000L, "skipAd");
        k(xfgVar);
        k(xfgVar2);
        k(xfgVar3);
        k(xfgVar4);
        k(xfgVar5);
        k(xfgVar6);
        k(xfgVar7);
        k(xfgVar8);
        k(xfgVar9);
        k(xfgVar10);
        k(xfgVar11);
        k(xfgVar12);
        k(xfgVar13);
        k(xfgVar14);
        k(xfgVar15);
        k(xfgVar16);
        k(xfgVar16);
        k(xfgVar17);
        k(xfgVar18);
        d();
    }

    public static w2g c(JSONObject jSONObject) {
        MediaError.b(jSONObject);
        ?? obj = new Object();
        Pattern pattern = hf1.a;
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

    public final void a(ifg ifgVar, int i, Integer num) {
        JSONObject jSONObject = new JSONObject();
        long l = l();
        try {
            jSONObject.put("requestId", l);
            jSONObject.put("type", "QUEUE_UPDATE");
            jSONObject.put("mediaSessionId", p());
            if (i != 0) {
                jSONObject.put("jump", i);
            }
            String b = rvh.b(num);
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
        this.q.a(l, new ul9(this, ifgVar, (byte) 21));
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
        for (xfg xfgVar : this.d) {
            xfgVar.f(2002);
        }
    }

    public final void e(String str, JSONObject jSONObject) {
        if (jSONObject.has("sequenceNumber")) {
            this.i = jSONObject.optInt("sequenceNumber", -1);
            return;
        }
        zl6 zl6Var = this.a;
        Log.w(zl6Var.a, zl6Var.d(str.concat(" message is missing a sequence number."), new Object[0]));
    }

    public final void f() {
        ovf ovfVar = this.h;
        if (ovfVar != null) {
            sj9 sj9Var = (sj9) ovfVar.b;
            Iterator it = sj9Var.h.iterator();
            if (!it.hasNext()) {
                Iterator it2 = sj9Var.i.iterator();
                while (it2.hasNext()) {
                    ((rj9) it2.next()).c();
                }
                return;
            }
            throw zt6.l(it);
        }
    }

    public final void g() {
        ovf ovfVar = this.h;
        if (ovfVar != null) {
            sj9 sj9Var = (sj9) ovfVar.b;
            Iterator it = sj9Var.h.iterator();
            if (!it.hasNext()) {
                Iterator it2 = sj9Var.i.iterator();
                while (it2.hasNext()) {
                    ((rj9) it2.next()).d();
                }
                return;
            }
            throw zt6.l(it);
        }
    }

    public final void h() {
        ovf ovfVar = this.h;
        if (ovfVar != null) {
            sj9 sj9Var = (sj9) ovfVar.b;
            Iterator it = sj9Var.h.iterator();
            if (!it.hasNext()) {
                Iterator it2 = sj9Var.i.iterator();
                while (it2.hasNext()) {
                    ((rj9) it2.next()).e();
                }
                return;
            }
            throw zt6.l(it);
        }
    }

    public final void i() {
        ovf ovfVar = this.h;
        if (ovfVar != null) {
            sj9 sj9Var = (sj9) ovfVar.b;
            Iterator it = sj9Var.j.values().iterator();
            if (it.hasNext()) {
                if (it.next() == null) {
                    if (!sj9Var.h()) {
                        if (!sj9Var.h()) {
                            throw null;
                        }
                        throw null;
                    }
                    throw null;
                }
                cze.e();
                return;
            }
            Iterator it2 = sj9Var.h.iterator();
            if (!it2.hasNext()) {
                Iterator it3 = sj9Var.i.iterator();
                while (it3.hasNext()) {
                    ((rj9) it3.next()).g();
                }
                return;
            }
            throw zt6.l(it2);
        }
    }

    public final void k(xfg xfgVar) {
        this.d.add(xfgVar);
    }

    public final long l() {
        sbg sbgVar = this.c;
        if (sbgVar == null) {
            zl6 zl6Var = this.a;
            Log.e(zl6Var.a, zl6Var.d("Attempt to generate requestId without a sink", new Object[0]));
            return 0L;
        }
        return ((AtomicLong) sbgVar.c).getAndIncrement();
    }

    public final void m() {
        synchronized (this.d) {
            for (xfg xfgVar : this.d) {
                xfgVar.f(2002);
            }
        }
        d();
    }

    public final void n(long j, String str) {
        sbg sbgVar = this.c;
        if (sbgVar == null) {
            zl6 zl6Var = this.a;
            Log.e(zl6Var.a, zl6Var.d("Attempt to send text message without a sink", new Object[0]));
            return;
        }
        alg algVar = (alg) sbgVar.b;
        if (algVar != null) {
            String str2 = this.b;
            hf1.b(str2);
            if (!TextUtils.isEmpty(str)) {
                if (str.length() <= 524288) {
                    the b = uhe.b();
                    b.a = new hig(algVar, str2, str, (byte) 1);
                    b.d = (char) 8405;
                    algVar.e(1, b.a()).addOnFailureListener(new ui2(sbgVar, j, (byte) 12));
                    return;
                }
                zl6 zl6Var2 = alg.H;
                Log.w(zl6Var2.a, zl6Var2.d("Message send failed. Message exceeds maximum size", new Object[0]));
                ej6.j("Message exceeds maximum size524288");
                return;
            }
            ej6.j("The message payload cannot be null or empty");
            return;
        }
        rfe.b("Device is not connected");
    }

    public final long o() {
        MediaInfo mediaInfo;
        MediaInfo mediaInfo2;
        long j;
        x07 x07Var;
        v77 v77Var = this.f;
        MediaInfo mediaInfo3 = null;
        if (v77Var == null) {
            mediaInfo = null;
        } else {
            mediaInfo = v77Var.a;
        }
        long j2 = 0;
        if (mediaInfo != null && v77Var != null) {
            Long l = this.g;
            if (l != null) {
                if (l.equals(4294967296000L)) {
                    v77 v77Var2 = this.f;
                    if (v77Var2.O != null) {
                        long longValue = l.longValue();
                        v77 v77Var3 = this.f;
                        if (v77Var3 != null && (x07Var = v77Var3.O) != null) {
                            long j3 = x07Var.b;
                            j2 = !x07Var.d ? b(1.0d, j3, -1L) : j3;
                        }
                        return Math.min(longValue, j2);
                    }
                    if (v77Var2 == null) {
                        mediaInfo2 = null;
                    } else {
                        mediaInfo2 = v77Var2.a;
                    }
                    if (mediaInfo2 != null) {
                        j = mediaInfo2.e;
                    } else {
                        j = 0;
                    }
                    if (j >= 0) {
                        long longValue2 = l.longValue();
                        v77 v77Var4 = this.f;
                        if (v77Var4 != null) {
                            mediaInfo3 = v77Var4.a;
                        }
                        if (mediaInfo3 != null) {
                            j2 = mediaInfo3.e;
                        }
                        return Math.min(longValue2, j2);
                    }
                }
                return l.longValue();
            } else if (this.e != 0) {
                double d = v77Var.d;
                long j4 = v77Var.h;
                int i = v77Var.e;
                if (d != 0.0d && i == 2) {
                    return b(d, j4, mediaInfo.e);
                }
                return j4;
            }
        }
        return 0L;
    }

    public final long p() {
        v77 v77Var = this.f;
        if (v77Var != null) {
            return v77Var.b;
        }
        throw new Exception();
    }
}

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
public final class kkd {
    public static final String v;
    public final ji6 a;
    public final String b;
    public ys9 c;
    public final List d;
    public long e;
    public g47 f;
    public Long g;
    public gw8 h;
    public int i;
    public final gld j;
    public final gld k;
    public final gld l;
    public final gld m;
    public final gld n;
    public final gld o;
    public final gld p;
    public final gld q;
    public final gld r;
    public final gld s;
    public final gld t;
    public final gld u;

    static {
        Pattern pattern = qe1.a;
        v = "urn:x-cast:com.google.cast.media";
    }

    public kkd() {
        String str = v;
        qe1.b(str);
        this.b = str;
        this.a = new ji6("MediaControlChannel", null);
        this.d = DesugarCollections.synchronizedList(new ArrayList());
        this.i = -1;
        gld gldVar = new gld(86400000L, "load");
        this.j = gldVar;
        gld gldVar2 = new gld(86400000L, "pause");
        this.k = gldVar2;
        gld gldVar3 = new gld(86400000L, "play");
        this.l = gldVar3;
        gld gldVar4 = new gld(86400000L, "stop");
        gld gldVar5 = new gld(10000L, "seek");
        this.m = gldVar5;
        gld gldVar6 = new gld(86400000L, "volume");
        this.n = gldVar6;
        gld gldVar7 = new gld(86400000L, "mute");
        this.o = gldVar7;
        gld gldVar8 = new gld(86400000L, "status");
        this.p = gldVar8;
        gld gldVar9 = new gld(86400000L, "activeTracks");
        gld gldVar10 = new gld(86400000L, "trackStyle");
        gld gldVar11 = new gld(86400000L, "queueInsert");
        gld gldVar12 = new gld(86400000L, "queueUpdate");
        this.q = gldVar12;
        gld gldVar13 = new gld(86400000L, "queueRemove");
        gld gldVar14 = new gld(86400000L, "queueReorder");
        gld gldVar15 = new gld(86400000L, "queueFetchItemIds");
        this.r = gldVar15;
        gld gldVar16 = new gld(86400000L, "queueFetchItemRange");
        this.t = gldVar16;
        this.s = new gld(86400000L, "queueFetchItems");
        gld gldVar17 = new gld(86400000L, "setPlaybackRate");
        this.u = gldVar17;
        gld gldVar18 = new gld(86400000L, "skipAd");
        k(gldVar);
        k(gldVar2);
        k(gldVar3);
        k(gldVar4);
        k(gldVar5);
        k(gldVar6);
        k(gldVar7);
        k(gldVar8);
        k(gldVar9);
        k(gldVar10);
        k(gldVar11);
        k(gldVar12);
        k(gldVar13);
        k(gldVar14);
        k(gldVar15);
        k(gldVar16);
        k(gldVar16);
        k(gldVar17);
        k(gldVar18);
        d();
    }

    public static ckd c(JSONObject jSONObject) {
        MediaError.b(jSONObject);
        ?? obj = new Object();
        Pattern pattern = qe1.a;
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

    public final void a(rkd rkdVar, int i, Integer num) {
        JSONObject jSONObject = new JSONObject();
        long l = l();
        try {
            jSONObject.put("requestId", l);
            jSONObject.put("type", "QUEUE_UPDATE");
            jSONObject.put("mediaSessionId", p());
            if (i != 0) {
                jSONObject.put("jump", i);
            }
            String b = e0f.b(num);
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
        this.q.a(l, new jpb(this, rkdVar, (byte) 11));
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
        for (gld gldVar : this.d) {
            gldVar.f(2002);
        }
    }

    public final void e(String str, JSONObject jSONObject) {
        if (jSONObject.has("sequenceNumber")) {
            this.i = jSONObject.optInt("sequenceNumber", -1);
            return;
        }
        ji6 ji6Var = this.a;
        Log.w(ji6Var.a, ji6Var.d(str.concat(" message is missing a sequence number."), new Object[0]));
    }

    public final void f() {
        gw8 gw8Var = this.h;
        if (gw8Var != null) {
            ff9 ff9Var = (ff9) gw8Var.b;
            Iterator it = ff9Var.h.iterator();
            if (!it.hasNext()) {
                Iterator it2 = ff9Var.i.iterator();
                while (it2.hasNext()) {
                    ((ef9) it2.next()).c();
                }
                return;
            }
            throw ny6.l(it);
        }
    }

    public final void g() {
        gw8 gw8Var = this.h;
        if (gw8Var != null) {
            ff9 ff9Var = (ff9) gw8Var.b;
            Iterator it = ff9Var.h.iterator();
            if (!it.hasNext()) {
                Iterator it2 = ff9Var.i.iterator();
                while (it2.hasNext()) {
                    ((ef9) it2.next()).d();
                }
                return;
            }
            throw ny6.l(it);
        }
    }

    public final void h() {
        gw8 gw8Var = this.h;
        if (gw8Var != null) {
            ff9 ff9Var = (ff9) gw8Var.b;
            Iterator it = ff9Var.h.iterator();
            if (!it.hasNext()) {
                Iterator it2 = ff9Var.i.iterator();
                while (it2.hasNext()) {
                    ((ef9) it2.next()).e();
                }
                return;
            }
            throw ny6.l(it);
        }
    }

    public final void i() {
        gw8 gw8Var = this.h;
        if (gw8Var != null) {
            ff9 ff9Var = (ff9) gw8Var.b;
            Iterator it = ff9Var.j.values().iterator();
            if (it.hasNext()) {
                if (it.next() == null) {
                    if (!ff9Var.h()) {
                        if (!ff9Var.h()) {
                            throw null;
                        }
                        throw null;
                    }
                    throw null;
                }
                rkc.c();
                return;
            }
            Iterator it2 = ff9Var.h.iterator();
            if (!it2.hasNext()) {
                Iterator it3 = ff9Var.i.iterator();
                while (it3.hasNext()) {
                    ((ef9) it3.next()).g();
                }
                return;
            }
            throw ny6.l(it2);
        }
    }

    public final void k(gld gldVar) {
        this.d.add(gldVar);
    }

    public final long l() {
        ys9 ys9Var = this.c;
        if (ys9Var == null) {
            ji6 ji6Var = this.a;
            Log.e(ji6Var.a, ji6Var.d("Attempt to generate requestId without a sink", new Object[0]));
            return 0L;
        }
        return ((AtomicLong) ys9Var.c).getAndIncrement();
    }

    public final void m() {
        synchronized (this.d) {
            for (gld gldVar : this.d) {
                gldVar.f(2002);
            }
        }
        d();
    }

    public final void n(long j, String str) {
        ys9 ys9Var = this.c;
        if (ys9Var == null) {
            ji6 ji6Var = this.a;
            Log.e(ji6Var.a, ji6Var.d("Attempt to send text message without a sink", new Object[0]));
            return;
        }
        lqd lqdVar = (lqd) ys9Var.b;
        if (lqdVar != null) {
            String str2 = this.b;
            qe1.b(str2);
            if (!TextUtils.isEmpty(str)) {
                if (str.length() <= 524288) {
                    tpb b = upb.b();
                    b.a = new rnd(lqdVar, str2, str, (byte) 1);
                    b.d = (char) 8405;
                    lqdVar.e(1, b.a()).addOnFailureListener(new oi2(ys9Var, j, (byte) 9));
                    return;
                }
                ji6 ji6Var2 = lqd.H;
                Log.w(ji6Var2.a, ji6Var2.d("Message send failed. Message exceeds maximum size", new Object[0]));
                of6.i("Message exceeds maximum size524288");
                return;
            }
            of6.i("The message payload cannot be null or empty");
            return;
        }
        knb.g("Device is not connected");
    }

    public final long o() {
        MediaInfo mediaInfo;
        MediaInfo mediaInfo2;
        long j;
        fx6 fx6Var;
        g47 g47Var = this.f;
        MediaInfo mediaInfo3 = null;
        if (g47Var == null) {
            mediaInfo = null;
        } else {
            mediaInfo = g47Var.a;
        }
        long j2 = 0;
        if (mediaInfo != null && g47Var != null) {
            Long l = this.g;
            if (l != null) {
                if (l.equals(4294967296000L)) {
                    g47 g47Var2 = this.f;
                    if (g47Var2.L != null) {
                        long longValue = l.longValue();
                        g47 g47Var3 = this.f;
                        if (g47Var3 != null && (fx6Var = g47Var3.L) != null) {
                            long j3 = fx6Var.b;
                            j2 = !fx6Var.d ? b(1.0d, j3, -1L) : j3;
                        }
                        return Math.min(longValue, j2);
                    }
                    if (g47Var2 == null) {
                        mediaInfo2 = null;
                    } else {
                        mediaInfo2 = g47Var2.a;
                    }
                    if (mediaInfo2 != null) {
                        j = mediaInfo2.e;
                    } else {
                        j = 0;
                    }
                    if (j >= 0) {
                        long longValue2 = l.longValue();
                        g47 g47Var4 = this.f;
                        if (g47Var4 != null) {
                            mediaInfo3 = g47Var4.a;
                        }
                        if (mediaInfo3 != null) {
                            j2 = mediaInfo3.e;
                        }
                        return Math.min(longValue2, j2);
                    }
                }
                return l.longValue();
            } else if (this.e != 0) {
                double d = g47Var.d;
                long j4 = g47Var.h;
                int i = g47Var.e;
                if (d != 0.0d && i == 2) {
                    return b(d, j4, mediaInfo.e);
                }
                return j4;
            }
        }
        return 0L;
    }

    public final long p() {
        g47 g47Var = this.f;
        if (g47Var != null) {
            return g47Var.b;
        }
        throw new Exception();
    }
}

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
public final class gjd {
    public static final String v;
    public final oh6 a;
    public final String b;
    public ds9 c;
    public final List d;
    public long e;
    public m37 f;
    public Long g;
    public xb9 h;
    public int i;
    public final ckd j;
    public final ckd k;
    public final ckd l;
    public final ckd m;
    public final ckd n;
    public final ckd o;
    public final ckd p;
    public final ckd q;
    public final ckd r;
    public final ckd s;
    public final ckd t;
    public final ckd u;

    static {
        Pattern pattern = ee1.a;
        v = "urn:x-cast:com.google.cast.media";
    }

    public gjd() {
        String str = v;
        ee1.b(str);
        this.b = str;
        this.a = new oh6("MediaControlChannel", null);
        this.d = DesugarCollections.synchronizedList(new ArrayList());
        this.i = -1;
        ckd ckdVar = new ckd(86400000L, "load");
        this.j = ckdVar;
        ckd ckdVar2 = new ckd(86400000L, "pause");
        this.k = ckdVar2;
        ckd ckdVar3 = new ckd(86400000L, "play");
        this.l = ckdVar3;
        ckd ckdVar4 = new ckd(86400000L, "stop");
        ckd ckdVar5 = new ckd(10000L, "seek");
        this.m = ckdVar5;
        ckd ckdVar6 = new ckd(86400000L, "volume");
        this.n = ckdVar6;
        ckd ckdVar7 = new ckd(86400000L, "mute");
        this.o = ckdVar7;
        ckd ckdVar8 = new ckd(86400000L, "status");
        this.p = ckdVar8;
        ckd ckdVar9 = new ckd(86400000L, "activeTracks");
        ckd ckdVar10 = new ckd(86400000L, "trackStyle");
        ckd ckdVar11 = new ckd(86400000L, "queueInsert");
        ckd ckdVar12 = new ckd(86400000L, "queueUpdate");
        this.q = ckdVar12;
        ckd ckdVar13 = new ckd(86400000L, "queueRemove");
        ckd ckdVar14 = new ckd(86400000L, "queueReorder");
        ckd ckdVar15 = new ckd(86400000L, "queueFetchItemIds");
        this.r = ckdVar15;
        ckd ckdVar16 = new ckd(86400000L, "queueFetchItemRange");
        this.t = ckdVar16;
        this.s = new ckd(86400000L, "queueFetchItems");
        ckd ckdVar17 = new ckd(86400000L, "setPlaybackRate");
        this.u = ckdVar17;
        ckd ckdVar18 = new ckd(86400000L, "skipAd");
        k(ckdVar);
        k(ckdVar2);
        k(ckdVar3);
        k(ckdVar4);
        k(ckdVar5);
        k(ckdVar6);
        k(ckdVar7);
        k(ckdVar8);
        k(ckdVar9);
        k(ckdVar10);
        k(ckdVar11);
        k(ckdVar12);
        k(ckdVar13);
        k(ckdVar14);
        k(ckdVar15);
        k(ckdVar16);
        k(ckdVar16);
        k(ckdVar17);
        k(ckdVar18);
        d();
    }

    public static zid c(JSONObject jSONObject) {
        MediaError.b(jSONObject);
        ?? obj = new Object();
        Pattern pattern = ee1.a;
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

    public final void a(njd njdVar, int i, Integer num) {
        JSONObject jSONObject = new JSONObject();
        long l = l();
        try {
            jSONObject.put("requestId", l);
            jSONObject.put("type", "QUEUE_UPDATE");
            jSONObject.put("mediaSessionId", p());
            if (i != 0) {
                jSONObject.put("jump", i);
            }
            String b = cze.b(num);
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
        this.q.a(l, new thb(this, njdVar, (byte) 13));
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
        for (ckd ckdVar : this.d) {
            ckdVar.f(2002);
        }
    }

    public final void e(String str, JSONObject jSONObject) {
        if (jSONObject.has("sequenceNumber")) {
            this.i = jSONObject.optInt("sequenceNumber", -1);
            return;
        }
        oh6 oh6Var = this.a;
        Log.w(oh6Var.a, oh6Var.d(str.concat(" message is missing a sequence number."), new Object[0]));
    }

    public final void f() {
        xb9 xb9Var = this.h;
        if (xb9Var != null) {
            le9 le9Var = (le9) xb9Var.b;
            Iterator it = le9Var.h.iterator();
            if (!it.hasNext()) {
                Iterator it2 = le9Var.i.iterator();
                while (it2.hasNext()) {
                    ((ke9) it2.next()).c();
                }
                return;
            }
            throw rw6.l(it);
        }
    }

    public final void g() {
        xb9 xb9Var = this.h;
        if (xb9Var != null) {
            le9 le9Var = (le9) xb9Var.b;
            Iterator it = le9Var.h.iterator();
            if (!it.hasNext()) {
                Iterator it2 = le9Var.i.iterator();
                while (it2.hasNext()) {
                    ((ke9) it2.next()).d();
                }
                return;
            }
            throw rw6.l(it);
        }
    }

    public final void h() {
        xb9 xb9Var = this.h;
        if (xb9Var != null) {
            le9 le9Var = (le9) xb9Var.b;
            Iterator it = le9Var.h.iterator();
            if (!it.hasNext()) {
                Iterator it2 = le9Var.i.iterator();
                while (it2.hasNext()) {
                    ((ke9) it2.next()).e();
                }
                return;
            }
            throw rw6.l(it);
        }
    }

    public final void i() {
        xb9 xb9Var = this.h;
        if (xb9Var != null) {
            le9 le9Var = (le9) xb9Var.b;
            Iterator it = le9Var.j.values().iterator();
            if (it.hasNext()) {
                if (it.next() == null) {
                    if (!le9Var.h()) {
                        if (!le9Var.h()) {
                            throw null;
                        }
                        throw null;
                    }
                    throw null;
                }
                hic.d();
                return;
            }
            Iterator it2 = le9Var.h.iterator();
            if (!it2.hasNext()) {
                Iterator it3 = le9Var.i.iterator();
                while (it3.hasNext()) {
                    ((ke9) it3.next()).g();
                }
                return;
            }
            throw rw6.l(it2);
        }
    }

    public final void k(ckd ckdVar) {
        this.d.add(ckdVar);
    }

    public final long l() {
        ds9 ds9Var = this.c;
        if (ds9Var == null) {
            oh6 oh6Var = this.a;
            Log.e(oh6Var.a, oh6Var.d("Attempt to generate requestId without a sink", new Object[0]));
            return 0L;
        }
        return ((AtomicLong) ds9Var.c).getAndIncrement();
    }

    public final void m() {
        synchronized (this.d) {
            for (ckd ckdVar : this.d) {
                ckdVar.f(2002);
            }
        }
        d();
    }

    public final void n(long j, String str) {
        ds9 ds9Var = this.c;
        if (ds9Var == null) {
            oh6 oh6Var = this.a;
            Log.e(oh6Var.a, oh6Var.d("Attempt to send text message without a sink", new Object[0]));
            return;
        }
        hpd hpdVar = (hpd) ds9Var.b;
        if (hpdVar != null) {
            String str2 = this.b;
            ee1.b(str2);
            if (!TextUtils.isEmpty(str)) {
                if (str.length() <= 524288) {
                    wob b = xob.b();
                    b.a = new nmd(hpdVar, str2, str, (byte) 1);
                    b.d = (char) 8405;
                    hpdVar.e(1, b.a()).addOnFailureListener(new bi2(ds9Var, j, (byte) 9));
                    return;
                }
                oh6 oh6Var2 = hpd.H;
                Log.w(oh6Var2.a, oh6Var2.d("Message send failed. Message exceeds maximum size", new Object[0]));
                te6.j("Message exceeds maximum size524288");
                return;
            }
            te6.j("The message payload cannot be null or empty");
            return;
        }
        nmb.g("Device is not connected");
    }

    public final long o() {
        MediaInfo mediaInfo;
        MediaInfo mediaInfo2;
        long j;
        lw6 lw6Var;
        m37 m37Var = this.f;
        MediaInfo mediaInfo3 = null;
        if (m37Var == null) {
            mediaInfo = null;
        } else {
            mediaInfo = m37Var.a;
        }
        long j2 = 0;
        if (mediaInfo != null && m37Var != null) {
            Long l = this.g;
            if (l != null) {
                if (l.equals(4294967296000L)) {
                    m37 m37Var2 = this.f;
                    if (m37Var2.L != null) {
                        long longValue = l.longValue();
                        m37 m37Var3 = this.f;
                        if (m37Var3 != null && (lw6Var = m37Var3.L) != null) {
                            long j3 = lw6Var.b;
                            j2 = !lw6Var.d ? b(1.0d, j3, -1L) : j3;
                        }
                        return Math.min(longValue, j2);
                    }
                    if (m37Var2 == null) {
                        mediaInfo2 = null;
                    } else {
                        mediaInfo2 = m37Var2.a;
                    }
                    if (mediaInfo2 != null) {
                        j = mediaInfo2.e;
                    } else {
                        j = 0;
                    }
                    if (j >= 0) {
                        long longValue2 = l.longValue();
                        m37 m37Var4 = this.f;
                        if (m37Var4 != null) {
                            mediaInfo3 = m37Var4.a;
                        }
                        if (mediaInfo3 != null) {
                            j2 = mediaInfo3.e;
                        }
                        return Math.min(longValue2, j2);
                    }
                }
                return l.longValue();
            } else if (this.e != 0) {
                double d = m37Var.d;
                long j4 = m37Var.h;
                int i = m37Var.e;
                if (d != 0.0d && i == 2) {
                    return b(d, j4, mediaInfo.e);
                }
                return j4;
            }
        }
        return 0L;
    }

    public final long p() {
        m37 m37Var = this.f;
        if (m37Var != null) {
            return m37Var.b;
        }
        throw new Exception();
    }
}

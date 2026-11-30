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
public final class ogd {
    public static final String v;
    public final mf6 a;
    public final String b;
    public uq9 c;
    public final List d;
    public long e;
    public n17 f;
    public Long g;
    public r29 h;
    public int i;
    public final khd j;
    public final khd k;
    public final khd l;
    public final khd m;
    public final khd n;
    public final khd o;
    public final khd p;
    public final khd q;
    public final khd r;
    public final khd s;
    public final khd t;
    public final khd u;

    static {
        Pattern pattern = sd1.a;
        v = "urn:x-cast:com.google.cast.media";
    }

    public ogd() {
        String str = v;
        sd1.b(str);
        this.b = str;
        this.a = new mf6("MediaControlChannel", null);
        this.d = DesugarCollections.synchronizedList(new ArrayList());
        this.i = -1;
        khd khdVar = new khd(86400000L, "load");
        this.j = khdVar;
        khd khdVar2 = new khd(86400000L, "pause");
        this.k = khdVar2;
        khd khdVar3 = new khd(86400000L, "play");
        this.l = khdVar3;
        khd khdVar4 = new khd(86400000L, "stop");
        khd khdVar5 = new khd(10000L, "seek");
        this.m = khdVar5;
        khd khdVar6 = new khd(86400000L, "volume");
        this.n = khdVar6;
        khd khdVar7 = new khd(86400000L, "mute");
        this.o = khdVar7;
        khd khdVar8 = new khd(86400000L, "status");
        this.p = khdVar8;
        khd khdVar9 = new khd(86400000L, "activeTracks");
        khd khdVar10 = new khd(86400000L, "trackStyle");
        khd khdVar11 = new khd(86400000L, "queueInsert");
        khd khdVar12 = new khd(86400000L, "queueUpdate");
        this.q = khdVar12;
        khd khdVar13 = new khd(86400000L, "queueRemove");
        khd khdVar14 = new khd(86400000L, "queueReorder");
        khd khdVar15 = new khd(86400000L, "queueFetchItemIds");
        this.r = khdVar15;
        khd khdVar16 = new khd(86400000L, "queueFetchItemRange");
        this.t = khdVar16;
        this.s = new khd(86400000L, "queueFetchItems");
        khd khdVar17 = new khd(86400000L, "setPlaybackRate");
        this.u = khdVar17;
        khd khdVar18 = new khd(86400000L, "skipAd");
        k(khdVar);
        k(khdVar2);
        k(khdVar3);
        k(khdVar4);
        k(khdVar5);
        k(khdVar6);
        k(khdVar7);
        k(khdVar8);
        k(khdVar9);
        k(khdVar10);
        k(khdVar11);
        k(khdVar12);
        k(khdVar13);
        k(khdVar14);
        k(khdVar15);
        k(khdVar16);
        k(khdVar16);
        k(khdVar17);
        k(khdVar18);
        d();
    }

    public static hgd c(JSONObject jSONObject) {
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

    public final void a(vgd vgdVar, int i, Integer num) {
        JSONObject jSONObject = new JSONObject();
        long l = l();
        try {
            jSONObject.put("requestId", l);
            jSONObject.put("type", "QUEUE_UPDATE");
            jSONObject.put("mediaSessionId", p());
            if (i != 0) {
                jSONObject.put("jump", i);
            }
            String b = ewe.b(num);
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
        this.q.a(l, new z9b(this, vgdVar, false, (byte) 14));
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
        for (khd khdVar : this.d) {
            khdVar.f(2002);
        }
    }

    public final void e(String str, JSONObject jSONObject) {
        if (jSONObject.has("sequenceNumber")) {
            this.i = jSONObject.optInt("sequenceNumber", -1);
            return;
        }
        mf6 mf6Var = this.a;
        Log.w(mf6Var.a, mf6Var.d(str.concat(" message is missing a sequence number."), new Object[0]));
    }

    public final void f() {
        r29 r29Var = this.h;
        if (r29Var != null) {
            dc9 dc9Var = (dc9) r29Var.b;
            Iterator it = dc9Var.h.iterator();
            if (!it.hasNext()) {
                Iterator it2 = dc9Var.i.iterator();
                while (it2.hasNext()) {
                    ((cc9) it2.next()).c();
                }
                return;
            }
            throw uv6.l(it);
        }
    }

    public final void g() {
        r29 r29Var = this.h;
        if (r29Var != null) {
            dc9 dc9Var = (dc9) r29Var.b;
            Iterator it = dc9Var.h.iterator();
            if (!it.hasNext()) {
                Iterator it2 = dc9Var.i.iterator();
                while (it2.hasNext()) {
                    ((cc9) it2.next()).d();
                }
                return;
            }
            throw uv6.l(it);
        }
    }

    public final void h() {
        r29 r29Var = this.h;
        if (r29Var != null) {
            dc9 dc9Var = (dc9) r29Var.b;
            Iterator it = dc9Var.h.iterator();
            if (!it.hasNext()) {
                Iterator it2 = dc9Var.i.iterator();
                while (it2.hasNext()) {
                    ((cc9) it2.next()).e();
                }
                return;
            }
            throw uv6.l(it);
        }
    }

    public final void i() {
        r29 r29Var = this.h;
        if (r29Var != null) {
            dc9 dc9Var = (dc9) r29Var.b;
            Iterator it = dc9Var.j.values().iterator();
            if (it.hasNext()) {
                if (it.next() == null) {
                    if (!dc9Var.h()) {
                        if (!dc9Var.h()) {
                            throw null;
                        }
                        throw null;
                    }
                    throw null;
                }
                wtb.o();
                return;
            }
            Iterator it2 = dc9Var.h.iterator();
            if (!it2.hasNext()) {
                Iterator it3 = dc9Var.i.iterator();
                while (it3.hasNext()) {
                    ((cc9) it3.next()).g();
                }
                return;
            }
            throw uv6.l(it2);
        }
    }

    public final void k(khd khdVar) {
        this.d.add(khdVar);
    }

    public final long l() {
        uq9 uq9Var = this.c;
        if (uq9Var == null) {
            mf6 mf6Var = this.a;
            Log.e(mf6Var.a, mf6Var.d("Attempt to generate requestId without a sink", new Object[0]));
            return 0L;
        }
        return ((AtomicLong) uq9Var.c).getAndIncrement();
    }

    public final void m() {
        synchronized (this.d) {
            for (khd khdVar : this.d) {
                khdVar.f(2002);
            }
        }
        d();
    }

    public final void n(long j, String str) {
        uq9 uq9Var = this.c;
        if (uq9Var == null) {
            mf6 mf6Var = this.a;
            Log.e(mf6Var.a, mf6Var.d("Attempt to send text message without a sink", new Object[0]));
            return;
        }
        omd omdVar = (omd) uq9Var.b;
        if (omdVar != null) {
            String str2 = this.b;
            sd1.b(str2);
            if (!TextUtils.isEmpty(str)) {
                if (str.length() <= 524288) {
                    lmb b = mmb.b();
                    b.a = new vjd(omdVar, str2, str, (byte) 1);
                    b.d = (char) 8405;
                    omdVar.e(1, b.a()).addOnFailureListener(new hh2(uq9Var, j, (byte) 9));
                    return;
                }
                mf6 mf6Var2 = omd.H;
                Log.w(mf6Var2.a, mf6Var2.d("Message send failed. Message exceeds maximum size", new Object[0]));
                kr5.i("Message exceeds maximum size524288");
                return;
            }
            kr5.i("The message payload cannot be null or empty");
            return;
        }
        wtb.i("Device is not connected");
    }

    public final long o() {
        MediaInfo mediaInfo;
        MediaInfo mediaInfo2;
        long j;
        mu6 mu6Var;
        n17 n17Var = this.f;
        MediaInfo mediaInfo3 = null;
        if (n17Var == null) {
            mediaInfo = null;
        } else {
            mediaInfo = n17Var.a;
        }
        long j2 = 0;
        if (mediaInfo != null && n17Var != null) {
            Long l = this.g;
            if (l != null) {
                if (l.equals(4294967296000L)) {
                    n17 n17Var2 = this.f;
                    if (n17Var2.L != null) {
                        long longValue = l.longValue();
                        n17 n17Var3 = this.f;
                        if (n17Var3 != null && (mu6Var = n17Var3.L) != null) {
                            long j3 = mu6Var.b;
                            j2 = !mu6Var.d ? b(1.0d, j3, -1L) : j3;
                        }
                        return Math.min(longValue, j2);
                    }
                    if (n17Var2 == null) {
                        mediaInfo2 = null;
                    } else {
                        mediaInfo2 = n17Var2.a;
                    }
                    if (mediaInfo2 != null) {
                        j = mediaInfo2.e;
                    } else {
                        j = 0;
                    }
                    if (j >= 0) {
                        long longValue2 = l.longValue();
                        n17 n17Var4 = this.f;
                        if (n17Var4 != null) {
                            mediaInfo3 = n17Var4.a;
                        }
                        if (mediaInfo3 != null) {
                            j2 = mediaInfo3.e;
                        }
                        return Math.min(longValue2, j2);
                    }
                }
                return l.longValue();
            } else if (this.e != 0) {
                double d = n17Var.d;
                long j4 = n17Var.h;
                int i = n17Var.e;
                if (d != 0.0d && i == 2) {
                    return b(d, j4, mediaInfo.e);
                }
                return j4;
            }
        }
        return 0L;
    }

    public final long p() {
        n17 n17Var = this.f;
        if (n17Var != null) {
            return n17Var.b;
        }
        throw new Exception();
    }
}

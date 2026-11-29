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
public final class ahd {
    public static final String v;
    public final hg6 a;
    public final String b;
    public gq9 c;
    public final List d;
    public long e;
    public g27 f;
    public Long g;
    public ha9 h;
    public int i;
    public final whd j;
    public final whd k;
    public final whd l;
    public final whd m;
    public final whd n;
    public final whd o;
    public final whd p;
    public final whd q;
    public final whd r;
    public final whd s;
    public final whd t;
    public final whd u;

    static {
        Pattern pattern = re1.a;
        v = "urn:x-cast:com.google.cast.media";
    }

    public ahd() {
        String str = v;
        re1.b(str);
        this.b = str;
        this.a = new hg6("MediaControlChannel", null);
        this.d = DesugarCollections.synchronizedList(new ArrayList());
        this.i = -1;
        whd whdVar = new whd(86400000L, "load");
        this.j = whdVar;
        whd whdVar2 = new whd(86400000L, "pause");
        this.k = whdVar2;
        whd whdVar3 = new whd(86400000L, "play");
        this.l = whdVar3;
        whd whdVar4 = new whd(86400000L, "stop");
        whd whdVar5 = new whd(10000L, "seek");
        this.m = whdVar5;
        whd whdVar6 = new whd(86400000L, "volume");
        this.n = whdVar6;
        whd whdVar7 = new whd(86400000L, "mute");
        this.o = whdVar7;
        whd whdVar8 = new whd(86400000L, "status");
        this.p = whdVar8;
        whd whdVar9 = new whd(86400000L, "activeTracks");
        whd whdVar10 = new whd(86400000L, "trackStyle");
        whd whdVar11 = new whd(86400000L, "queueInsert");
        whd whdVar12 = new whd(86400000L, "queueUpdate");
        this.q = whdVar12;
        whd whdVar13 = new whd(86400000L, "queueRemove");
        whd whdVar14 = new whd(86400000L, "queueReorder");
        whd whdVar15 = new whd(86400000L, "queueFetchItemIds");
        this.r = whdVar15;
        whd whdVar16 = new whd(86400000L, "queueFetchItemRange");
        this.t = whdVar16;
        this.s = new whd(86400000L, "queueFetchItems");
        whd whdVar17 = new whd(86400000L, "setPlaybackRate");
        this.u = whdVar17;
        whd whdVar18 = new whd(86400000L, "skipAd");
        k(whdVar);
        k(whdVar2);
        k(whdVar3);
        k(whdVar4);
        k(whdVar5);
        k(whdVar6);
        k(whdVar7);
        k(whdVar8);
        k(whdVar9);
        k(whdVar10);
        k(whdVar11);
        k(whdVar12);
        k(whdVar13);
        k(whdVar14);
        k(whdVar15);
        k(whdVar16);
        k(whdVar16);
        k(whdVar17);
        k(whdVar18);
        d();
    }

    public static tgd c(JSONObject jSONObject) {
        MediaError.b(jSONObject);
        ?? obj = new Object();
        Pattern pattern = re1.a;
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

    public final void a(hhd hhdVar, int i, Integer num) {
        JSONObject jSONObject = new JSONObject();
        long l = l();
        try {
            jSONObject.put("requestId", l);
            jSONObject.put("type", "QUEUE_UPDATE");
            jSONObject.put("mediaSessionId", p());
            if (i != 0) {
                jSONObject.put("jump", i);
            }
            String b = rwe.b(num);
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
        this.q.a(l, new ufb(this, hhdVar, (byte) 13));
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
        for (whd whdVar : this.d) {
            whdVar.f(2002);
        }
    }

    public final void e(String str, JSONObject jSONObject) {
        if (jSONObject.has("sequenceNumber")) {
            this.i = jSONObject.optInt("sequenceNumber", -1);
            return;
        }
        hg6 hg6Var = this.a;
        Log.w(hg6Var.a, hg6Var.d(str.concat(" message is missing a sequence number."), new Object[0]));
    }

    public final void f() {
        ha9 ha9Var = this.h;
        if (ha9Var != null) {
            nc9 nc9Var = (nc9) ha9Var.b;
            Iterator it = nc9Var.h.iterator();
            if (!it.hasNext()) {
                Iterator it2 = nc9Var.i.iterator();
                while (it2.hasNext()) {
                    ((mc9) it2.next()).c();
                }
                return;
            }
            throw ow6.l(it);
        }
    }

    public final void g() {
        ha9 ha9Var = this.h;
        if (ha9Var != null) {
            nc9 nc9Var = (nc9) ha9Var.b;
            Iterator it = nc9Var.h.iterator();
            if (!it.hasNext()) {
                Iterator it2 = nc9Var.i.iterator();
                while (it2.hasNext()) {
                    ((mc9) it2.next()).d();
                }
                return;
            }
            throw ow6.l(it);
        }
    }

    public final void h() {
        ha9 ha9Var = this.h;
        if (ha9Var != null) {
            nc9 nc9Var = (nc9) ha9Var.b;
            Iterator it = nc9Var.h.iterator();
            if (!it.hasNext()) {
                Iterator it2 = nc9Var.i.iterator();
                while (it2.hasNext()) {
                    ((mc9) it2.next()).e();
                }
                return;
            }
            throw ow6.l(it);
        }
    }

    public final void i() {
        ha9 ha9Var = this.h;
        if (ha9Var != null) {
            nc9 nc9Var = (nc9) ha9Var.b;
            Iterator it = nc9Var.j.values().iterator();
            if (it.hasNext()) {
                if (it.next() == null) {
                    if (!nc9Var.h()) {
                        if (!nc9Var.h()) {
                            throw null;
                        }
                        throw null;
                    }
                    throw null;
                }
                xjc.d();
                return;
            }
            Iterator it2 = nc9Var.h.iterator();
            if (!it2.hasNext()) {
                Iterator it3 = nc9Var.i.iterator();
                while (it3.hasNext()) {
                    ((mc9) it3.next()).g();
                }
                return;
            }
            throw ow6.l(it2);
        }
    }

    public final void k(whd whdVar) {
        this.d.add(whdVar);
    }

    public final long l() {
        gq9 gq9Var = this.c;
        if (gq9Var == null) {
            hg6 hg6Var = this.a;
            Log.e(hg6Var.a, hg6Var.d("Attempt to generate requestId without a sink", new Object[0]));
            return 0L;
        }
        return ((AtomicLong) gq9Var.c).getAndIncrement();
    }

    public final void m() {
        synchronized (this.d) {
            for (whd whdVar : this.d) {
                whdVar.f(2002);
            }
        }
        d();
    }

    public final void n(long j, String str) {
        gq9 gq9Var = this.c;
        if (gq9Var == null) {
            hg6 hg6Var = this.a;
            Log.e(hg6Var.a, hg6Var.d("Attempt to send text message without a sink", new Object[0]));
            return;
        }
        and andVar = (and) gq9Var.b;
        if (andVar != null) {
            String str2 = this.b;
            re1.b(str2);
            if (!TextUtils.isEmpty(str)) {
                if (str.length() <= 524288) {
                    xmb b = ymb.b();
                    b.a = new hkd(andVar, str2, str, (byte) 1);
                    b.d = (char) 8405;
                    andVar.e(1, b.a()).addOnFailureListener(new gi2(gq9Var, j, (byte) 8));
                    return;
                }
                hg6 hg6Var2 = and.H;
                Log.w(hg6Var2.a, hg6Var2.d("Message send failed. Message exceeds maximum size", new Object[0]));
                no5.i("Message exceeds maximum size524288");
                return;
            }
            no5.i("The message payload cannot be null or empty");
            return;
        }
        okb.g("Device is not connected");
    }

    public final long o() {
        MediaInfo mediaInfo;
        MediaInfo mediaInfo2;
        long j;
        gv6 gv6Var;
        g27 g27Var = this.f;
        MediaInfo mediaInfo3 = null;
        if (g27Var == null) {
            mediaInfo = null;
        } else {
            mediaInfo = g27Var.a;
        }
        long j2 = 0;
        if (mediaInfo != null && g27Var != null) {
            Long l = this.g;
            if (l != null) {
                if (l.equals(4294967296000L)) {
                    g27 g27Var2 = this.f;
                    if (g27Var2.L != null) {
                        long longValue = l.longValue();
                        g27 g27Var3 = this.f;
                        if (g27Var3 != null && (gv6Var = g27Var3.L) != null) {
                            long j3 = gv6Var.b;
                            j2 = !gv6Var.d ? b(1.0d, j3, -1L) : j3;
                        }
                        return Math.min(longValue, j2);
                    }
                    if (g27Var2 == null) {
                        mediaInfo2 = null;
                    } else {
                        mediaInfo2 = g27Var2.a;
                    }
                    if (mediaInfo2 != null) {
                        j = mediaInfo2.e;
                    } else {
                        j = 0;
                    }
                    if (j >= 0) {
                        long longValue2 = l.longValue();
                        g27 g27Var4 = this.f;
                        if (g27Var4 != null) {
                            mediaInfo3 = g27Var4.a;
                        }
                        if (mediaInfo3 != null) {
                            j2 = mediaInfo3.e;
                        }
                        return Math.min(longValue2, j2);
                    }
                }
                return l.longValue();
            } else if (this.e != 0) {
                double d = g27Var.d;
                long j4 = g27Var.h;
                int i = g27Var.e;
                if (d != 0.0d && i == 2) {
                    return b(d, j4, mediaInfo.e);
                }
                return j4;
            }
        }
        return 0L;
    }

    public final long p() {
        g27 g27Var = this.f;
        if (g27Var != null) {
            return g27Var.b;
        }
        throw new Exception();
    }
}

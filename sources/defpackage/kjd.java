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
public final class kjd {
    public static final String v;
    public final oh6 a;
    public final String b;
    public is9 c;
    public final List d;
    public long e;
    public m37 f;
    public Long g;
    public bc9 h;
    public int i;
    public final gkd j;
    public final gkd k;
    public final gkd l;
    public final gkd m;
    public final gkd n;
    public final gkd o;
    public final gkd p;
    public final gkd q;
    public final gkd r;
    public final gkd s;
    public final gkd t;
    public final gkd u;

    static {
        Pattern pattern = ee1.a;
        v = "urn:x-cast:com.google.cast.media";
    }

    public kjd() {
        String str = v;
        ee1.b(str);
        this.b = str;
        this.a = new oh6("MediaControlChannel", null);
        this.d = DesugarCollections.synchronizedList(new ArrayList());
        this.i = -1;
        gkd gkdVar = new gkd(86400000L, "load");
        this.j = gkdVar;
        gkd gkdVar2 = new gkd(86400000L, "pause");
        this.k = gkdVar2;
        gkd gkdVar3 = new gkd(86400000L, "play");
        this.l = gkdVar3;
        gkd gkdVar4 = new gkd(86400000L, "stop");
        gkd gkdVar5 = new gkd(10000L, "seek");
        this.m = gkdVar5;
        gkd gkdVar6 = new gkd(86400000L, "volume");
        this.n = gkdVar6;
        gkd gkdVar7 = new gkd(86400000L, "mute");
        this.o = gkdVar7;
        gkd gkdVar8 = new gkd(86400000L, "status");
        this.p = gkdVar8;
        gkd gkdVar9 = new gkd(86400000L, "activeTracks");
        gkd gkdVar10 = new gkd(86400000L, "trackStyle");
        gkd gkdVar11 = new gkd(86400000L, "queueInsert");
        gkd gkdVar12 = new gkd(86400000L, "queueUpdate");
        this.q = gkdVar12;
        gkd gkdVar13 = new gkd(86400000L, "queueRemove");
        gkd gkdVar14 = new gkd(86400000L, "queueReorder");
        gkd gkdVar15 = new gkd(86400000L, "queueFetchItemIds");
        this.r = gkdVar15;
        gkd gkdVar16 = new gkd(86400000L, "queueFetchItemRange");
        this.t = gkdVar16;
        this.s = new gkd(86400000L, "queueFetchItems");
        gkd gkdVar17 = new gkd(86400000L, "setPlaybackRate");
        this.u = gkdVar17;
        gkd gkdVar18 = new gkd(86400000L, "skipAd");
        k(gkdVar);
        k(gkdVar2);
        k(gkdVar3);
        k(gkdVar4);
        k(gkdVar5);
        k(gkdVar6);
        k(gkdVar7);
        k(gkdVar8);
        k(gkdVar9);
        k(gkdVar10);
        k(gkdVar11);
        k(gkdVar12);
        k(gkdVar13);
        k(gkdVar14);
        k(gkdVar15);
        k(gkdVar16);
        k(gkdVar16);
        k(gkdVar17);
        k(gkdVar18);
        d();
    }

    public static djd c(JSONObject jSONObject) {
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

    public final void a(rjd rjdVar, int i, Integer num) {
        JSONObject jSONObject = new JSONObject();
        long l = l();
        try {
            jSONObject.put("requestId", l);
            jSONObject.put("type", "QUEUE_UPDATE");
            jSONObject.put("mediaSessionId", p());
            if (i != 0) {
                jSONObject.put("jump", i);
            }
            String b = gze.b(num);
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
        this.q.a(l, new xhb(this, rjdVar, (byte) 13));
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
        for (gkd gkdVar : this.d) {
            gkdVar.f(2002);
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
        bc9 bc9Var = this.h;
        if (bc9Var != null) {
            pe9 pe9Var = (pe9) bc9Var.b;
            Iterator it = pe9Var.h.iterator();
            if (!it.hasNext()) {
                Iterator it2 = pe9Var.i.iterator();
                while (it2.hasNext()) {
                    ((oe9) it2.next()).c();
                }
                return;
            }
            throw rw6.l(it);
        }
    }

    public final void g() {
        bc9 bc9Var = this.h;
        if (bc9Var != null) {
            pe9 pe9Var = (pe9) bc9Var.b;
            Iterator it = pe9Var.h.iterator();
            if (!it.hasNext()) {
                Iterator it2 = pe9Var.i.iterator();
                while (it2.hasNext()) {
                    ((oe9) it2.next()).d();
                }
                return;
            }
            throw rw6.l(it);
        }
    }

    public final void h() {
        bc9 bc9Var = this.h;
        if (bc9Var != null) {
            pe9 pe9Var = (pe9) bc9Var.b;
            Iterator it = pe9Var.h.iterator();
            if (!it.hasNext()) {
                Iterator it2 = pe9Var.i.iterator();
                while (it2.hasNext()) {
                    ((oe9) it2.next()).e();
                }
                return;
            }
            throw rw6.l(it);
        }
    }

    public final void i() {
        bc9 bc9Var = this.h;
        if (bc9Var != null) {
            pe9 pe9Var = (pe9) bc9Var.b;
            Iterator it = pe9Var.j.values().iterator();
            if (it.hasNext()) {
                if (it.next() == null) {
                    if (!pe9Var.h()) {
                        if (!pe9Var.h()) {
                            throw null;
                        }
                        throw null;
                    }
                    throw null;
                }
                nic.d();
                return;
            }
            Iterator it2 = pe9Var.h.iterator();
            if (!it2.hasNext()) {
                Iterator it3 = pe9Var.i.iterator();
                while (it3.hasNext()) {
                    ((oe9) it3.next()).g();
                }
                return;
            }
            throw rw6.l(it2);
        }
    }

    public final void k(gkd gkdVar) {
        this.d.add(gkdVar);
    }

    public final long l() {
        is9 is9Var = this.c;
        if (is9Var == null) {
            oh6 oh6Var = this.a;
            Log.e(oh6Var.a, oh6Var.d("Attempt to generate requestId without a sink", new Object[0]));
            return 0L;
        }
        return ((AtomicLong) is9Var.c).getAndIncrement();
    }

    public final void m() {
        synchronized (this.d) {
            for (gkd gkdVar : this.d) {
                gkdVar.f(2002);
            }
        }
        d();
    }

    public final void n(long j, String str) {
        is9 is9Var = this.c;
        if (is9Var == null) {
            oh6 oh6Var = this.a;
            Log.e(oh6Var.a, oh6Var.d("Attempt to send text message without a sink", new Object[0]));
            return;
        }
        lpd lpdVar = (lpd) is9Var.b;
        if (lpdVar != null) {
            String str2 = this.b;
            ee1.b(str2);
            if (!TextUtils.isEmpty(str)) {
                if (str.length() <= 524288) {
                    apb b = bpb.b();
                    b.a = new rmd(lpdVar, str2, str, (byte) 1);
                    b.d = (char) 8405;
                    lpdVar.e(1, b.a()).addOnFailureListener(new bi2(is9Var, j, (byte) 9));
                    return;
                }
                oh6 oh6Var2 = lpd.H;
                Log.w(oh6Var2.a, oh6Var2.d("Message send failed. Message exceeds maximum size", new Object[0]));
                te6.i("Message exceeds maximum size524288");
                return;
            }
            te6.i("The message payload cannot be null or empty");
            return;
        }
        rmb.g("Device is not connected");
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

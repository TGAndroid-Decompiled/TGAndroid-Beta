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
public final class jjd {
    public static final String v;
    public final ph6 a;
    public final String b;
    public gs9 c;
    public final List d;
    public long e;
    public n37 f;
    public Long g;
    public ac9 h;
    public int i;
    public final fkd j;
    public final fkd k;
    public final fkd l;
    public final fkd m;
    public final fkd n;
    public final fkd o;
    public final fkd p;
    public final fkd q;
    public final fkd r;
    public final fkd s;
    public final fkd t;
    public final fkd u;

    static {
        Pattern pattern = ee1.a;
        v = "urn:x-cast:com.google.cast.media";
    }

    public jjd() {
        String str = v;
        ee1.b(str);
        this.b = str;
        this.a = new ph6("MediaControlChannel", null);
        this.d = DesugarCollections.synchronizedList(new ArrayList());
        this.i = -1;
        fkd fkdVar = new fkd(86400000L, "load");
        this.j = fkdVar;
        fkd fkdVar2 = new fkd(86400000L, "pause");
        this.k = fkdVar2;
        fkd fkdVar3 = new fkd(86400000L, "play");
        this.l = fkdVar3;
        fkd fkdVar4 = new fkd(86400000L, "stop");
        fkd fkdVar5 = new fkd(10000L, "seek");
        this.m = fkdVar5;
        fkd fkdVar6 = new fkd(86400000L, "volume");
        this.n = fkdVar6;
        fkd fkdVar7 = new fkd(86400000L, "mute");
        this.o = fkdVar7;
        fkd fkdVar8 = new fkd(86400000L, "status");
        this.p = fkdVar8;
        fkd fkdVar9 = new fkd(86400000L, "activeTracks");
        fkd fkdVar10 = new fkd(86400000L, "trackStyle");
        fkd fkdVar11 = new fkd(86400000L, "queueInsert");
        fkd fkdVar12 = new fkd(86400000L, "queueUpdate");
        this.q = fkdVar12;
        fkd fkdVar13 = new fkd(86400000L, "queueRemove");
        fkd fkdVar14 = new fkd(86400000L, "queueReorder");
        fkd fkdVar15 = new fkd(86400000L, "queueFetchItemIds");
        this.r = fkdVar15;
        fkd fkdVar16 = new fkd(86400000L, "queueFetchItemRange");
        this.t = fkdVar16;
        this.s = new fkd(86400000L, "queueFetchItems");
        fkd fkdVar17 = new fkd(86400000L, "setPlaybackRate");
        this.u = fkdVar17;
        fkd fkdVar18 = new fkd(86400000L, "skipAd");
        k(fkdVar);
        k(fkdVar2);
        k(fkdVar3);
        k(fkdVar4);
        k(fkdVar5);
        k(fkdVar6);
        k(fkdVar7);
        k(fkdVar8);
        k(fkdVar9);
        k(fkdVar10);
        k(fkdVar11);
        k(fkdVar12);
        k(fkdVar13);
        k(fkdVar14);
        k(fkdVar15);
        k(fkdVar16);
        k(fkdVar16);
        k(fkdVar17);
        k(fkdVar18);
        d();
    }

    public static cjd c(JSONObject jSONObject) {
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

    public final void a(qjd qjdVar, int i, Integer num) {
        JSONObject jSONObject = new JSONObject();
        long l = l();
        try {
            jSONObject.put("requestId", l);
            jSONObject.put("type", "QUEUE_UPDATE");
            jSONObject.put("mediaSessionId", p());
            if (i != 0) {
                jSONObject.put("jump", i);
            }
            String b = fze.b(num);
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
        this.q.a(l, new whb(this, qjdVar, (byte) 13));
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
        for (fkd fkdVar : this.d) {
            fkdVar.f(2002);
        }
    }

    public final void e(String str, JSONObject jSONObject) {
        if (jSONObject.has("sequenceNumber")) {
            this.i = jSONObject.optInt("sequenceNumber", -1);
            return;
        }
        ph6 ph6Var = this.a;
        Log.w(ph6Var.a, ph6Var.d(str.concat(" message is missing a sequence number."), new Object[0]));
    }

    public final void f() {
        ac9 ac9Var = this.h;
        if (ac9Var != null) {
            oe9 oe9Var = (oe9) ac9Var.b;
            Iterator it = oe9Var.h.iterator();
            if (!it.hasNext()) {
                Iterator it2 = oe9Var.i.iterator();
                while (it2.hasNext()) {
                    ((ne9) it2.next()).c();
                }
                return;
            }
            throw sw6.l(it);
        }
    }

    public final void g() {
        ac9 ac9Var = this.h;
        if (ac9Var != null) {
            oe9 oe9Var = (oe9) ac9Var.b;
            Iterator it = oe9Var.h.iterator();
            if (!it.hasNext()) {
                Iterator it2 = oe9Var.i.iterator();
                while (it2.hasNext()) {
                    ((ne9) it2.next()).d();
                }
                return;
            }
            throw sw6.l(it);
        }
    }

    public final void h() {
        ac9 ac9Var = this.h;
        if (ac9Var != null) {
            oe9 oe9Var = (oe9) ac9Var.b;
            Iterator it = oe9Var.h.iterator();
            if (!it.hasNext()) {
                Iterator it2 = oe9Var.i.iterator();
                while (it2.hasNext()) {
                    ((ne9) it2.next()).e();
                }
                return;
            }
            throw sw6.l(it);
        }
    }

    public final void i() {
        ac9 ac9Var = this.h;
        if (ac9Var != null) {
            oe9 oe9Var = (oe9) ac9Var.b;
            Iterator it = oe9Var.j.values().iterator();
            if (it.hasNext()) {
                if (it.next() == null) {
                    if (!oe9Var.h()) {
                        if (!oe9Var.h()) {
                            throw null;
                        }
                        throw null;
                    }
                    throw null;
                }
                kic.d();
                return;
            }
            Iterator it2 = oe9Var.h.iterator();
            if (!it2.hasNext()) {
                Iterator it3 = oe9Var.i.iterator();
                while (it3.hasNext()) {
                    ((ne9) it3.next()).g();
                }
                return;
            }
            throw sw6.l(it2);
        }
    }

    public final void k(fkd fkdVar) {
        this.d.add(fkdVar);
    }

    public final long l() {
        gs9 gs9Var = this.c;
        if (gs9Var == null) {
            ph6 ph6Var = this.a;
            Log.e(ph6Var.a, ph6Var.d("Attempt to generate requestId without a sink", new Object[0]));
            return 0L;
        }
        return ((AtomicLong) gs9Var.c).getAndIncrement();
    }

    public final void m() {
        synchronized (this.d) {
            for (fkd fkdVar : this.d) {
                fkdVar.f(2002);
            }
        }
        d();
    }

    public final void n(long j, String str) {
        gs9 gs9Var = this.c;
        if (gs9Var == null) {
            ph6 ph6Var = this.a;
            Log.e(ph6Var.a, ph6Var.d("Attempt to send text message without a sink", new Object[0]));
            return;
        }
        kpd kpdVar = (kpd) gs9Var.b;
        if (kpdVar != null) {
            String str2 = this.b;
            ee1.b(str2);
            if (!TextUtils.isEmpty(str)) {
                if (str.length() <= 524288) {
                    zob b = apb.b();
                    b.a = new qmd(kpdVar, str2, str, (byte) 1);
                    b.d = (char) 8405;
                    kpdVar.e(1, b.a()).addOnFailureListener(new bi2(gs9Var, j, (byte) 9));
                    return;
                }
                ph6 ph6Var2 = kpd.H;
                Log.w(ph6Var2.a, ph6Var2.d("Message send failed. Message exceeds maximum size", new Object[0]));
                ue6.j("Message exceeds maximum size524288");
                return;
            }
            ue6.j("The message payload cannot be null or empty");
            return;
        }
        qmb.g("Device is not connected");
    }

    public final long o() {
        MediaInfo mediaInfo;
        MediaInfo mediaInfo2;
        long j;
        mw6 mw6Var;
        n37 n37Var = this.f;
        MediaInfo mediaInfo3 = null;
        if (n37Var == null) {
            mediaInfo = null;
        } else {
            mediaInfo = n37Var.a;
        }
        long j2 = 0;
        if (mediaInfo != null && n37Var != null) {
            Long l = this.g;
            if (l != null) {
                if (l.equals(4294967296000L)) {
                    n37 n37Var2 = this.f;
                    if (n37Var2.L != null) {
                        long longValue = l.longValue();
                        n37 n37Var3 = this.f;
                        if (n37Var3 != null && (mw6Var = n37Var3.L) != null) {
                            long j3 = mw6Var.b;
                            j2 = !mw6Var.d ? b(1.0d, j3, -1L) : j3;
                        }
                        return Math.min(longValue, j2);
                    }
                    if (n37Var2 == null) {
                        mediaInfo2 = null;
                    } else {
                        mediaInfo2 = n37Var2.a;
                    }
                    if (mediaInfo2 != null) {
                        j = mediaInfo2.e;
                    } else {
                        j = 0;
                    }
                    if (j >= 0) {
                        long longValue2 = l.longValue();
                        n37 n37Var4 = this.f;
                        if (n37Var4 != null) {
                            mediaInfo3 = n37Var4.a;
                        }
                        if (mediaInfo3 != null) {
                            j2 = mediaInfo3.e;
                        }
                        return Math.min(longValue2, j2);
                    }
                }
                return l.longValue();
            } else if (this.e != 0) {
                double d = n37Var.d;
                long j4 = n37Var.h;
                int i = n37Var.e;
                if (d != 0.0d && i == 2) {
                    return b(d, j4, mediaInfo.e);
                }
                return j4;
            }
        }
        return 0L;
    }

    public final long p() {
        n37 n37Var = this.f;
        if (n37Var != null) {
            return n37Var.b;
        }
        throw new Exception();
    }
}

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
public final class emd {
    public static final String v;
    public final zi6 a;
    public final String b;
    public ou9 c;
    public final List d;
    public long e;
    public x47 f;
    public Long g;
    public crd h;
    public int i;
    public final and j;
    public final and k;
    public final and l;
    public final and m;
    public final and n;
    public final and o;
    public final and p;
    public final and q;
    public final and r;
    public final and s;
    public final and t;
    public final and u;

    static {
        Pattern pattern = we1.a;
        v = "urn:x-cast:com.google.cast.media";
    }

    public emd() {
        String str = v;
        we1.b(str);
        this.b = str;
        this.a = new zi6("MediaControlChannel", null);
        this.d = DesugarCollections.synchronizedList(new ArrayList());
        this.i = -1;
        and andVar = new and(86400000L, "load");
        this.j = andVar;
        and andVar2 = new and(86400000L, "pause");
        this.k = andVar2;
        and andVar3 = new and(86400000L, "play");
        this.l = andVar3;
        and andVar4 = new and(86400000L, "stop");
        and andVar5 = new and(10000L, "seek");
        this.m = andVar5;
        and andVar6 = new and(86400000L, "volume");
        this.n = andVar6;
        and andVar7 = new and(86400000L, "mute");
        this.o = andVar7;
        and andVar8 = new and(86400000L, "status");
        this.p = andVar8;
        and andVar9 = new and(86400000L, "activeTracks");
        and andVar10 = new and(86400000L, "trackStyle");
        and andVar11 = new and(86400000L, "queueInsert");
        and andVar12 = new and(86400000L, "queueUpdate");
        this.q = andVar12;
        and andVar13 = new and(86400000L, "queueRemove");
        and andVar14 = new and(86400000L, "queueReorder");
        and andVar15 = new and(86400000L, "queueFetchItemIds");
        this.r = andVar15;
        and andVar16 = new and(86400000L, "queueFetchItemRange");
        this.t = andVar16;
        this.s = new and(86400000L, "queueFetchItems");
        and andVar17 = new and(86400000L, "setPlaybackRate");
        this.u = andVar17;
        and andVar18 = new and(86400000L, "skipAd");
        k(andVar);
        k(andVar2);
        k(andVar3);
        k(andVar4);
        k(andVar5);
        k(andVar6);
        k(andVar7);
        k(andVar8);
        k(andVar9);
        k(andVar10);
        k(andVar11);
        k(andVar12);
        k(andVar13);
        k(andVar14);
        k(andVar15);
        k(andVar16);
        k(andVar16);
        k(andVar17);
        k(andVar18);
        d();
    }

    public static wld c(JSONObject jSONObject) {
        MediaError.b(jSONObject);
        ?? obj = new Object();
        Pattern pattern = we1.a;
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

    public final void a(lmd lmdVar, int i, Integer num) {
        JSONObject jSONObject = new JSONObject();
        long l = l();
        try {
            jSONObject.put("requestId", l);
            jSONObject.put("type", "QUEUE_UPDATE");
            jSONObject.put("mediaSessionId", p());
            if (i != 0) {
                jSONObject.put("jump", i);
            }
            String b = y1f.b(num);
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
        this.q.a(l, new cxa(this, lmdVar, false, (byte) 14));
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
        for (and andVar : this.d) {
            andVar.f(2002);
        }
    }

    public final void e(String str, JSONObject jSONObject) {
        if (jSONObject.has("sequenceNumber")) {
            this.i = jSONObject.optInt("sequenceNumber", -1);
            return;
        }
        zi6 zi6Var = this.a;
        Log.w(zi6Var.a, zi6Var.d(str.concat(" message is missing a sequence number."), new Object[0]));
    }

    public final void f() {
        crd crdVar = this.h;
        if (crdVar != null) {
            vg9 vg9Var = (vg9) crdVar.a;
            Iterator it = vg9Var.h.iterator();
            if (!it.hasNext()) {
                Iterator it2 = vg9Var.i.iterator();
                while (it2.hasNext()) {
                    ((ug9) it2.next()).c();
                }
                return;
            }
            throw ez6.l(it);
        }
    }

    public final void g() {
        crd crdVar = this.h;
        if (crdVar != null) {
            vg9 vg9Var = (vg9) crdVar.a;
            Iterator it = vg9Var.h.iterator();
            if (!it.hasNext()) {
                Iterator it2 = vg9Var.i.iterator();
                while (it2.hasNext()) {
                    ((ug9) it2.next()).d();
                }
                return;
            }
            throw ez6.l(it);
        }
    }

    public final void h() {
        crd crdVar = this.h;
        if (crdVar != null) {
            vg9 vg9Var = (vg9) crdVar.a;
            Iterator it = vg9Var.h.iterator();
            if (!it.hasNext()) {
                Iterator it2 = vg9Var.i.iterator();
                while (it2.hasNext()) {
                    ((ug9) it2.next()).e();
                }
                return;
            }
            throw ez6.l(it);
        }
    }

    public final void i() {
        crd crdVar = this.h;
        if (crdVar != null) {
            vg9 vg9Var = (vg9) crdVar.a;
            Iterator it = vg9Var.j.values().iterator();
            if (it.hasNext()) {
                if (it.next() == null) {
                    if (!vg9Var.h()) {
                        if (!vg9Var.h()) {
                            throw null;
                        }
                        throw null;
                    }
                    throw null;
                }
                lec.d();
                return;
            }
            Iterator it2 = vg9Var.h.iterator();
            if (!it2.hasNext()) {
                Iterator it3 = vg9Var.i.iterator();
                while (it3.hasNext()) {
                    ((ug9) it3.next()).g();
                }
                return;
            }
            throw ez6.l(it2);
        }
    }

    public final void k(and andVar) {
        this.d.add(andVar);
    }

    public final long l() {
        ou9 ou9Var = this.c;
        if (ou9Var == null) {
            zi6 zi6Var = this.a;
            Log.e(zi6Var.a, zi6Var.d("Attempt to generate requestId without a sink", new Object[0]));
            return 0L;
        }
        return ((AtomicLong) ou9Var.c).getAndIncrement();
    }

    public final void m() {
        synchronized (this.d) {
            for (and andVar : this.d) {
                andVar.f(2002);
            }
        }
        d();
    }

    public final void n(long j, String str) {
        ou9 ou9Var = this.c;
        if (ou9Var == null) {
            zi6 zi6Var = this.a;
            Log.e(zi6Var.a, zi6Var.d("Attempt to send text message without a sink", new Object[0]));
            return;
        }
        fsd fsdVar = (fsd) ou9Var.b;
        if (fsdVar != null) {
            String str2 = this.b;
            we1.b(str2);
            if (!TextUtils.isEmpty(str)) {
                if (str.length() <= 524288) {
                    nrb b = orb.b();
                    b.a = new lpd(fsdVar, str2, str, (byte) 1);
                    b.d = (char) 8405;
                    fsdVar.e(1, b.a()).addOnFailureListener(new ti2(ou9Var, j, (byte) 9));
                    return;
                }
                zi6 zi6Var2 = fsd.H;
                Log.w(zi6Var2.a, zi6Var2.d("Message send failed. Message exceeds maximum size", new Object[0]));
                eg6.i("Message exceeds maximum size524288");
                return;
            }
            eg6.i("The message payload cannot be null or empty");
            return;
        }
        fpb.c("Device is not connected");
    }

    public final long o() {
        MediaInfo mediaInfo;
        MediaInfo mediaInfo2;
        long j;
        wx6 wx6Var;
        x47 x47Var = this.f;
        MediaInfo mediaInfo3 = null;
        if (x47Var == null) {
            mediaInfo = null;
        } else {
            mediaInfo = x47Var.a;
        }
        long j2 = 0;
        if (mediaInfo != null && x47Var != null) {
            Long l = this.g;
            if (l != null) {
                if (l.equals(4294967296000L)) {
                    x47 x47Var2 = this.f;
                    if (x47Var2.L != null) {
                        long longValue = l.longValue();
                        x47 x47Var3 = this.f;
                        if (x47Var3 != null && (wx6Var = x47Var3.L) != null) {
                            long j3 = wx6Var.b;
                            j2 = !wx6Var.d ? b(1.0d, j3, -1L) : j3;
                        }
                        return Math.min(longValue, j2);
                    }
                    if (x47Var2 == null) {
                        mediaInfo2 = null;
                    } else {
                        mediaInfo2 = x47Var2.a;
                    }
                    if (mediaInfo2 != null) {
                        j = mediaInfo2.e;
                    } else {
                        j = 0;
                    }
                    if (j >= 0) {
                        long longValue2 = l.longValue();
                        x47 x47Var4 = this.f;
                        if (x47Var4 != null) {
                            mediaInfo3 = x47Var4.a;
                        }
                        if (mediaInfo3 != null) {
                            j2 = mediaInfo3.e;
                        }
                        return Math.min(longValue2, j2);
                    }
                }
                return l.longValue();
            } else if (this.e != 0) {
                double d = x47Var.d;
                long j4 = x47Var.h;
                int i = x47Var.e;
                if (d != 0.0d && i == 2) {
                    return b(d, j4, mediaInfo.e);
                }
                return j4;
            }
        }
        return 0L;
    }

    public final long p() {
        x47 x47Var = this.f;
        if (x47Var != null) {
            return x47Var.b;
        }
        throw new Exception();
    }
}

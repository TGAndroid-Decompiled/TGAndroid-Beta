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
public final class jkd {
    public static final String v;
    public final ii6 a;
    public final String b;
    public xs9 c;
    public final List d;
    public long e;
    public f47 f;
    public Long g;
    public fw8 h;
    public int i;
    public final fld j;
    public final fld k;
    public final fld l;
    public final fld m;
    public final fld n;
    public final fld o;
    public final fld p;
    public final fld q;
    public final fld r;
    public final fld s;
    public final fld t;
    public final fld u;

    static {
        Pattern pattern = qe1.a;
        v = "urn:x-cast:com.google.cast.media";
    }

    public jkd() {
        String str = v;
        qe1.b(str);
        this.b = str;
        this.a = new ii6("MediaControlChannel", null);
        this.d = DesugarCollections.synchronizedList(new ArrayList());
        this.i = -1;
        fld fldVar = new fld(86400000L, "load");
        this.j = fldVar;
        fld fldVar2 = new fld(86400000L, "pause");
        this.k = fldVar2;
        fld fldVar3 = new fld(86400000L, "play");
        this.l = fldVar3;
        fld fldVar4 = new fld(86400000L, "stop");
        fld fldVar5 = new fld(10000L, "seek");
        this.m = fldVar5;
        fld fldVar6 = new fld(86400000L, "volume");
        this.n = fldVar6;
        fld fldVar7 = new fld(86400000L, "mute");
        this.o = fldVar7;
        fld fldVar8 = new fld(86400000L, "status");
        this.p = fldVar8;
        fld fldVar9 = new fld(86400000L, "activeTracks");
        fld fldVar10 = new fld(86400000L, "trackStyle");
        fld fldVar11 = new fld(86400000L, "queueInsert");
        fld fldVar12 = new fld(86400000L, "queueUpdate");
        this.q = fldVar12;
        fld fldVar13 = new fld(86400000L, "queueRemove");
        fld fldVar14 = new fld(86400000L, "queueReorder");
        fld fldVar15 = new fld(86400000L, "queueFetchItemIds");
        this.r = fldVar15;
        fld fldVar16 = new fld(86400000L, "queueFetchItemRange");
        this.t = fldVar16;
        this.s = new fld(86400000L, "queueFetchItems");
        fld fldVar17 = new fld(86400000L, "setPlaybackRate");
        this.u = fldVar17;
        fld fldVar18 = new fld(86400000L, "skipAd");
        k(fldVar);
        k(fldVar2);
        k(fldVar3);
        k(fldVar4);
        k(fldVar5);
        k(fldVar6);
        k(fldVar7);
        k(fldVar8);
        k(fldVar9);
        k(fldVar10);
        k(fldVar11);
        k(fldVar12);
        k(fldVar13);
        k(fldVar14);
        k(fldVar15);
        k(fldVar16);
        k(fldVar16);
        k(fldVar17);
        k(fldVar18);
        d();
    }

    public static bkd c(JSONObject jSONObject) {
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

    public final void a(qkd qkdVar, int i, Integer num) {
        JSONObject jSONObject = new JSONObject();
        long l = l();
        try {
            jSONObject.put("requestId", l);
            jSONObject.put("type", "QUEUE_UPDATE");
            jSONObject.put("mediaSessionId", p());
            if (i != 0) {
                jSONObject.put("jump", i);
            }
            String b = d0f.b(num);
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
        this.q.a(l, new ipb(this, qkdVar, (byte) 11));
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
        for (fld fldVar : this.d) {
            fldVar.f(2002);
        }
    }

    public final void e(String str, JSONObject jSONObject) {
        if (jSONObject.has("sequenceNumber")) {
            this.i = jSONObject.optInt("sequenceNumber", -1);
            return;
        }
        ii6 ii6Var = this.a;
        Log.w(ii6Var.a, ii6Var.d(str.concat(" message is missing a sequence number."), new Object[0]));
    }

    public final void f() {
        fw8 fw8Var = this.h;
        if (fw8Var != null) {
            ef9 ef9Var = (ef9) fw8Var.b;
            Iterator it = ef9Var.h.iterator();
            if (!it.hasNext()) {
                Iterator it2 = ef9Var.i.iterator();
                while (it2.hasNext()) {
                    ((df9) it2.next()).c();
                }
                return;
            }
            throw my6.l(it);
        }
    }

    public final void g() {
        fw8 fw8Var = this.h;
        if (fw8Var != null) {
            ef9 ef9Var = (ef9) fw8Var.b;
            Iterator it = ef9Var.h.iterator();
            if (!it.hasNext()) {
                Iterator it2 = ef9Var.i.iterator();
                while (it2.hasNext()) {
                    ((df9) it2.next()).d();
                }
                return;
            }
            throw my6.l(it);
        }
    }

    public final void h() {
        fw8 fw8Var = this.h;
        if (fw8Var != null) {
            ef9 ef9Var = (ef9) fw8Var.b;
            Iterator it = ef9Var.h.iterator();
            if (!it.hasNext()) {
                Iterator it2 = ef9Var.i.iterator();
                while (it2.hasNext()) {
                    ((df9) it2.next()).e();
                }
                return;
            }
            throw my6.l(it);
        }
    }

    public final void i() {
        fw8 fw8Var = this.h;
        if (fw8Var != null) {
            ef9 ef9Var = (ef9) fw8Var.b;
            Iterator it = ef9Var.j.values().iterator();
            if (it.hasNext()) {
                if (it.next() == null) {
                    if (!ef9Var.h()) {
                        if (!ef9Var.h()) {
                            throw null;
                        }
                        throw null;
                    }
                    throw null;
                }
                qkc.c();
                return;
            }
            Iterator it2 = ef9Var.h.iterator();
            if (!it2.hasNext()) {
                Iterator it3 = ef9Var.i.iterator();
                while (it3.hasNext()) {
                    ((df9) it3.next()).g();
                }
                return;
            }
            throw my6.l(it2);
        }
    }

    public final void k(fld fldVar) {
        this.d.add(fldVar);
    }

    public final long l() {
        xs9 xs9Var = this.c;
        if (xs9Var == null) {
            ii6 ii6Var = this.a;
            Log.e(ii6Var.a, ii6Var.d("Attempt to generate requestId without a sink", new Object[0]));
            return 0L;
        }
        return ((AtomicLong) xs9Var.c).getAndIncrement();
    }

    public final void m() {
        synchronized (this.d) {
            for (fld fldVar : this.d) {
                fldVar.f(2002);
            }
        }
        d();
    }

    public final void n(long j, String str) {
        xs9 xs9Var = this.c;
        if (xs9Var == null) {
            ii6 ii6Var = this.a;
            Log.e(ii6Var.a, ii6Var.d("Attempt to send text message without a sink", new Object[0]));
            return;
        }
        kqd kqdVar = (kqd) xs9Var.b;
        if (kqdVar != null) {
            String str2 = this.b;
            qe1.b(str2);
            if (!TextUtils.isEmpty(str)) {
                if (str.length() <= 524288) {
                    spb b = tpb.b();
                    b.a = new qnd(kqdVar, str2, str, (byte) 1);
                    b.d = (char) 8405;
                    kqdVar.e(1, b.a()).addOnFailureListener(new oi2(xs9Var, j, (byte) 9));
                    return;
                }
                ii6 ii6Var2 = kqd.H;
                Log.w(ii6Var2.a, ii6Var2.d("Message send failed. Message exceeds maximum size", new Object[0]));
                nf6.i("Message exceeds maximum size524288");
                return;
            }
            nf6.i("The message payload cannot be null or empty");
            return;
        }
        jnb.g("Device is not connected");
    }

    public final long o() {
        MediaInfo mediaInfo;
        MediaInfo mediaInfo2;
        long j;
        ex6 ex6Var;
        f47 f47Var = this.f;
        MediaInfo mediaInfo3 = null;
        if (f47Var == null) {
            mediaInfo = null;
        } else {
            mediaInfo = f47Var.a;
        }
        long j2 = 0;
        if (mediaInfo != null && f47Var != null) {
            Long l = this.g;
            if (l != null) {
                if (l.equals(4294967296000L)) {
                    f47 f47Var2 = this.f;
                    if (f47Var2.L != null) {
                        long longValue = l.longValue();
                        f47 f47Var3 = this.f;
                        if (f47Var3 != null && (ex6Var = f47Var3.L) != null) {
                            long j3 = ex6Var.b;
                            j2 = !ex6Var.d ? b(1.0d, j3, -1L) : j3;
                        }
                        return Math.min(longValue, j2);
                    }
                    if (f47Var2 == null) {
                        mediaInfo2 = null;
                    } else {
                        mediaInfo2 = f47Var2.a;
                    }
                    if (mediaInfo2 != null) {
                        j = mediaInfo2.e;
                    } else {
                        j = 0;
                    }
                    if (j >= 0) {
                        long longValue2 = l.longValue();
                        f47 f47Var4 = this.f;
                        if (f47Var4 != null) {
                            mediaInfo3 = f47Var4.a;
                        }
                        if (mediaInfo3 != null) {
                            j2 = mediaInfo3.e;
                        }
                        return Math.min(longValue2, j2);
                    }
                }
                return l.longValue();
            } else if (this.e != 0) {
                double d = f47Var.d;
                long j4 = f47Var.h;
                int i = f47Var.e;
                if (d != 0.0d && i == 2) {
                    return b(d, j4, mediaInfo.e);
                }
                return j4;
            }
        }
        return 0L;
    }

    public final long p() {
        f47 f47Var = this.f;
        if (f47Var != null) {
            return f47Var.b;
        }
        throw new Exception();
    }
}

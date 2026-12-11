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
public final class qmd {
    public static final String v;
    public final dk6 a;
    public final String b;
    public op9 c;
    public final List d;
    public long e;
    public p57 f;
    public Long g;
    public r6d h;
    public int i;
    public final mnd j;
    public final mnd k;
    public final mnd l;
    public final mnd m;
    public final mnd n;
    public final mnd o;
    public final mnd p;
    public final mnd q;
    public final mnd r;
    public final mnd s;
    public final mnd t;
    public final mnd u;

    static {
        Pattern pattern = af1.a;
        v = "urn:x-cast:com.google.cast.media";
    }

    public qmd() {
        String str = v;
        af1.b(str);
        this.b = str;
        this.a = new dk6("MediaControlChannel", null);
        this.d = DesugarCollections.synchronizedList(new ArrayList());
        this.i = -1;
        mnd mndVar = new mnd(86400000L, "load");
        this.j = mndVar;
        mnd mndVar2 = new mnd(86400000L, "pause");
        this.k = mndVar2;
        mnd mndVar3 = new mnd(86400000L, "play");
        this.l = mndVar3;
        mnd mndVar4 = new mnd(86400000L, "stop");
        mnd mndVar5 = new mnd(10000L, "seek");
        this.m = mndVar5;
        mnd mndVar6 = new mnd(86400000L, "volume");
        this.n = mndVar6;
        mnd mndVar7 = new mnd(86400000L, "mute");
        this.o = mndVar7;
        mnd mndVar8 = new mnd(86400000L, "status");
        this.p = mndVar8;
        mnd mndVar9 = new mnd(86400000L, "activeTracks");
        mnd mndVar10 = new mnd(86400000L, "trackStyle");
        mnd mndVar11 = new mnd(86400000L, "queueInsert");
        mnd mndVar12 = new mnd(86400000L, "queueUpdate");
        this.q = mndVar12;
        mnd mndVar13 = new mnd(86400000L, "queueRemove");
        mnd mndVar14 = new mnd(86400000L, "queueReorder");
        mnd mndVar15 = new mnd(86400000L, "queueFetchItemIds");
        this.r = mndVar15;
        mnd mndVar16 = new mnd(86400000L, "queueFetchItemRange");
        this.t = mndVar16;
        this.s = new mnd(86400000L, "queueFetchItems");
        mnd mndVar17 = new mnd(86400000L, "setPlaybackRate");
        this.u = mndVar17;
        mnd mndVar18 = new mnd(86400000L, "skipAd");
        k(mndVar);
        k(mndVar2);
        k(mndVar3);
        k(mndVar4);
        k(mndVar5);
        k(mndVar6);
        k(mndVar7);
        k(mndVar8);
        k(mndVar9);
        k(mndVar10);
        k(mndVar11);
        k(mndVar12);
        k(mndVar13);
        k(mndVar14);
        k(mndVar15);
        k(mndVar16);
        k(mndVar16);
        k(mndVar17);
        k(mndVar18);
        d();
    }

    public static imd c(JSONObject jSONObject) {
        MediaError.b(jSONObject);
        ?? obj = new Object();
        Pattern pattern = af1.a;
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

    public final void a(xmd xmdVar, int i, Integer num) {
        JSONObject jSONObject = new JSONObject();
        long l = l();
        try {
            jSONObject.put("requestId", l);
            jSONObject.put("type", "QUEUE_UPDATE");
            jSONObject.put("mediaSessionId", p());
            if (i != 0) {
                jSONObject.put("jump", i);
            }
            String b = k2f.b(num);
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
        this.q.a(l, new sxa(this, xmdVar, false, (byte) 14));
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
        for (mnd mndVar : this.d) {
            mndVar.f(2002);
        }
    }

    public final void e(String str, JSONObject jSONObject) {
        if (jSONObject.has("sequenceNumber")) {
            this.i = jSONObject.optInt("sequenceNumber", -1);
            return;
        }
        dk6 dk6Var = this.a;
        Log.w(dk6Var.a, dk6Var.d(str.concat(" message is missing a sequence number."), new Object[0]));
    }

    public final void f() {
        r6d r6dVar = this.h;
        if (r6dVar != null) {
            ph9 ph9Var = (ph9) r6dVar.b;
            Iterator it = ph9Var.h.iterator();
            if (!it.hasNext()) {
                Iterator it2 = ph9Var.i.iterator();
                while (it2.hasNext()) {
                    ((oh9) it2.next()).c();
                }
                return;
            }
            throw xz6.l(it);
        }
    }

    public final void g() {
        r6d r6dVar = this.h;
        if (r6dVar != null) {
            ph9 ph9Var = (ph9) r6dVar.b;
            Iterator it = ph9Var.h.iterator();
            if (!it.hasNext()) {
                Iterator it2 = ph9Var.i.iterator();
                while (it2.hasNext()) {
                    ((oh9) it2.next()).d();
                }
                return;
            }
            throw xz6.l(it);
        }
    }

    public final void h() {
        r6d r6dVar = this.h;
        if (r6dVar != null) {
            ph9 ph9Var = (ph9) r6dVar.b;
            Iterator it = ph9Var.h.iterator();
            if (!it.hasNext()) {
                Iterator it2 = ph9Var.i.iterator();
                while (it2.hasNext()) {
                    ((oh9) it2.next()).e();
                }
                return;
            }
            throw xz6.l(it);
        }
    }

    public final void i() {
        r6d r6dVar = this.h;
        if (r6dVar != null) {
            ph9 ph9Var = (ph9) r6dVar.b;
            Iterator it = ph9Var.j.values().iterator();
            if (it.hasNext()) {
                if (it.next() == null) {
                    if (!ph9Var.h()) {
                        if (!ph9Var.h()) {
                            throw null;
                        }
                        throw null;
                    }
                    throw null;
                }
                odc.d();
                return;
            }
            Iterator it2 = ph9Var.h.iterator();
            if (!it2.hasNext()) {
                Iterator it3 = ph9Var.i.iterator();
                while (it3.hasNext()) {
                    ((oh9) it3.next()).g();
                }
                return;
            }
            throw xz6.l(it2);
        }
    }

    public final void k(mnd mndVar) {
        this.d.add(mndVar);
    }

    public final long l() {
        op9 op9Var = this.c;
        if (op9Var == null) {
            dk6 dk6Var = this.a;
            Log.e(dk6Var.a, dk6Var.d("Attempt to generate requestId without a sink", new Object[0]));
            return 0L;
        }
        return ((AtomicLong) op9Var.c).getAndIncrement();
    }

    public final void m() {
        synchronized (this.d) {
            for (mnd mndVar : this.d) {
                mndVar.f(2002);
            }
        }
        d();
    }

    public final void n(long j, String str) {
        op9 op9Var = this.c;
        if (op9Var == null) {
            dk6 dk6Var = this.a;
            Log.e(dk6Var.a, dk6Var.d("Attempt to send text message without a sink", new Object[0]));
            return;
        }
        rsd rsdVar = (rsd) op9Var.b;
        if (rsdVar != null) {
            String str2 = this.b;
            af1.b(str2);
            if (!TextUtils.isEmpty(str)) {
                if (str.length() <= 524288) {
                    esb b = fsb.b();
                    b.a = new xpd(rsdVar, str2, str, (byte) 1);
                    b.d = (char) 8405;
                    rsdVar.e(1, b.a()).addOnFailureListener(new xi2(op9Var, j, (byte) 9));
                    return;
                }
                dk6 dk6Var2 = rsd.H;
                Log.w(dk6Var2.a, dk6Var2.d("Message send failed. Message exceeds maximum size", new Object[0]));
                ih6.i("Message exceeds maximum size524288");
                return;
            }
            ih6.i("The message payload cannot be null or empty");
            return;
        }
        xpb.d("Device is not connected");
    }

    public final long o() {
        MediaInfo mediaInfo;
        MediaInfo mediaInfo2;
        long j;
        py6 py6Var;
        p57 p57Var = this.f;
        MediaInfo mediaInfo3 = null;
        if (p57Var == null) {
            mediaInfo = null;
        } else {
            mediaInfo = p57Var.a;
        }
        long j2 = 0;
        if (mediaInfo != null && p57Var != null) {
            Long l = this.g;
            if (l != null) {
                if (l.equals(4294967296000L)) {
                    p57 p57Var2 = this.f;
                    if (p57Var2.L != null) {
                        long longValue = l.longValue();
                        p57 p57Var3 = this.f;
                        if (p57Var3 != null && (py6Var = p57Var3.L) != null) {
                            long j3 = py6Var.b;
                            j2 = !py6Var.d ? b(1.0d, j3, -1L) : j3;
                        }
                        return Math.min(longValue, j2);
                    }
                    if (p57Var2 == null) {
                        mediaInfo2 = null;
                    } else {
                        mediaInfo2 = p57Var2.a;
                    }
                    if (mediaInfo2 != null) {
                        j = mediaInfo2.e;
                    } else {
                        j = 0;
                    }
                    if (j >= 0) {
                        long longValue2 = l.longValue();
                        p57 p57Var4 = this.f;
                        if (p57Var4 != null) {
                            mediaInfo3 = p57Var4.a;
                        }
                        if (mediaInfo3 != null) {
                            j2 = mediaInfo3.e;
                        }
                        return Math.min(longValue2, j2);
                    }
                }
                return l.longValue();
            } else if (this.e != 0) {
                double d = p57Var.d;
                long j4 = p57Var.h;
                int i = p57Var.e;
                if (d != 0.0d && i == 2) {
                    return b(d, j4, mediaInfo.e);
                }
                return j4;
            }
        }
        return 0L;
    }

    public final long p() {
        p57 p57Var = this.f;
        if (p57Var != null) {
            return p57Var.b;
        }
        throw new Exception();
    }
}

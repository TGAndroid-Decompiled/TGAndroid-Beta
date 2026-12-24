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
public final class esd {
    public static final String v;
    public final ql6 a;
    public final String b;
    public on9 c;
    public final List d;
    public long e;
    public t77 f;
    public Long g;
    public k59 h;
    public int i;
    public final atd j;
    public final atd k;
    public final atd l;
    public final atd m;
    public final atd n;
    public final atd o;
    public final atd p;
    public final atd q;
    public final atd r;
    public final atd s;
    public final atd t;
    public final atd u;

    static {
        Pattern pattern = af1.a;
        v = "urn:x-cast:com.google.cast.media";
    }

    public esd() {
        String str = v;
        af1.b(str);
        this.b = str;
        this.a = new ql6("MediaControlChannel", null);
        this.d = DesugarCollections.synchronizedList(new ArrayList());
        this.i = -1;
        atd atdVar = new atd(86400000L, "load");
        this.j = atdVar;
        atd atdVar2 = new atd(86400000L, "pause");
        this.k = atdVar2;
        atd atdVar3 = new atd(86400000L, "play");
        this.l = atdVar3;
        atd atdVar4 = new atd(86400000L, "stop");
        atd atdVar5 = new atd(10000L, "seek");
        this.m = atdVar5;
        atd atdVar6 = new atd(86400000L, "volume");
        this.n = atdVar6;
        atd atdVar7 = new atd(86400000L, "mute");
        this.o = atdVar7;
        atd atdVar8 = new atd(86400000L, "status");
        this.p = atdVar8;
        atd atdVar9 = new atd(86400000L, "activeTracks");
        atd atdVar10 = new atd(86400000L, "trackStyle");
        atd atdVar11 = new atd(86400000L, "queueInsert");
        atd atdVar12 = new atd(86400000L, "queueUpdate");
        this.q = atdVar12;
        atd atdVar13 = new atd(86400000L, "queueRemove");
        atd atdVar14 = new atd(86400000L, "queueReorder");
        atd atdVar15 = new atd(86400000L, "queueFetchItemIds");
        this.r = atdVar15;
        atd atdVar16 = new atd(86400000L, "queueFetchItemRange");
        this.t = atdVar16;
        this.s = new atd(86400000L, "queueFetchItems");
        atd atdVar17 = new atd(86400000L, "setPlaybackRate");
        this.u = atdVar17;
        atd atdVar18 = new atd(86400000L, "skipAd");
        k(atdVar);
        k(atdVar2);
        k(atdVar3);
        k(atdVar4);
        k(atdVar5);
        k(atdVar6);
        k(atdVar7);
        k(atdVar8);
        k(atdVar9);
        k(atdVar10);
        k(atdVar11);
        k(atdVar12);
        k(atdVar13);
        k(atdVar14);
        k(atdVar15);
        k(atdVar16);
        k(atdVar16);
        k(atdVar17);
        k(atdVar18);
        d();
    }

    public static wrd c(JSONObject jSONObject) {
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

    public final void a(lsd lsdVar, int i, Integer num) {
        JSONObject jSONObject = new JSONObject();
        long l = l();
        try {
            jSONObject.put("requestId", l);
            jSONObject.put("type", "QUEUE_UPDATE");
            jSONObject.put("mediaSessionId", p());
            if (i != 0) {
                jSONObject.put("jump", i);
            }
            String b = y7f.b(num);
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
        this.q.a(l, new awb(this, lsdVar, (byte) 11));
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
        for (atd atdVar : this.d) {
            atdVar.f(2002);
        }
    }

    public final void e(String str, JSONObject jSONObject) {
        if (jSONObject.has("sequenceNumber")) {
            this.i = jSONObject.optInt("sequenceNumber", -1);
            return;
        }
        ql6 ql6Var = this.a;
        Log.w(ql6Var.a, ql6Var.d(str.concat(" message is missing a sequence number."), new Object[0]));
    }

    public final void f() {
        k59 k59Var = this.h;
        if (k59Var != null) {
            sk9 sk9Var = (sk9) k59Var.b;
            Iterator it = sk9Var.h.iterator();
            if (!it.hasNext()) {
                Iterator it2 = sk9Var.i.iterator();
                while (it2.hasNext()) {
                    ((rk9) it2.next()).c();
                }
                return;
            }
            throw j47.l(it);
        }
    }

    public final void g() {
        k59 k59Var = this.h;
        if (k59Var != null) {
            sk9 sk9Var = (sk9) k59Var.b;
            Iterator it = sk9Var.h.iterator();
            if (!it.hasNext()) {
                Iterator it2 = sk9Var.i.iterator();
                while (it2.hasNext()) {
                    ((rk9) it2.next()).d();
                }
                return;
            }
            throw j47.l(it);
        }
    }

    public final void h() {
        k59 k59Var = this.h;
        if (k59Var != null) {
            sk9 sk9Var = (sk9) k59Var.b;
            Iterator it = sk9Var.h.iterator();
            if (!it.hasNext()) {
                Iterator it2 = sk9Var.i.iterator();
                while (it2.hasNext()) {
                    ((rk9) it2.next()).e();
                }
                return;
            }
            throw j47.l(it);
        }
    }

    public final void i() {
        k59 k59Var = this.h;
        if (k59Var != null) {
            sk9 sk9Var = (sk9) k59Var.b;
            Iterator it = sk9Var.j.values().iterator();
            if (it.hasNext()) {
                if (it.next() == null) {
                    if (!sk9Var.h()) {
                        if (!sk9Var.h()) {
                            throw null;
                        }
                        throw null;
                    }
                    throw null;
                }
                gic.e();
                return;
            }
            Iterator it2 = sk9Var.h.iterator();
            if (!it2.hasNext()) {
                Iterator it3 = sk9Var.i.iterator();
                while (it3.hasNext()) {
                    ((rk9) it3.next()).g();
                }
                return;
            }
            throw j47.l(it2);
        }
    }

    public final void k(atd atdVar) {
        this.d.add(atdVar);
    }

    public final long l() {
        on9 on9Var = this.c;
        if (on9Var == null) {
            ql6 ql6Var = this.a;
            Log.e(ql6Var.a, ql6Var.d("Attempt to generate requestId without a sink", new Object[0]));
            return 0L;
        }
        return ((AtomicLong) on9Var.c).getAndIncrement();
    }

    public final void m() {
        synchronized (this.d) {
            for (atd atdVar : this.d) {
                atdVar.f(2002);
            }
        }
        d();
    }

    public final void n(long j, String str) {
        on9 on9Var = this.c;
        if (on9Var == null) {
            ql6 ql6Var = this.a;
            Log.e(ql6Var.a, ql6Var.d("Attempt to send text message without a sink", new Object[0]));
            return;
        }
        fyd fydVar = (fyd) on9Var.b;
        if (fydVar != null) {
            String str2 = this.b;
            af1.b(str2);
            if (!TextUtils.isEmpty(str)) {
                if (str.length() <= 524288) {
                    kwb b = lwb.b();
                    b.a = new lvd(fydVar, str2, str, (byte) 1);
                    b.d = (char) 8405;
                    fydVar.e(1, b.a()).addOnFailureListener(new jj2(on9Var, j, (byte) 10));
                    return;
                }
                ql6 ql6Var2 = fyd.H;
                Log.w(ql6Var2.a, ql6Var2.d("Message send failed. Message exceeds maximum size", new Object[0]));
                vi6.i("Message exceeds maximum size524288");
                return;
            }
            vi6.i("The message payload cannot be null or empty");
            return;
        }
        cub.b("Device is not connected");
    }

    public final long o() {
        MediaInfo mediaInfo;
        MediaInfo mediaInfo2;
        long j;
        s07 s07Var;
        t77 t77Var = this.f;
        MediaInfo mediaInfo3 = null;
        if (t77Var == null) {
            mediaInfo = null;
        } else {
            mediaInfo = t77Var.a;
        }
        long j2 = 0;
        if (mediaInfo != null && t77Var != null) {
            Long l = this.g;
            if (l != null) {
                if (l.equals(4294967296000L)) {
                    t77 t77Var2 = this.f;
                    if (t77Var2.L != null) {
                        long longValue = l.longValue();
                        t77 t77Var3 = this.f;
                        if (t77Var3 != null && (s07Var = t77Var3.L) != null) {
                            long j3 = s07Var.b;
                            j2 = !s07Var.d ? b(1.0d, j3, -1L) : j3;
                        }
                        return Math.min(longValue, j2);
                    }
                    if (t77Var2 == null) {
                        mediaInfo2 = null;
                    } else {
                        mediaInfo2 = t77Var2.a;
                    }
                    if (mediaInfo2 != null) {
                        j = mediaInfo2.e;
                    } else {
                        j = 0;
                    }
                    if (j >= 0) {
                        long longValue2 = l.longValue();
                        t77 t77Var4 = this.f;
                        if (t77Var4 != null) {
                            mediaInfo3 = t77Var4.a;
                        }
                        if (mediaInfo3 != null) {
                            j2 = mediaInfo3.e;
                        }
                        return Math.min(longValue2, j2);
                    }
                }
                return l.longValue();
            } else if (this.e != 0) {
                double d = t77Var.d;
                long j4 = t77Var.h;
                int i = t77Var.e;
                if (d != 0.0d && i == 2) {
                    return b(d, j4, mediaInfo.e);
                }
                return j4;
            }
        }
        return 0L;
    }

    public final long p() {
        t77 t77Var = this.f;
        if (t77Var != null) {
            return t77Var.b;
        }
        throw new Exception();
    }
}

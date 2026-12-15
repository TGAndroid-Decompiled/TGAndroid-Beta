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
public final class iod {
    public static final String v;
    public final zk6 a;
    public final String b;
    public ym9 c;
    public final List d;
    public long e;
    public k67 f;
    public Long g;
    public o89 h;
    public int i;
    public final epd j;
    public final epd k;
    public final epd l;
    public final epd m;
    public final epd n;
    public final epd o;
    public final epd p;
    public final epd q;
    public final epd r;
    public final epd s;
    public final epd t;
    public final epd u;

    static {
        Pattern pattern = ef1.a;
        v = "urn:x-cast:com.google.cast.media";
    }

    public iod() {
        String str = v;
        ef1.b(str);
        this.b = str;
        this.a = new zk6("MediaControlChannel", null);
        this.d = DesugarCollections.synchronizedList(new ArrayList());
        this.i = -1;
        epd epdVar = new epd(86400000L, "load");
        this.j = epdVar;
        epd epdVar2 = new epd(86400000L, "pause");
        this.k = epdVar2;
        epd epdVar3 = new epd(86400000L, "play");
        this.l = epdVar3;
        epd epdVar4 = new epd(86400000L, "stop");
        epd epdVar5 = new epd(10000L, "seek");
        this.m = epdVar5;
        epd epdVar6 = new epd(86400000L, "volume");
        this.n = epdVar6;
        epd epdVar7 = new epd(86400000L, "mute");
        this.o = epdVar7;
        epd epdVar8 = new epd(86400000L, "status");
        this.p = epdVar8;
        epd epdVar9 = new epd(86400000L, "activeTracks");
        epd epdVar10 = new epd(86400000L, "trackStyle");
        epd epdVar11 = new epd(86400000L, "queueInsert");
        epd epdVar12 = new epd(86400000L, "queueUpdate");
        this.q = epdVar12;
        epd epdVar13 = new epd(86400000L, "queueRemove");
        epd epdVar14 = new epd(86400000L, "queueReorder");
        epd epdVar15 = new epd(86400000L, "queueFetchItemIds");
        this.r = epdVar15;
        epd epdVar16 = new epd(86400000L, "queueFetchItemRange");
        this.t = epdVar16;
        this.s = new epd(86400000L, "queueFetchItems");
        epd epdVar17 = new epd(86400000L, "setPlaybackRate");
        this.u = epdVar17;
        epd epdVar18 = new epd(86400000L, "skipAd");
        k(epdVar);
        k(epdVar2);
        k(epdVar3);
        k(epdVar4);
        k(epdVar5);
        k(epdVar6);
        k(epdVar7);
        k(epdVar8);
        k(epdVar9);
        k(epdVar10);
        k(epdVar11);
        k(epdVar12);
        k(epdVar13);
        k(epdVar14);
        k(epdVar15);
        k(epdVar16);
        k(epdVar16);
        k(epdVar17);
        k(epdVar18);
        d();
    }

    public static bod c(JSONObject jSONObject) {
        MediaError.b(jSONObject);
        ?? obj = new Object();
        Pattern pattern = ef1.a;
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

    public final void a(pod podVar, int i, Integer num) {
        JSONObject jSONObject = new JSONObject();
        long l = l();
        try {
            jSONObject.put("requestId", l);
            jSONObject.put("type", "QUEUE_UPDATE");
            jSONObject.put("mediaSessionId", p());
            if (i != 0) {
                jSONObject.put("jump", i);
            }
            String b = g4f.b(num);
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
        this.q.a(l, new jgc(this, podVar, false, (byte) 12));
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
        for (epd epdVar : this.d) {
            epdVar.f(2002);
        }
    }

    public final void e(String str, JSONObject jSONObject) {
        if (jSONObject.has("sequenceNumber")) {
            this.i = jSONObject.optInt("sequenceNumber", -1);
            return;
        }
        zk6 zk6Var = this.a;
        Log.w(zk6Var.a, zk6Var.d(str.concat(" message is missing a sequence number."), new Object[0]));
    }

    public final void f() {
        o89 o89Var = this.h;
        if (o89Var != null) {
            ri9 ri9Var = (ri9) o89Var.b;
            Iterator it = ri9Var.h.iterator();
            if (!it.hasNext()) {
                Iterator it2 = ri9Var.i.iterator();
                while (it2.hasNext()) {
                    ((qi9) it2.next()).c();
                }
                return;
            }
            throw a37.l(it);
        }
    }

    public final void g() {
        o89 o89Var = this.h;
        if (o89Var != null) {
            ri9 ri9Var = (ri9) o89Var.b;
            Iterator it = ri9Var.h.iterator();
            if (!it.hasNext()) {
                Iterator it2 = ri9Var.i.iterator();
                while (it2.hasNext()) {
                    ((qi9) it2.next()).d();
                }
                return;
            }
            throw a37.l(it);
        }
    }

    public final void h() {
        o89 o89Var = this.h;
        if (o89Var != null) {
            ri9 ri9Var = (ri9) o89Var.b;
            Iterator it = ri9Var.h.iterator();
            if (!it.hasNext()) {
                Iterator it2 = ri9Var.i.iterator();
                while (it2.hasNext()) {
                    ((qi9) it2.next()).e();
                }
                return;
            }
            throw a37.l(it);
        }
    }

    public final void i() {
        o89 o89Var = this.h;
        if (o89Var != null) {
            ri9 ri9Var = (ri9) o89Var.b;
            Iterator it = ri9Var.j.values().iterator();
            if (it.hasNext()) {
                if (it.next() == null) {
                    if (!ri9Var.h()) {
                        if (!ri9Var.h()) {
                            throw null;
                        }
                        throw null;
                    }
                    throw null;
                }
                gfc.e();
                return;
            }
            Iterator it2 = ri9Var.h.iterator();
            if (!it2.hasNext()) {
                Iterator it3 = ri9Var.i.iterator();
                while (it3.hasNext()) {
                    ((qi9) it3.next()).g();
                }
                return;
            }
            throw a37.l(it2);
        }
    }

    public final void k(epd epdVar) {
        this.d.add(epdVar);
    }

    public final long l() {
        ym9 ym9Var = this.c;
        if (ym9Var == null) {
            zk6 zk6Var = this.a;
            Log.e(zk6Var.a, zk6Var.d("Attempt to generate requestId without a sink", new Object[0]));
            return 0L;
        }
        return ((AtomicLong) ym9Var.c).getAndIncrement();
    }

    public final void m() {
        synchronized (this.d) {
            for (epd epdVar : this.d) {
                epdVar.f(2002);
            }
        }
        d();
    }

    public final void n(long j, String str) {
        ym9 ym9Var = this.c;
        if (ym9Var == null) {
            zk6 zk6Var = this.a;
            Log.e(zk6Var.a, zk6Var.d("Attempt to send text message without a sink", new Object[0]));
            return;
        }
        iud iudVar = (iud) ym9Var.b;
        if (iudVar != null) {
            String str2 = this.b;
            ef1.b(str2);
            if (!TextUtils.isEmpty(str)) {
                if (str.length() <= 524288) {
                    qtb b = rtb.b();
                    b.a = new prd(iudVar, str2, str, (byte) 1);
                    b.d = (char) 8405;
                    iudVar.e(1, b.a()).addOnFailureListener(new jj2(ym9Var, j, (byte) 10));
                    return;
                }
                zk6 zk6Var2 = iud.H;
                Log.w(zk6Var2.a, zk6Var2.d("Message send failed. Message exceeds maximum size", new Object[0]));
                ei6.j("Message exceeds maximum size524288");
                return;
            }
            ei6.j("The message payload cannot be null or empty");
            return;
        }
        irb.b("Device is not connected");
    }

    public final long o() {
        MediaInfo mediaInfo;
        MediaInfo mediaInfo2;
        long j;
        kz6 kz6Var;
        k67 k67Var = this.f;
        MediaInfo mediaInfo3 = null;
        if (k67Var == null) {
            mediaInfo = null;
        } else {
            mediaInfo = k67Var.a;
        }
        long j2 = 0;
        if (mediaInfo != null && k67Var != null) {
            Long l = this.g;
            if (l != null) {
                if (l.equals(4294967296000L)) {
                    k67 k67Var2 = this.f;
                    if (k67Var2.L != null) {
                        long longValue = l.longValue();
                        k67 k67Var3 = this.f;
                        if (k67Var3 != null && (kz6Var = k67Var3.L) != null) {
                            long j3 = kz6Var.b;
                            j2 = !kz6Var.d ? b(1.0d, j3, -1L) : j3;
                        }
                        return Math.min(longValue, j2);
                    }
                    if (k67Var2 == null) {
                        mediaInfo2 = null;
                    } else {
                        mediaInfo2 = k67Var2.a;
                    }
                    if (mediaInfo2 != null) {
                        j = mediaInfo2.e;
                    } else {
                        j = 0;
                    }
                    if (j >= 0) {
                        long longValue2 = l.longValue();
                        k67 k67Var4 = this.f;
                        if (k67Var4 != null) {
                            mediaInfo3 = k67Var4.a;
                        }
                        if (mediaInfo3 != null) {
                            j2 = mediaInfo3.e;
                        }
                        return Math.min(longValue2, j2);
                    }
                }
                return l.longValue();
            } else if (this.e != 0) {
                double d = k67Var.d;
                long j4 = k67Var.h;
                int i = k67Var.e;
                if (d != 0.0d && i == 2) {
                    return b(d, j4, mediaInfo.e);
                }
                return j4;
            }
        }
        return 0L;
    }

    public final long p() {
        k67 k67Var = this.f;
        if (k67Var != null) {
            return k67Var.b;
        }
        throw new Exception();
    }
}

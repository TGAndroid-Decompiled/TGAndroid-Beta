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
public final class sod {
    public static final String v;
    public final bl6 a;
    public final String b;
    public bn9 c;
    public final List d;
    public long e;
    public n67 f;
    public Long g;
    public r89 h;
    public int i;
    public final opd j;
    public final opd k;
    public final opd l;
    public final opd m;
    public final opd n;
    public final opd o;
    public final opd p;
    public final opd q;
    public final opd r;
    public final opd s;
    public final opd t;
    public final opd u;

    static {
        Pattern pattern = ef1.a;
        v = "urn:x-cast:com.google.cast.media";
    }

    public sod() {
        String str = v;
        ef1.b(str);
        this.b = str;
        this.a = new bl6("MediaControlChannel", null);
        this.d = DesugarCollections.synchronizedList(new ArrayList());
        this.i = -1;
        opd opdVar = new opd(86400000L, "load");
        this.j = opdVar;
        opd opdVar2 = new opd(86400000L, "pause");
        this.k = opdVar2;
        opd opdVar3 = new opd(86400000L, "play");
        this.l = opdVar3;
        opd opdVar4 = new opd(86400000L, "stop");
        opd opdVar5 = new opd(10000L, "seek");
        this.m = opdVar5;
        opd opdVar6 = new opd(86400000L, "volume");
        this.n = opdVar6;
        opd opdVar7 = new opd(86400000L, "mute");
        this.o = opdVar7;
        opd opdVar8 = new opd(86400000L, "status");
        this.p = opdVar8;
        opd opdVar9 = new opd(86400000L, "activeTracks");
        opd opdVar10 = new opd(86400000L, "trackStyle");
        opd opdVar11 = new opd(86400000L, "queueInsert");
        opd opdVar12 = new opd(86400000L, "queueUpdate");
        this.q = opdVar12;
        opd opdVar13 = new opd(86400000L, "queueRemove");
        opd opdVar14 = new opd(86400000L, "queueReorder");
        opd opdVar15 = new opd(86400000L, "queueFetchItemIds");
        this.r = opdVar15;
        opd opdVar16 = new opd(86400000L, "queueFetchItemRange");
        this.t = opdVar16;
        this.s = new opd(86400000L, "queueFetchItems");
        opd opdVar17 = new opd(86400000L, "setPlaybackRate");
        this.u = opdVar17;
        opd opdVar18 = new opd(86400000L, "skipAd");
        k(opdVar);
        k(opdVar2);
        k(opdVar3);
        k(opdVar4);
        k(opdVar5);
        k(opdVar6);
        k(opdVar7);
        k(opdVar8);
        k(opdVar9);
        k(opdVar10);
        k(opdVar11);
        k(opdVar12);
        k(opdVar13);
        k(opdVar14);
        k(opdVar15);
        k(opdVar16);
        k(opdVar16);
        k(opdVar17);
        k(opdVar18);
        d();
    }

    public static kod c(JSONObject jSONObject) {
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

    public final void a(zod zodVar, int i, Integer num) {
        JSONObject jSONObject = new JSONObject();
        long l = l();
        try {
            jSONObject.put("requestId", l);
            jSONObject.put("type", "QUEUE_UPDATE");
            jSONObject.put("mediaSessionId", p());
            if (i != 0) {
                jSONObject.put("jump", i);
            }
            String b = q4f.b(num);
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
        this.q.a(l, new eza(this, zodVar, false, (byte) 14));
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
        for (opd opdVar : this.d) {
            opdVar.f(2002);
        }
    }

    public final void e(String str, JSONObject jSONObject) {
        if (jSONObject.has("sequenceNumber")) {
            this.i = jSONObject.optInt("sequenceNumber", -1);
            return;
        }
        bl6 bl6Var = this.a;
        Log.w(bl6Var.a, bl6Var.d(str.concat(" message is missing a sequence number."), new Object[0]));
    }

    public final void f() {
        r89 r89Var = this.h;
        if (r89Var != null) {
            ui9 ui9Var = (ui9) r89Var.b;
            Iterator it = ui9Var.h.iterator();
            if (!it.hasNext()) {
                Iterator it2 = ui9Var.i.iterator();
                while (it2.hasNext()) {
                    ((ti9) it2.next()).c();
                }
                return;
            }
            throw d37.l(it);
        }
    }

    public final void g() {
        r89 r89Var = this.h;
        if (r89Var != null) {
            ui9 ui9Var = (ui9) r89Var.b;
            Iterator it = ui9Var.h.iterator();
            if (!it.hasNext()) {
                Iterator it2 = ui9Var.i.iterator();
                while (it2.hasNext()) {
                    ((ti9) it2.next()).d();
                }
                return;
            }
            throw d37.l(it);
        }
    }

    public final void h() {
        r89 r89Var = this.h;
        if (r89Var != null) {
            ui9 ui9Var = (ui9) r89Var.b;
            Iterator it = ui9Var.h.iterator();
            if (!it.hasNext()) {
                Iterator it2 = ui9Var.i.iterator();
                while (it2.hasNext()) {
                    ((ti9) it2.next()).e();
                }
                return;
            }
            throw d37.l(it);
        }
    }

    public final void i() {
        r89 r89Var = this.h;
        if (r89Var != null) {
            ui9 ui9Var = (ui9) r89Var.b;
            Iterator it = ui9Var.j.values().iterator();
            if (it.hasNext()) {
                if (it.next() == null) {
                    if (!ui9Var.h()) {
                        if (!ui9Var.h()) {
                            throw null;
                        }
                        throw null;
                    }
                    throw null;
                }
                nfc.e();
                return;
            }
            Iterator it2 = ui9Var.h.iterator();
            if (!it2.hasNext()) {
                Iterator it3 = ui9Var.i.iterator();
                while (it3.hasNext()) {
                    ((ti9) it3.next()).g();
                }
                return;
            }
            throw d37.l(it2);
        }
    }

    public final void k(opd opdVar) {
        this.d.add(opdVar);
    }

    public final long l() {
        bn9 bn9Var = this.c;
        if (bn9Var == null) {
            bl6 bl6Var = this.a;
            Log.e(bl6Var.a, bl6Var.d("Attempt to generate requestId without a sink", new Object[0]));
            return 0L;
        }
        return ((AtomicLong) bn9Var.c).getAndIncrement();
    }

    public final void m() {
        synchronized (this.d) {
            for (opd opdVar : this.d) {
                opdVar.f(2002);
            }
        }
        d();
    }

    public final void n(long j, String str) {
        bn9 bn9Var = this.c;
        if (bn9Var == null) {
            bl6 bl6Var = this.a;
            Log.e(bl6Var.a, bl6Var.d("Attempt to send text message without a sink", new Object[0]));
            return;
        }
        sud sudVar = (sud) bn9Var.b;
        if (sudVar != null) {
            String str2 = this.b;
            ef1.b(str2);
            if (!TextUtils.isEmpty(str)) {
                if (str.length() <= 524288) {
                    xtb b = ytb.b();
                    b.a = new zrd(sudVar, str2, str, (byte) 1);
                    b.d = (char) 8405;
                    sudVar.e(1, b.a()).addOnFailureListener(new jj2(bn9Var, j, (byte) 10));
                    return;
                }
                bl6 bl6Var2 = sud.H;
                Log.w(bl6Var2.a, bl6Var2.d("Message send failed. Message exceeds maximum size", new Object[0]));
                gi6.j("Message exceeds maximum size524288");
                return;
            }
            gi6.j("The message payload cannot be null or empty");
            return;
        }
        prb.b("Device is not connected");
    }

    public final long o() {
        MediaInfo mediaInfo;
        MediaInfo mediaInfo2;
        long j;
        nz6 nz6Var;
        n67 n67Var = this.f;
        MediaInfo mediaInfo3 = null;
        if (n67Var == null) {
            mediaInfo = null;
        } else {
            mediaInfo = n67Var.a;
        }
        long j2 = 0;
        if (mediaInfo != null && n67Var != null) {
            Long l = this.g;
            if (l != null) {
                if (l.equals(4294967296000L)) {
                    n67 n67Var2 = this.f;
                    if (n67Var2.L != null) {
                        long longValue = l.longValue();
                        n67 n67Var3 = this.f;
                        if (n67Var3 != null && (nz6Var = n67Var3.L) != null) {
                            long j3 = nz6Var.b;
                            j2 = !nz6Var.d ? b(1.0d, j3, -1L) : j3;
                        }
                        return Math.min(longValue, j2);
                    }
                    if (n67Var2 == null) {
                        mediaInfo2 = null;
                    } else {
                        mediaInfo2 = n67Var2.a;
                    }
                    if (mediaInfo2 != null) {
                        j = mediaInfo2.e;
                    } else {
                        j = 0;
                    }
                    if (j >= 0) {
                        long longValue2 = l.longValue();
                        n67 n67Var4 = this.f;
                        if (n67Var4 != null) {
                            mediaInfo3 = n67Var4.a;
                        }
                        if (mediaInfo3 != null) {
                            j2 = mediaInfo3.e;
                        }
                        return Math.min(longValue2, j2);
                    }
                }
                return l.longValue();
            } else if (this.e != 0) {
                double d = n67Var.d;
                long j4 = n67Var.h;
                int i = n67Var.e;
                if (d != 0.0d && i == 2) {
                    return b(d, j4, mediaInfo.e);
                }
                return j4;
            }
        }
        return 0L;
    }

    public final long p() {
        n67 n67Var = this.f;
        if (n67Var != null) {
            return n67Var.b;
        }
        throw new Exception();
    }
}

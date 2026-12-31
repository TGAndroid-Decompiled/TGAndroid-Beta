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
public final class qmg {
    public static final String v;
    public final ii6 a;
    public final String b;
    public qqf c;
    public final List d;
    public long e;
    public y37 f;
    public Long g;
    public w6b h;
    public int i;
    public final mng j;
    public final mng k;
    public final mng l;
    public final mng m;
    public final mng n;
    public final mng o;
    public final mng p;
    public final mng q;
    public final mng r;
    public final mng s;
    public final mng t;
    public final mng u;

    static {
        Pattern pattern = se1.a;
        v = "urn:x-cast:com.google.cast.media";
    }

    public qmg() {
        String str = v;
        se1.b(str);
        this.b = str;
        this.a = new ii6("MediaControlChannel", null);
        this.d = DesugarCollections.synchronizedList(new ArrayList());
        this.i = -1;
        mng mngVar = new mng(86400000L, "load");
        this.j = mngVar;
        mng mngVar2 = new mng(86400000L, "pause");
        this.k = mngVar2;
        mng mngVar3 = new mng(86400000L, "play");
        this.l = mngVar3;
        mng mngVar4 = new mng(86400000L, "stop");
        mng mngVar5 = new mng(10000L, "seek");
        this.m = mngVar5;
        mng mngVar6 = new mng(86400000L, "volume");
        this.n = mngVar6;
        mng mngVar7 = new mng(86400000L, "mute");
        this.o = mngVar7;
        mng mngVar8 = new mng(86400000L, "status");
        this.p = mngVar8;
        mng mngVar9 = new mng(86400000L, "activeTracks");
        mng mngVar10 = new mng(86400000L, "trackStyle");
        mng mngVar11 = new mng(86400000L, "queueInsert");
        mng mngVar12 = new mng(86400000L, "queueUpdate");
        this.q = mngVar12;
        mng mngVar13 = new mng(86400000L, "queueRemove");
        mng mngVar14 = new mng(86400000L, "queueReorder");
        mng mngVar15 = new mng(86400000L, "queueFetchItemIds");
        this.r = mngVar15;
        mng mngVar16 = new mng(86400000L, "queueFetchItemRange");
        this.t = mngVar16;
        this.s = new mng(86400000L, "queueFetchItems");
        mng mngVar17 = new mng(86400000L, "setPlaybackRate");
        this.u = mngVar17;
        mng mngVar18 = new mng(86400000L, "skipAd");
        k(mngVar);
        k(mngVar2);
        k(mngVar3);
        k(mngVar4);
        k(mngVar5);
        k(mngVar6);
        k(mngVar7);
        k(mngVar8);
        k(mngVar9);
        k(mngVar10);
        k(mngVar11);
        k(mngVar12);
        k(mngVar13);
        k(mngVar14);
        k(mngVar15);
        k(mngVar16);
        k(mngVar16);
        k(mngVar17);
        k(mngVar18);
        d();
    }

    public static shf c(JSONObject jSONObject) {
        MediaError.b(jSONObject);
        ?? obj = new Object();
        Pattern pattern = se1.a;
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

    public final void a(xmg xmgVar, int i, Integer num) {
        JSONObject jSONObject = new JSONObject();
        long l = l();
        try {
            jSONObject.put("requestId", l);
            jSONObject.put("type", "QUEUE_UPDATE");
            jSONObject.put("mediaSessionId", p());
            if (i != 0) {
                jSONObject.put("jump", i);
            }
            String b = r3i.b(num);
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
        this.q.a(l, new xc9(this, xmgVar, false, (byte) 28));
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
        for (mng mngVar : this.d) {
            mngVar.f(2002);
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
        w6b w6bVar = this.h;
        if (w6bVar != null) {
            ie9 ie9Var = (ie9) w6bVar.b;
            Iterator it = ie9Var.h.iterator();
            if (!it.hasNext()) {
                Iterator it2 = ie9Var.i.iterator();
                while (it2.hasNext()) {
                    ((he9) it2.next()).c();
                }
                return;
            }
            throw zo6.l(it);
        }
    }

    public final void g() {
        w6b w6bVar = this.h;
        if (w6bVar != null) {
            ie9 ie9Var = (ie9) w6bVar.b;
            Iterator it = ie9Var.h.iterator();
            if (!it.hasNext()) {
                Iterator it2 = ie9Var.i.iterator();
                while (it2.hasNext()) {
                    ((he9) it2.next()).d();
                }
                return;
            }
            throw zo6.l(it);
        }
    }

    public final void h() {
        w6b w6bVar = this.h;
        if (w6bVar != null) {
            ie9 ie9Var = (ie9) w6bVar.b;
            Iterator it = ie9Var.h.iterator();
            if (!it.hasNext()) {
                Iterator it2 = ie9Var.i.iterator();
                while (it2.hasNext()) {
                    ((he9) it2.next()).e();
                }
                return;
            }
            throw zo6.l(it);
        }
    }

    public final void i() {
        w6b w6bVar = this.h;
        if (w6bVar != null) {
            ie9 ie9Var = (ie9) w6bVar.b;
            Iterator it = ie9Var.j.values().iterator();
            if (it.hasNext()) {
                if (it.next() == null) {
                    if (!ie9Var.h()) {
                        if (!ie9Var.h()) {
                            throw null;
                        }
                        throw null;
                    }
                    throw null;
                }
                v8f.e();
                return;
            }
            Iterator it2 = ie9Var.h.iterator();
            if (!it2.hasNext()) {
                Iterator it3 = ie9Var.i.iterator();
                while (it3.hasNext()) {
                    ((he9) it3.next()).g();
                }
                return;
            }
            throw zo6.l(it2);
        }
    }

    public final void k(mng mngVar) {
        this.d.add(mngVar);
    }

    public final long l() {
        qqf qqfVar = this.c;
        if (qqfVar == null) {
            ii6 ii6Var = this.a;
            Log.e(ii6Var.a, ii6Var.d("Attempt to generate requestId without a sink", new Object[0]));
            return 0L;
        }
        return ((AtomicLong) qqfVar.c).getAndIncrement();
    }

    public final void m() {
        synchronized (this.d) {
            for (mng mngVar : this.d) {
                mngVar.f(2002);
            }
        }
        d();
    }

    public final void n(long j, String str) {
        qqf qqfVar = this.c;
        if (qqfVar == null) {
            ii6 ii6Var = this.a;
            Log.e(ii6Var.a, ii6Var.d("Attempt to send text message without a sink", new Object[0]));
            return;
        }
        psg psgVar = (psg) qqfVar.b;
        if (psgVar != null) {
            String str2 = this.b;
            se1.b(str2);
            if (!TextUtils.isEmpty(str)) {
                if (str.length() <= 524288) {
                    wqe b = xqe.b();
                    b.a = new xpg(psgVar, str2, str, (byte) 1);
                    b.d = (char) 8405;
                    psgVar.e(1, b.a()).addOnFailureListener(new hh2(qqfVar, j, (byte) 12));
                    return;
                }
                ii6 ii6Var2 = psg.H;
                Log.w(ii6Var2.a, ii6Var2.d("Message send failed. Message exceeds maximum size", new Object[0]));
                qf6.j("Message exceeds maximum size524288");
                return;
            }
            qf6.j("The message payload cannot be null or empty");
            return;
        }
        une.b("Device is not connected");
    }

    public final long o() {
        MediaInfo mediaInfo;
        MediaInfo mediaInfo2;
        long j;
        zw6 zw6Var;
        y37 y37Var = this.f;
        MediaInfo mediaInfo3 = null;
        if (y37Var == null) {
            mediaInfo = null;
        } else {
            mediaInfo = y37Var.a;
        }
        long j2 = 0;
        if (mediaInfo != null && y37Var != null) {
            Long l = this.g;
            if (l != null) {
                if (l.equals(4294967296000L)) {
                    y37 y37Var2 = this.f;
                    if (y37Var2.O != null) {
                        long longValue = l.longValue();
                        y37 y37Var3 = this.f;
                        if (y37Var3 != null && (zw6Var = y37Var3.O) != null) {
                            long j3 = zw6Var.b;
                            j2 = !zw6Var.d ? b(1.0d, j3, -1L) : j3;
                        }
                        return Math.min(longValue, j2);
                    }
                    if (y37Var2 == null) {
                        mediaInfo2 = null;
                    } else {
                        mediaInfo2 = y37Var2.a;
                    }
                    if (mediaInfo2 != null) {
                        j = mediaInfo2.e;
                    } else {
                        j = 0;
                    }
                    if (j >= 0) {
                        long longValue2 = l.longValue();
                        y37 y37Var4 = this.f;
                        if (y37Var4 != null) {
                            mediaInfo3 = y37Var4.a;
                        }
                        if (mediaInfo3 != null) {
                            j2 = mediaInfo3.e;
                        }
                        return Math.min(longValue2, j2);
                    }
                }
                return l.longValue();
            } else if (this.e != 0) {
                double d = y37Var.d;
                long j4 = y37Var.h;
                int i = y37Var.e;
                if (d != 0.0d && i == 2) {
                    return b(d, j4, mediaInfo.e);
                }
                return j4;
            }
        }
        return 0L;
    }

    public final long p() {
        y37 y37Var = this.f;
        if (y37Var != null) {
            return y37Var.b;
        }
        throw new Exception();
    }
}
